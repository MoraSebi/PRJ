package utils;

import domain.Produs;
import service.serviceComanda;
import service.serviceProdus;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class DataSeeder {

    // Date pentru generarea numelor de produse
    private static final String[] CATEGORII = {
            "Electronice", "Electrocasnice", "Îmbrăcăminte", "Bricolaj",
            "Grădinărit", "Sport", "Papetărie", "Jucării", "Auto", "Alimente"
    };

    private static final String[] NUME_PRODUSE = {
            "Laptop", "Telefon", "Televizor", "Mașină de spălat", "Tricou",
            "Blugi", "Ciocan", "Bormașină", "Minge", "Rachetă",
            "Caiet", "Pix", "Anvelope", "Ulei motor", "Ciocolată"
    };

    private static final String[] ADJECTIVE = {
            "Premium", "Smart", "Eco", "Pro", "Ultra",
            "Mini", "Max", "Super", "Ieftin", "De lux"
    };

    /**
     * Generează și salvează 100 de produse în baza de date.
     */
    public static void seedProduse(serviceProdus service) {
        Random random = new Random();

        // Verificăm dacă există deja date pentru a nu duplica la fiecare restart
        if (service.getAll().iterator().hasNext()) {
            System.out.println("Există deja produse în baza de date. Se sare peste generare.");
            return;
        }

        System.out.println("Se generează 100 de produse pseudo-aleatoare...");

        for (int i = 1; i <= 100; i++) {
            try {
                // 1. Alegem o categorie random
                String categorie = CATEGORII[random.nextInt(CATEGORII.length)];

                // 2. Construim un nume random (Adjectiv + Nume)
                String nume = ADJECTIVE[random.nextInt(ADJECTIVE.length)] + " " +
                        NUME_PRODUSE[random.nextInt(NUME_PRODUSE.length)];

                // 3. Generăm un preț random între 10 și 5000
                int pret = 10 + random.nextInt(4990);

                // 4. Salvăm prin service
                service.adaugaProdus(i, categorie, nume, pret);

            } catch (Exception e) {
                System.err.println("Eroare la generarea produsului " + i + ": " + e.getMessage());
            }
        }
        System.out.println("Generare produse completă!");
    }

    /**
     * Generează 50 de comenzi cu produse aleatoare și date aleatoare.
     */
    public static void seedComenzi(serviceComanda srvComanda, serviceProdus srvProdus) {
        Random random = new Random();

        // 1. Verificăm dacă există deja comenzi
        if (srvComanda.getAll().iterator().hasNext()) {
            System.out.println("Există deja comenzi în baza de date. Se sare peste generare.");
            return;
        }

        // 2. Obținem lista tuturor produselor existente (ca să avem ce pune în comenzi)
        List<Produs> toateProdusele = StreamSupport.stream(srvProdus.getAll().spliterator(), false)
                .collect(Collectors.toList());

        if (toateProdusele.isEmpty()) {
            System.out.println("Nu există produse! Nu pot genera comenzi.");
            return;
        }

        System.out.println("Se generează 50 de comenzi pseudo-aleatoare...");

        for (int i = 1; i <= 50; i++) {
            // A. Alegem o dată random în anul curent (între 1 și 365 zile în urmă)
            // Asta ajută la raportul "Cele mai profitabile luni"
            LocalDate randomDate = LocalDate.now().minusDays(random.nextInt(365));
            Date dataComenzii = Date.from(randomDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            // B. Alegem un număr random de produse pentru această comandă (între 1 și 5 produse per comandă)
            int nrProduse = 1 + random.nextInt(5);
            List<Produs> produseComanda = new ArrayList<>();

            for (int j = 0; j < nrProduse; j++) {
                // Luăm un produs random din lista totală
                Produs p = toateProdusele.get(random.nextInt(toateProdusele.size()));
                produseComanda.add(p);
            }

            // C. Salvăm comanda
            try {
                srvComanda.addComanda(i, produseComanda, dataComenzii);
            } catch (Exception e) {
                System.err.println("Eroare generare comanda " + i + ": " + e.getMessage());
            }
        }
        System.out.println("Generare comenzi completă!");
    }
}


