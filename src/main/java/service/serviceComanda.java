package service;

import domain.Comanda;
import domain.Produs;
import repo.Repository;

import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class serviceComanda {
    private final Repository<Integer, Comanda> repoComanda;
    private final Repository<Integer, Produs> repoProdus;

    public serviceComanda(Repository<Integer, Comanda> repoComanda, Repository<Integer, Produs> repoProdus) {
        this.repoComanda = repoComanda;
        this.repoProdus = repoProdus;
    }

    public void addComanda(Integer id, List<Produs> produse, Date data) {
        Comanda c = new Comanda(id, produse, data);
        repoComanda.add(c);
    }

    public Iterable<Comanda> getAll() { return repoComanda.getAll(); }

    public void delete(Integer id) { repoComanda.delete(id); }

    // Helper pentru stream
    private java.util.stream.Stream<Comanda> getStream() {
        return StreamSupport.stream(repoComanda.getAll().spliterator(), false);
    }

    // ==========================================
    // CERINȚA 1: Numărul de produse comandate din fiecare categorie
    // ==========================================
    public List<Map.Entry<String, Long>> raportProdusePerCategorie() {
        // 1. Luăm toate comenzile
        // 2. Extragem (flatMap) toate produsele din comenzi într-o singură listă mare
        // 3. Grupăm după categorie și numărăm (Collectors.counting())
        Map<String, Long> statistica = getStream()
                .flatMap(c -> c.getProduse().stream())
                .collect(Collectors.groupingBy(Produs::getCategory, Collectors.counting()));

        // 4. Sortăm descrescător după numărul de produse (Value din Map)
        return statistica.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .collect(Collectors.toList());
    }

    // ==========================================
    // CERINȚA 2: Cele mai profitabile luni ale anului
    // ==========================================

    // Clasă simplă (DTO) pentru a stoca rezultatul acestui raport
    public static class RaportLuna {
        public String luna;
        public long nrComenzi;
        public double valoareTotala;

        public RaportLuna(String luna, long nrComenzi, double valoareTotala) {
            this.luna = luna;
            this.nrComenzi = nrComenzi;
            this.valoareTotala = valoareTotala;
        }

        @Override
        public String toString() {
            return "Luna: " + luna + " | Comenzi: " + nrComenzi + " | Incasari: " + valoareTotala + " RON";
        }
    }

    public List<RaportLuna> raportCeleMaiProfitabileLuni() {
        // Grupăm comenzile după Lună (String)
        Map<String, List<Comanda>> comenziPeLuni = getStream()
                .collect(Collectors.groupingBy(c -> {
                    // Convertim Date -> LocalDate pentru a extrage luna
                    return c.getDataLivrare().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate().getMonth().toString();
                }));

        // Procesăm fiecare grup pentru a calcula totalurile
        return comenziPeLuni.entrySet().stream()
                .map(entry -> {
                    String luna = entry.getKey();
                    List<Comanda> comenziInLuna = entry.getValue();

                    long nrComenzi = comenziInLuna.size();

                    // Calculăm suma prețurilor tuturor produselor din toate comenzile lunii respective
                    double totalIncasari = comenziInLuna.stream()
                            .flatMap(c -> c.getProduse().stream())
                            .mapToDouble(Produs::getPrice)
                            .sum();

                    return new RaportLuna(luna, nrComenzi, totalIncasari);
                })
                // Sortăm descrescător după profit (valoareTotala)
                .sorted((r1, r2) -> Double.compare(r2.valoareTotala, r1.valoareTotala))
                .collect(Collectors.toList());
    }

    // ==========================================
    // CERINȚA 3: Produse sortate descrescător după încasările realizate
    // ==========================================
    public List<Map.Entry<Produs, Integer>> raportProduseCuCeleMaiMariIncasari() {
        // Mapăm Produs -> Suma totală a prețurilor (Preț * de câte ori apare în comenzi)
        Map<Produs, Integer> incasariPerProdus = getStream()
                .flatMap(c -> c.getProduse().stream())
                .collect(Collectors.groupingBy(
                        produs -> produs, // Cheia este obiectul Produs (trebuie să aibă equals/hashCode corect)
                        Collectors.summingInt(Produs::getPrice) // Sumăm prețurile
                ));

        // Sortăm intrările hărții descrescător după valoare (Încasări)
        return incasariPerProdus.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .collect(Collectors.toList());
    }
}
