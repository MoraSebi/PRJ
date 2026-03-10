package repo;

import domain.Comanda;
import domain.Produs;
import exceptions.RepositoryException;

import java.text.SimpleDateFormat;
import java.util.*;

public class ComandaTextFileRepository extends TextFileRepository<Integer, Comanda> {
    private final Repository<Integer, Produs> repoProdus;

    // ✅ repoProdus e setat înainte să încărcăm fișierul
    public ComandaTextFileRepository(String fileName, Repository<Integer, Produs> repoProdus) {
        super(fileName, false); // nu încărcăm încă
        this.repoProdus = repoProdus;
        loadFromFile(); // ✅ acum repoProdus NU e null
    }

    @Override
    protected Comanda extractEntity(List<String> attributes) {
        try {
            int id = Integer.parseInt(attributes.get(0).trim());
            String[] produseIds = attributes.get(1).trim().split(",");
            String dataString = attributes.get(2).trim(); // ✅ funcționează cu formatul "Wed Nov 12 19:38:44 EET 2025"
            SimpleDateFormat formatter = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
            Date data = formatter.parse(dataString);

            List<Produs> produse = new ArrayList<>();
            for (String prodIdStr : produseIds) {
                int prodId = Integer.parseInt(prodIdStr.trim());
                Produs p = repoProdus.find(prodId);
                if (p != null) {
                    produse.add(p);
                }
            }

            return new Comanda(id, produse, data);
        } catch (Exception e) {
            throw new IllegalArgumentException("Eroare la citirea comenzii: " + e.getMessage());
        }
    }

    @Override
    protected String createEntityAsString(Comanda comanda) {
        String produseIds = comanda.getProduse().stream()
                .map(p -> p.getId().toString())
                .reduce((a, b) -> a + "," + b)
                .orElse("");
        return comanda.getId() + ";" + produseIds + ";" + comanda.getDataLivrare().toString();
    }
}