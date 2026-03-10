package repo;

import exceptions.RepositoryException;
import java.io.*;
import java.util.HashMap;

public class BinaryFileRepository<ID, E extends domain.Entitate<ID> & Serializable> extends InMemoryRepository<ID, E> {
    private final String fileName;

    public BinaryFileRepository(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            entities = (HashMap<ID, E>) in.readObject();
        } catch (FileNotFoundException e) {
            entities = new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            throw new RepositoryException("Eroare la citirea fișierului binar: " + e.getMessage());
        }
    }

    private void writeToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(entities);
        } catch (IOException e) {
            throw new RepositoryException("Eroare la scrierea fișierului binar: " + e.getMessage());
        }
    }

    @Override
    public void add(E entity) throws RepositoryException {
        super.add(entity);
        writeToFile();
    }

    @Override
    public void update(E entity) throws RepositoryException {
        super.update(entity);
        writeToFile();
    }

    @Override
    public void delete(ID id) throws RepositoryException {
        super.delete(id);
        writeToFile();
    }
}
