package ui;

import gui.ComandaController;
import gui.ProdusController;
import gui.RapoarteController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import service.serviceComanda;
import service.serviceProdus;

import java.io.IOException;

public class FXApp extends Application {
    private static serviceProdus srvProdus;
    private static serviceComanda srvComanda;

    public static void setServices(serviceProdus sp, serviceComanda sc) {
        srvProdus = sp;
        srvComanda = sc;
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loaderProdus = new FXMLLoader(getClass().getResource("/fx/produse_view.fxml"));
        AnchorPane rootProdus = loaderProdus.load();
        ProdusController ctrlProdus = loaderProdus.getController();
        ctrlProdus.setService(srvProdus);

        FXMLLoader loaderComanda = new FXMLLoader(getClass().getResource("/fx/comenzi_view.fxml"));
        AnchorPane rootComanda = loaderComanda.load();
        ComandaController ctrlComanda = loaderComanda.getController();
        ctrlComanda.setServices(srvComanda,srvProdus);

        FXMLLoader loaderRapoarte = new FXMLLoader(getClass().getResource("/fx/rapoarte_view.fxml"));
        AnchorPane rootRapoarte = loaderRapoarte.load();
        RapoarteController ctrlRapoarte = loaderRapoarte.getController();
        ctrlRapoarte.setService(srvComanda);

        TabPane tabPane = new TabPane();

        Tab tab1 = new Tab("Produse", rootProdus);
        tab1.setClosable(false);

        Tab tab2 = new Tab("Comenzi", rootComanda);
        tab2.setClosable(false);

        Tab tab3 = new Tab("Rapoarte & Statistici", rootRapoarte);
        tab3.setClosable(false);

        tabPane.getTabs().addAll(tab1, tab2, tab3);

        Scene scene = new Scene(tabPane, 850, 600);
        stage.setScene(scene);
        stage.setTitle("Magazin App - JavaFX");
        stage.show();
    }
}