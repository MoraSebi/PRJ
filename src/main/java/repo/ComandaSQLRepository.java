package repo;

import domain.Comanda;
import domain.Produs;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ComandaSQLRepository extends SQLRepository<Integer, Comanda> {
    private final Repository<Integer, Produs> repoProdus;

    private final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public ComandaSQLRepository(String url, Repository<Integer, Produs> repoProdus) {
        super(url);
        this.repoProdus = repoProdus;
    }

    @Override
    protected void createTable() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS comenzi (
                    id INTEGER PRIMARY KEY,
                    data TEXT
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS comanda_produse (
                    comanda_id INTEGER,
                    produs_id INTEGER
                )
            """);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Comanda extractEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String dataText = rs.getString("data");

        Date data;
        try {
            data = formatter.parse(dataText);
        } catch (ParseException e) {
            // Dacă data e coruptă, folosim data curentă ca fallback
            data = new Date();
        }

        List<Produs> produse = loadProduseForComanda(id);
        return new Comanda(id, produse, data);
    }

    private List<Produs> loadProduseForComanda(int id) throws SQLException {
        List<Produs> produsList = new ArrayList<>();
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT produs_id FROM comanda_produse WHERE comanda_id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Produs p = repoProdus.find(rs.getInt("produs_id"));
                if (p != null)
                    produsList.add(p);
            }
        }
        return produsList;
    }

    @Override
    protected void insertStatement(Connection conn, Comanda c) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO comenzi VALUES (?, ?)")) {
            ps.setInt(1, c.getId());
            ps.setString(2, formatter.format(c.getDataLivrare()));
            ps.executeUpdate();
        }

        insertProduse(conn, c);
    }

    private void insertProduse(Connection conn, Comanda c) throws SQLException {
        for(Produs p : c.getProduse()) {
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO comanda_produse VALUES (?, ?)")) {
                ps.setInt(1, c.getId());
                ps.setInt(2, p.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    protected Comanda selectById(Connection conn, Integer id) throws SQLException {
        try (PreparedStatement ps =
                     conn.prepareStatement("SELECT * FROM comenzi WHERE id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next())
                return extractEntity(rs);
            return null;
        }
    }

    @Override
    protected String getSelectAllQuery() {
        return "SELECT * FROM comenzi";
    }

    @Override
    protected void updateStatement(Connection conn, Comanda c) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE comenzi SET data=? WHERE id=?")) {
            ps.setString(1, formatter.format(c.getDataLivrare()));
            ps.setInt(2, c.getId());
            ps.executeUpdate();
        }
    }

    @Override
    protected void deleteStatement(Connection conn, Integer id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM comanda_produse WHERE comanda_id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM comenzi WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
