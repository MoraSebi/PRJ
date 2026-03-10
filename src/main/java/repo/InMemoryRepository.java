package repo;

import exceptions.DuplicateIDException;
import exceptions.ObjectNotFoundException;
import exceptions.RepositoryException;
import java.util.HashMap;
import java.util.Map;

    public class InMemoryRepository<ID, E extends domain.Entitate<ID>> implements Repository<ID, E> {
    protected Map<ID, E> entities = new HashMap<>();

    @Override
    public void add(E entity) throws RepositoryException {
        if (entities.containsKey(entity.getId()))
            throw new DuplicateIDException("ID duplicat: " + entity.getId());
        entities.put(entity.getId(), entity);
    }

    @Override
    public E find(ID id) {
        return entities.get(id);
    }

    public E findOne(ID id) {
        return find(id);
    }

    @Override
    public Iterable<E> getAll() {
        return entities.values();
    }

    @Override
    public void update(E entity) throws RepositoryException {
        if (!entities.containsKey(entity.getId()))
            throw new ObjectNotFoundException("Entitatea cu ID " + entity.getId() + " nu există.");
        entities.put(entity.getId(), entity);
    }

    @Override
    public void delete(ID id) throws RepositoryException {
        if (!entities.containsKey(id))
            throw new ObjectNotFoundException("Entitatea cu ID " + id + " nu există.");
        entities.remove(id);
    }
}
