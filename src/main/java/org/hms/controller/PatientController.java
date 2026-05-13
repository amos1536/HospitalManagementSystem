package org.hms.controller;
import javafx.fxml.FXML;
import org.hms.dao.PatientDao;
import org.hms.model.Patient;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.hms.config.DatabaseConfig;
import javafx.collections.*;
import java.time.*;
import java.util.List;
import java.sql.*;

public class PatientController {
    @FXML private TextField txtId;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;
    @FXML private DatePicker dpDateOfBirth;
    @FXML private TextField txtResidences;
    @FXML private TextField txtPhoneNumber;

    @FXML private TableView<Patient> tablePatients;
    @FXML private TableColumn<Patient, Integer> colId;
    @FXML private TableColumn<Patient, String> colFirstName;
    @FXML private TableColumn<Patient, String> colLastName;
    @FXML private TableColumn<Patient, LocalDate> colDateOfBirth;
    @FXML private TableColumn<Patient, String> colResidences;
    @FXML private TableColumn<Patient, String> colPhoneNumber;

    private final PatientDao patientDao = new PatientDao();
    private ObservableList<Patient> patientList = FXCollections.observableArrayList();

    // Called automatically when FXML loads
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colDateOfBirth.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
        colResidences.setCellValueFactory(new PropertyValueFactory<>("residences"));
        colPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        loadPatients();

        // When user clicks a row → fill form
        tablePatients.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel,  newSel) -> populateForm(newSel)
        );
    }

    // ===================== BUTTON ACTIONS =====================

    @FXML
    private void handleSave() {
        try {
            Patient p = new Patient();
            p.setFirstName(txtFirstName.getText());
            p.setLastName(txtLastName.getText());
            p.setDateOfBirth(dpDateOfBirth.getValue());
            p.setRegistrationDate(LocalDateTime.now());
            p.setResidences(txtResidences.getText());
            p.setPhoneNumber(txtPhoneNumber.getText());

            patientDao.save(p);
            showAlert("Success", "Patient saved successfully!");
            clearForm();
            loadPatients();

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        try {
            if (txtId.getText().isEmpty()) {
                showAlert("Validation Error", "Select a patient to update.");
                return;
            }

            Patient p = new Patient();
            p.setId(Integer.parseInt(txtId.getText()));
            p.setFirstName(txtFirstName.getText());
            p.setLastName(txtLastName.getText());
            p.setDateOfBirth(dpDateOfBirth.getValue());
            p.setRegistrationDate(LocalDateTime.now());
            p.setResidences(txtResidences.getText());
            p.setPhoneNumber(txtPhoneNumber.getText());

            patientDao.update(p);
            showAlert("Success", "Patient updated successfully!");
            clearForm();
            loadPatients();

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        try {
            if (txtId.getText().isEmpty()) {
                showAlert("Validation Error", "Select a patient to delete.");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            patientDao.delete(id);

            showAlert("Success", "Patient deleted successfully!");
            clearForm();
            loadPatients();

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }

    // ===================== HELPERS =====================
     @FXML
    private void loadPatients() {
        try {
            List<Patient> patients = patientDao.findAll();
            patientList.setAll(patients);
            tablePatients.setItems(patientList);

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }
     @FXML
    private void populateForm(Patient p) {
        if (p != null) {
            txtId.setText(String.valueOf(p.getId()));
            txtFirstName.setText(p.getFirstName());
            txtLastName.setText(p.getLastName());
            dpDateOfBirth.setValue(p.getDateOfBirth());
            txtResidences.setText(p.getResidences());
            txtPhoneNumber.setText(p.getPhoneNumber());
        }
    }

    @FXML
    private void clearForm() {
        txtId.clear();
        txtFirstName.clear();
        txtLastName.clear();
        dpDateOfBirth.setValue(null);
        txtResidences.clear();
        txtPhoneNumber.clear();
        tablePatients.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

