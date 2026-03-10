package repo;

import domain.Produs;
import java.util.List;

public class ProdusTextFileRepository extends TextFileRepository<Integer, Produs> {

    public ProdusTextFileRepository(String fileName) {
        super(fileName);
    }

    @Override
    protected Produs extractEntity(List<String> attributes) {
        try {
            int id = Integer.parseInt(attributes.get(0).trim());
            String name = attributes.get(1).trim();
            String category = attributes.size() > 2 ? attributes.get(2).trim() : "";
            int price = Integer.parseInt(attributes.get(3).trim());
            return new Produs(id, category, name, price);
        } catch (Exception e) {
           // throw new RepositoryException("Eroare la citirea produsului: " + e.getMessage());
            throw new IllegalArgumentException("nu e bine");
        }
    }

    @Override
    protected String createEntityAsString(Produs p) {
        return p.getId() + ";" + p.getCategory() + ";" + p.getName() + ";" + p.getPrice();
    }
}
