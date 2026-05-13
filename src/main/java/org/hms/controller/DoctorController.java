package org.hms.controller;
import javafx.fxml.FXML;
import org.hms.dao.DoctorDao;
import org.hms.model.Doctor;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.collections.*;
import java.util.List;
import java.sql.*;

public class DoctorController {
    @FXML private TextField txtId;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;
    @FXML private TextField txtPhoneNumber;
    @FXML private TextField txtSpeciality;

    @FXML private TableView<Doctor>tableDoctors;
    @FXML private TableColumn<Doctor, Integer> colId;
    @FXML private TableColumn<Doctor,String> colFirstName;
    @FXML private TableColumn<Doctor,String>colLastName;
    @FXML private TableColumn<Doctor,String>colPhoneNumber;
    @FXML private TableColumn<Doctor,String>colSpeciality;

    private final DoctorDao doctorDao=new DoctorDao();
    private ObservableList<Doctor>doctorList = FXCollections.observableArrayList();

    // Called automatically when FXML loads
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        colSpeciality.setCellValueFactory(new PropertyValueFactory<>("speciality"));
        loadDoctors();
        tableDoctors.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> populateForm(newSel)
        );
    }
    @FXML
    private void handleSave(){
        try{
            Doctor d=new Doctor();
            d.setFirstName(txtFirstName.getText());
            d.setLastName(txtLastName.getText());
            d.setPhoneNumber(txtPhoneNumber.getText());
            d.setSpeciality(txtSpeciality.getText());

            doctorDao.save(d);
            showAlert("Success", "Doctor saved successfully");
            clearForm();
            loadDoctors();
        }catch(SQLException e){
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

            Doctor d = new Doctor();
            d.setId(Integer.parseInt(txtId.getText()));
            d.setFirstName(txtFirstName.getText());
            d.setLastName(txtLastName.getText());
            d.setPhoneNumber(txtPhoneNumber.getText());
            d.setSpeciality(txtSpeciality.getText());
            doctorDao.update(d);
            showAlert("Success", "Patient updated successfully!");
            clearForm();
            loadDoctors();

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete(){
        try{
            if(txtId.getText().isEmpty()){
                showAlert("Validation Error", "select Doctor to delete");
                return;
            }
            int id =Integer.parseInt(txtId.getText());
            doctorDao.delete(id);
            showAlert("Success", "Doctor deleted successfully!");
            clearForm();
            loadDoctors();

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void loadDoctors(){
        try{
            List<Doctor> doctors=doctorDao.findAll();
            doctorList.setAll(doctors);
            tableDoctors.setItems(doctorList);
        } catch (SQLException e){
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void populateForm(Doctor d){
        if(d !=null){
            txtId.setText(String.valueOf(d.getId()));
            txtFirstName.setText(d.getFirstName());
            txtLastName.setText(d.getLastName());
            txtPhoneNumber.setText(d.getPhoneNumber());
            txtSpeciality.setText(d.getSpeciality());
        }
    }
    @FXML
    private void clearForm() {
        txtId.clear();
        txtFirstName.clear();
        txtLastName.clear();
        txtPhoneNumber.clear();
        txtSpeciality.clear();
        tableDoctors.getSelectionModel().clearSelection();
    }
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
