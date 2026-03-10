package service;
import domain.Produs;
import exceptions.RepositoryException;
import repo.InMemoryRepository;
import repo.Repository;
import repo.repoProdus;

public class serviceProdus {
    private final Repository<Integer, Produs> repoProdus;

    public serviceProdus(Repository<Integer, Produs> repoProdus) {
        this.repoProdus = repoProdus;
    }

    public void adaugaProdus(Integer id, String category, String name, int price) {
        Produs p = new Produs(id, category, name, price);
        repoProdus.add(p);
    }

    public Iterable<Produs> getAll() { return repoProdus.getAll(); }

    public Produs findOne(Integer id) { return repoProdus.find(id); }

    public void updateProdus(Produs p) { repoProdus.update(p); }

    public void stergeProdus(Integer id) { repoProdus.delete(id); }
}