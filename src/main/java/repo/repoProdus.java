package repo;

import domain.Produs;
import exceptions.RepositoryException;

public class repoProdus extends InMemoryRepository<Integer, Produs> {

    public repoProdus() {
        super();
    }
}
