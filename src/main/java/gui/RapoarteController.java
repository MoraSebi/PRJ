package gui;

import domain.Produs;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import service.serviceComanda;

import java.util.Map;

public class RapoarteController {
    private serviceComanda service;

    @FXML
    private TextArea textRapoarte;

    public void setService(serviceComanda service) {
        this.service = service;
    }

    @FXML
    public void handleRaportCategorii() {
        var rezultat = service.raportProdusePerCategorie();

        StringBuilder sb = new StringBuilder("=== TOP CATEGORII ===\n\n");
        for (Map.Entry<String, Long> entry : rezultat) {
            sb.append("Categoria: ").append(entry.getKey())
                    .append(" -> ").append(entry.getValue()).append(" produse\n");
        }
        textRapoarte.setText(sb.toString());
    }

    @FXML
    public void handleRaportLuni() {
        var rezultat = service.raportCeleMaiProfitabileLuni();

        StringBuilder sb = new StringBuilder("=== LUNI PROFITABILE ===\n\n");
        for (serviceComanda.RaportLuna rap : rezultat) {
            sb.append(rap.toString()).append("\n");
        }
        textRapoarte.setText(sb.toString());
    }

    @FXML
    public void handleRaportIncasari() {
        var rezultat = service.raportProduseCuCeleMaiMariIncasari();

        StringBuilder sb = new StringBuilder("=== TOP PRODUSE (ÎNCASĂRI) ===\n\n");
        for (Map.Entry<Produs, Integer> entry : rezultat) {
            sb.append(entry.getKey().getName())
                    .append(" -> Total: ").append(entry.getValue()).append(" RON\n");
        }
        textRapoarte.setText(sb.toString());
    }
}
