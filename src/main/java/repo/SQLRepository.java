package repo;

import exceptions.RepositoryException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class SQLRepository<ID, E extends domain.Entitate<ID>>
        implements Repository<ID,E> {

    protected final String url;

    public SQLRepository(String url) {
        this.url = url;
        createTable();
    }

    protected Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    protected abstract void createTable();
    protected abstract E extractEntity(ResultSet rs) throws SQLException;

    @Override
    public void add(E entity) {
        try (Connection conn = connect()) {
            insertStatement(conn, entity);
        } catch (SQLException e) {
            throw new RepositoryException("Eroare DB insert: " + e.getMessage());
        }
    }

    protected abstract void insertStatement(Connection conn, E entity) throws SQLException;

    @Override
    public E find(ID id) {
        try (Connection conn = connect()) {
            return selectById(conn, id);
        } catch (SQLException e) {
            throw new RepositoryException("Eroare DB find: " + e.getMessage());
        }
    }

    protected abstract E selectById(Connection conn, ID id) throws SQLException;

    @Override
    public Iterable<E> getAll() {
        List<E> list = new ArrayList<>();
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(getSelectAllQuery())) {
            while(rs.next()) {
                list.add(extractEntity(rs));
            }
        } catch (SQLException e) {
            throw new RepositoryException("Eroare DB getAll: " + e.getMessage());
        }
        return list;
    }

    protected abstract String getSelectAllQuery();

    @Override
    public void update(E entity) {
        try (Connection conn = connect()) {
            updateStatement(conn, entity);
        } catch (SQLException e) {
            throw new RepositoryException("Eroare DB update: " + e.getMessage());
        }
    }

    protected abstract void updateStatement(Connection conn, E entity) throws SQLException;

    @Override
    public void delete(ID id) {
        try (Connection conn = connect()) {
            deleteStatement(conn, id);
        } catch (SQLException e) {
            throw new RepositoryException("Eroare DB delete: " + e.getMessage());
        }
    }

    protected abstract void deleteStatement(Connection conn, ID id) throws SQLException;
}
