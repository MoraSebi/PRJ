package ui;

import domain.Comanda;
import domain.Produs;
import service.serviceComanda;
import service.serviceProdus;

import java.util.*;

public class consola {
    private final serviceProdus serviceProdus;
    private final serviceComanda serviceComanda;
    private final Scanner scanner = new Scanner(System.in);

    public consola(serviceProdus serviceProdus, serviceComanda serviceComanda) {
        this.serviceProdus = serviceProdus;
        this.serviceComanda = serviceComanda;
    }

    private void afiseazaRapoarteComenzi() {
        System.out.println("\n=== RAPOARTE COMENZI ===");

        // 1. Categorii
        System.out.println("\n1. Top Categorii comandate:");
        var categorii = serviceComanda.raportProdusePerCategorie();
        categorii.forEach(entry ->
                System.out.println("Categoria: " + entry.getKey() + " - " + entry.getValue() + " produse")
        );

        // 2. Luni profitabile
        System.out.println("\n2. Cele mai profitabile luni:");
        var luni = serviceComanda.raportCeleMaiProfitabileLuni();
        luni.forEach(System.out::println);

        // 3. Produse profitabile
        System.out.println("\n3. Top Produse după încasări:");
        var produse = serviceComanda.raportProduseCuCeleMaiMariIncasari();
        produse.forEach(entry ->
                System.out.println(entry.getKey().getName() + " | Încasări totale: " + entry.getValue())
        );
    }

    public void run() {
        while (true) {
            printMenu();
            System.out.print("Alege o opțiune: ");
            String opt = scanner.nextLine();

            switch (opt) {
                case "1" -> adaugaProdus();
                case "2" -> afiseazaProduse();
                case "3" -> stergeProdus();
                case "4" -> adaugaComanda();
                case "5" -> afiseazaComenzi();
                case "6" -> afiseazaRapoarteComenzi();
                case "0" -> {
                    System.out.println("Ieșire din aplicație...");
                    return;
                }
                default -> System.out.println("Opțiune invalidă!");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Meniu principal ===");
        System.out.println("1. Adaugă produs");
        System.out.println("2. Afișează produse");
        System.out.println("3. Șterge produs");
        System.out.println("4. Adaugă comandă");
        System.out.println("5. Afișează comenzi");
        System.out.println("6. Afiseaza Rapoartele");
        System.out.println("0. Ieșire");
    }

    private void adaugaProdus() {
        try {
            System.out.print("ID produs: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Nume produs: ");
            String nume = scanner.nextLine();
            System.out.print("Preț produs: ");
            int pret = Integer.parseInt(scanner.nextLine());
            System.out.print("Categorie produs: ");
            String categorie = scanner.nextLine();

            serviceProdus.adaugaProdus(id, categorie, nume, pret);
            System.out.println("Produs adăugat cu succes!");
        } catch (Exception e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }

    private void afiseazaProduse() {
        System.out.println("\n--- Lista produse ---");
        for (Produs p : serviceProdus.getAll()) {
            System.out.println(p);
        }
    }

    private void stergeProdus() {
        try {
            System.out.print("ID produs de șters: ");
            int id = Integer.parseInt(scanner.nextLine());
            serviceProdus.stergeProdus(id);
            System.out.println("Produs șters cu succes!");
        } catch (Exception e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }

    private void adaugaComanda() {
        try {
            System.out.print("ID comandă: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Introduceți ID-urile produselor separate prin virgulă: ");
            String[] ids = scanner.nextLine().split(",");

            List<Produs> produse = new ArrayList<>();
            for (String s : ids) {
                int pid = Integer.parseInt(s.trim());
                Produs p = serviceProdus.findOne(pid);
                if (p != null) {
                    produse.add(p);
                } else {
                    System.out.println("Produs cu ID " + pid + " nu există!");
                }
            }

            Date data = new Date(); // folosim data curentă
            serviceComanda.addComanda(id, produse, data);
            System.out.println("Comandă adăugată cu succes!");
        } catch (Exception e) {
            System.out.println("Eroare: " + e.getMessage());
        }
    }

    private void afiseazaComenzi() {
        System.out.println("\n--- Lista comenzi ---");
        for (Comanda c : serviceComanda.getAll()) {
            System.out.println(c);
        }
    }
}