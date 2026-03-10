package repo;
import domain.Comanda;
import domain.Produs;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import domain.Entitate;

public class repoComanda {
    private final List<Comanda> comenzi = new ArrayList<>();

    public void addC(Comanda comanda) {
        for (Comanda c : comenzi) {
            if (comanda.getId() == c.getId()) {
                throw new IllegalArgumentException("Comanda cu acest id deja exista!");
            }
        }
        comenzi.add(comanda);
    }

    public List<Comanda> getAllC() {
        return new ArrayList<>(comenzi);
    }

    public Comanda getByIdC(int id) {
        for (Comanda c : comenzi) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public boolean updateProduseInComanda(int comandaId, List<Produs> newProduse, Date newDate) {
        Comanda comanda = getByIdC(comandaId);
        if (comanda != null) {
            for (int i = 0; i < newProduse.size(); i++) {
                for (int j = i + 1; j < newProduse.size(); j++) {
                    if (newProduse.get(i).getId() == newProduse.get(j).getId()) {
                        throw new IllegalArgumentException(
                                "Produsul cu id-ul " + newProduse.get(i).getId() + " apare de două ori în comandă!"
                        );
                    }
                }
            }
            comanda.setProduse(newProduse);
            comanda.setDataLivrare(newDate);
            return true;
        }
        return false;
    }
}
