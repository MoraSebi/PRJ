import domain.Comanda;
import domain.Produs;
import repo.*;
import service.serviceComanda;
import service.serviceProdus;
import ui.FXApp;
import ui.consola;
import utils.DataSeeder;
import javafx.application.Application;

public class Main {
    private static final boolean POPULATE_DB = true;
    public static void main(String[] args) {
        try {
            Settings settings = new Settings("settings.properties");

            String repoType = settings.getRepositoryType();
            String appType = settings.getAppType();

            String produseFile = settings.getProduseFile();
            String comenziFile = settings.getComenziFile();
            String dbUrl = "jdbc:sqlite:magazin.db";

            Repository<Integer, Produs> produsRepo;
            Repository<Integer, Comanda> comandaRepo;

            if (repoType.equalsIgnoreCase("binary")) {
                produsRepo = new BinaryFileRepository<>(produseFile);
                comandaRepo = new BinaryFileRepository<>(comenziFile);
            } else if (repoType.equalsIgnoreCase("sql")) {
                produsRepo = new ProdusSQLRepository(dbUrl);
                comandaRepo = new ComandaSQLRepository(dbUrl, produsRepo);
            } else {
                produsRepo = new ProdusTextFileRepository(produseFile);
                comandaRepo = new ComandaTextFileRepository(comenziFile, produsRepo);
            }

            serviceProdus srvProdus = new serviceProdus(produsRepo);
            serviceComanda srvComanda = new serviceComanda(comandaRepo, produsRepo);

            if (POPULATE_DB) {
                DataSeeder.seedProduse(srvProdus);
                DataSeeder.seedComenzi(srvComanda, srvProdus);
            }

            if (appType.trim().equalsIgnoreCase("console")) {
                System.out.println("Pornire în mod Consolă (conform settings.properties)...");
                consola consola = new consola(srvProdus, srvComanda);
                consola.run();
            } else {
                System.out.println("Pornire în mod GUI (conform settings.properties)...");
                FXApp.setServices(srvProdus, srvComanda);
                javafx.application.Application.launch(FXApp.class, args);
            }

        } catch (Exception e) {
            System.err.println("Eroare la pornirea aplicației: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
//