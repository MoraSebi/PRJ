package repo;

import domain.Produs;
import java.sql.*;

public class ProdusSQLRepository extends SQLRepository<Integer, Produs>{
    public ProdusSQLRepository(String url) {
        super(url);
    }

    @Override
    protected void createTable() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS produse (
                    id INTEGER PRIMARY KEY,
                    category TEXT,
                    name TEXT,
                    price INTEGER
                )
            """);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Produs extractEntity(ResultSet rs) throws SQLException {
        return new Produs(
                rs.getInt("id"),
                rs.getString("category"),
                rs.getString("name"),
                rs.getInt("price")
        );
    }

    @Override
    protected void insertStatement(Connection conn, Produs p) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO produse VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getCategory());
            ps.setString(3, p.getName());
            ps.setInt(4, p.getPrice());
            ps.executeUpdate();
        }
    }

    @Override
    protected Produs selectById(Connection conn, Integer id) throws SQLException {
        try (PreparedStatement ps =
                     conn.prepareStatement("SELECT * FROM produse WHERE id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next())
                return extractEntity(rs);
            return null;
        }
    }

    @Override
    protected String getSelectAllQuery() {
        return "SELECT * FROM produse";
    }

    @Override
    protected void updateStatement(Connection conn, Produs p) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE produse SET category=?, name=?, price=? WHERE id=?")) {

            ps.setString(1, p.getCategory());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getPrice());
            ps.setInt(4, p.getId());

            ps.executeUpdate();
        }
    }

    @Override
    protected void deleteStatement(Connection conn, Integer id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM produse WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

