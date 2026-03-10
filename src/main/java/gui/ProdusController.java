package gui;

import domain.Produs;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import service.serviceProdus;

import java.util.List;
import java.util.stream.StreamSupport;

public class ProdusController {
    private serviceProdus service;
    private final ObservableList<Produs> model = FXCollections.observableArrayList();

    @FXML private TableView<Produs> tableViewProduse;
    @FXML private TableColumn<Produs, Integer> idColumn;
    @FXML private TableColumn<Produs, String> categoryColumn;
    @FXML private TableColumn<Produs, String> nameColumn;
    @FXML private TableColumn<Produs, Integer> priceColumn;

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField categoryField;
    @FXML private TextField priceField;

    public void setService(serviceProdus service) {
        this.service = service;
        loadData();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableViewProduse.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                idField.setText(String.valueOf(newVal.getId()));
                nameField.setText(newVal.getName());
                categoryField.setText(newVal.getCategory());
                priceField.setText(String.valueOf(newVal.getPrice()));
            }
        });

        tableViewProduse.setItems(model);
    }

    private void loadData() {
        model.clear();
        Iterable<Produs> produse = service.getAll();
        List<Produs> lista = StreamSupport.stream(produse.spliterator(), false).toList();
        model.addAll(lista);
    }

    @FXML
    public void handleAdaugaProdus() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String category = categoryField.getText();
            int price = Integer.parseInt(priceField.getText());

            service.adaugaProdus(id, category, name, price);
            loadData();
            clearFields();
            showMessage(Alert.AlertType.INFORMATION, "Succes", "Produs adăugat!");
        } catch (Exception e) {
            showMessage(Alert.AlertType.ERROR, "Eroare", e.getMessage());
        }
    }

    @FXML
    public void handleModificaProdus() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String category = categoryField.getText();
            int price = Integer.parseInt(priceField.getText());

            service.updateProdus(new Produs(id, category, name, price));

            loadData();
            clearFields();
            showMessage(Alert.AlertType.INFORMATION, "Succes", "Produs modificat!");
        } catch (Exception e) {
            showMessage(Alert.AlertType.ERROR, "Eroare", e.getMessage());
        }
    }

    @FXML
    public void handleDeleteProdus() {
        Produs selectedProdus = tableViewProduse.getSelectionModel().getSelectedItem();
        if (selectedProdus != null) {
            try {
                service.stergeProdus(selectedProdus.getId());
                loadData();
                clearFields();
                showMessage(Alert.AlertType.INFORMATION, "Succes", "Produs șters!");
            } catch (Exception e) {
                showMessage(Alert.AlertType.ERROR, "Eroare", e.getMessage());
            }
        } else {
            showMessage(Alert.AlertType.WARNING, "Atenție", "Selectați un produs!");
        }
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        categoryField.clear();
        priceField.clear();
    }

    private void showMessage(Alert.AlertType type, String header, String text) {
        Alert alert = new Alert(type);
        alert.setHeaderText(header);
        alert.setContentText(text);
        alert.showAndWait();
    }
}
