package repo;

import exceptions.RepositoryException;

public interface Repository<ID, E> {
    void add(E entity) throws RepositoryException;
    E find(ID id);
    Iterable<E> getAll();
    void update(E entity) throws RepositoryException;
    void delete(ID id) throws RepositoryException;
}
