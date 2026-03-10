package repo;

import exceptions.RepositoryException;
import java.io.*;
import java.util.List;

public abstract class TextFileRepository<ID, E extends domain.Entitate<ID>> extends InMemoryRepository<ID, E> {
    private final String fileName;

    public TextFileRepository(String fileName){
        this(fileName,true);
    }

    public TextFileRepository(String fileName, boolean autoLoad) {
        super();
        this.fileName = fileName;
        if(autoLoad){
            loadFromFile();
        }
    }

    protected abstract E extractEntity(List<String> attributes);
    protected abstract String createEntityAsString(E entity);

    public void loadFromFile() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (in == null) {
                System.err.println("Fisierul " + fileName + " nu a fost gasit in resources");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            String line;
            while ((line = br.readLine()) != null) {
                List<String> attrs = List.of(line.split(";"));
                E entity = extractEntity(attrs);
                super.add(entity);
            }

        } catch (IOException | RepositoryException e) {
            System.err.println("Eroare la incarcarea fisierului: " + e.getMessage());
        }
    }

    private void writeToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (E e : entities.values()) {
                bw.write(createEntityAsString(e));
                bw.newLine();
            }
        } catch (IOException ex) {
            throw new RepositoryException("Eroare la scrierea în fișier: " + ex.getMessage());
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
