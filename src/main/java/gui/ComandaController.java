package gui;

import domain.Comanda;
import domain.Produs;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.serviceComanda;
import service.serviceProdus;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ComandaController {
    private serviceComanda srvComanda;
    private serviceProdus srvProdus; // Avem nevoie de produse pt a crea comanda

    private final ObservableList<Comanda> model = FXCollections.observableArrayList();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @FXML private TableView<Comanda> tableComenzi;
    @FXML private TableColumn<Comanda, Integer> colId;
    @FXML private TableColumn<Comanda, String> colData;
    @FXML private TableColumn<Comanda, String> colProduse;

    // Câmpuri de input
    @FXML private TextField txtId;
    @FXML private TextField txtData; // Format yyyy-MM-dd HH:mm:ss
    @FXML private TextField txtProduseIds; // ex: "1, 2, 5"

    public void setServices(serviceComanda srvComanda, serviceProdus srvProdus) {
        this.srvComanda = srvComanda;
        this.srvProdus = srvProdus;
        loadData();
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        colData.setCellValueFactory(cell ->
                new SimpleStringProperty(dateFormat.format(cell.getValue().getDataLivrare())));

        colProduse.setCellValueFactory(cell -> {
            String prod = cell.getValue().getProduse().stream()
                    .map(p -> p.getName() + "(ID:" + p.getId() + ")")
                    .collect(Collectors.joining(", "));
            return new SimpleStringProperty(prod);
        });

        // La click pe tabel, completăm câmpurile (doar pentru vizualizare/ștergere)
        tableComenzi.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtId.setText(String.valueOf(newVal.getId()));
                txtData.setText(dateFormat.format(newVal.getDataLivrare()));
                String ids = newVal.getProduse().stream()
                        .map(p -> String.valueOf(p.getId()))
                        .collect(Collectors.joining(", "));
                txtProduseIds.setText(ids);
            }
        });

        tableComenzi.setItems(model);
    }

    private void loadData() {
        model.clear();
        Iterable<Comanda> list = srvComanda.getAll();
        list.forEach(model::add);
    }

    @FXML
    public void handleAdauga() {
        try {
            Integer id = Integer.parseInt(txtId.getText());

            Date data = new Date(); // Default: data curentă
            if (!txtData.getText().trim().isEmpty()) {
                try {
                    data = dateFormat.parse(txtData.getText());
                } catch (ParseException e) {
                    throw new RuntimeException("Format dată invalid! Folosiți: yyyy-MM-dd HH:mm:ss");
                }
            }

            // Transformăm textul "1, 2, 5" în List<Produs>
            List<Produs> produse = parseProduseFromText(txtProduseIds.getText());
            if (produse.isEmpty()) {
                throw new RuntimeException("Comanda trebuie să conțină cel puțin un produs valid!");
            }

            srvComanda.addComanda(id, produse, data);
            loadData();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succes", "Comandă adăugată!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Eroare Adăugare", e.getMessage());
        }
    }

    @FXML
    public void handleSterge() {
        try {
            Integer id = Integer.parseInt(txtId.getText());
            srvComanda.delete(id);
            loadData();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succes", "Comandă ștearsă!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Eroare Ștergere", e.getMessage());
        }
    }

    private List<Produs> parseProduseFromText(String text) {
        List<Produs> lista = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) return lista;

        String[] parts = text.split(",");
        for (String part : parts) {
            try {
                int pid = Integer.parseInt(part.trim());
                Produs p = srvProdus.findOne(pid);
                if (p != null) {
                    lista.add(p);
                } else {
                    System.out.println("Produsul cu ID " + pid + " nu există.");
                }
            } catch (NumberFormatException e) {
                // Ignorăm părțile care nu sunt numere
            }
        }
        return lista;
    }

    private void clearFields() {
        txtId.clear();
        txtData.clear();
        txtProduseIds.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }
}
