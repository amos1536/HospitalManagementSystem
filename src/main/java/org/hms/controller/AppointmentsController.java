package org.hms.controller;
import org.hms.model.Appointments;
import org.hms.dao.AppointmentsDao;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.*;
import java.time.*;
import java.sql.*;
public class AppointmentsController {
    @FXML private TextField txtId;
    @FXML private TextField txtPatientId;
    @FXML private TextField txtDoctorId;
    @FXML private DatePicker dpDate;
    @FXML private TextField txtStatus;

    @FXML private TableView<Appointments> tableAppointments;
    @FXML private TableColumn<Appointments, Integer>colId;
    @FXML private TableColumn<Appointments,Integer>colPatientId;
    @FXML private TableColumn<Appointments,Integer>colDoctorId;
    @FXML private TableColumn<Appointments, LocalDate>colDate;
    @FXML private TableColumn<Appointments, String>colStatus;

    private final AppointmentsDao appointmentsDao=new AppointmentsDao();
    private ObservableList<Appointments> appointmentsList=FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPatientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        colDoctorId.setCellValueFactory(new PropertyValueFactory<>("doctorId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAppointments();

        tableAppointments.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> populateForm(newSel)
        );
    }
    @FXML
    private void handleSave(){
        try{
            Appointments a=new Appointments();
            a.setPatientId(Integer.parseInt(txtPatientId.getText()));
            a.setDoctorId(Integer.parseInt(txtDoctorId.getText()));
            a.setDate(dpDate.getValue().atStartOfDay());
            a.setStatus(txtStatus.getText());

            appointmentsDao.save(a);
            showAlert("Success","Appointments saved Successfully");
            clearForm();
            loadAppointments();
        }catch (SQLException e){
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void handleUpdate() {
        try {
            if (txtId.getText().isEmpty()) {
                showAlert("Validation Error", "Select an Appointment to update");
                return;
            }
            Appointments a = new Appointments();
            a.setId(Integer.parseInt(txtId.getText()));
            a.setPatientId(Integer.parseInt(txtPatientId.getText()));
            a.setDoctorId(Integer.parseInt(txtDoctorId.getText()));
            a.setDate(dpDate.getValue().atStartOfDay());
            a.setStatus(txtStatus.getText());

            appointmentsDao.update(a);
            showAlert("Success", "Appointments updated successfully");
            clearForm();
            loadAppointments();
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void handleDelete(){
        try{
            if(txtId.getText().isEmpty()) {
                showAlert("Validation Error","Select an Appointment to delete");
                    return;
                }
                int id=Integer.parseInt(txtId.getText());
                appointmentsDao.delete(id);

                showAlert("Success","Appointment Deleted successfully");
                clearForm();
                loadAppointments();
            }catch (SQLException e){
                showAlert("Database Error", e.getMessage());
            }
        }
        @FXML
    private void loadAppointments() {
        try {
            appointmentsList.setAll(appointmentsDao.findAll());
            tableAppointments.setItems(appointmentsList);
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void populateForm(Appointments a) {
        if (a != null) {
            txtId.setText(String.valueOf(a.getId()));
            txtPatientId.setText(String.valueOf(a.getPatientId())); // FIXED
            txtDoctorId.setText(String.valueOf(a.getDoctorId()));   // FIXED
            dpDate.setValue(a.getDate().toLocalDate());
            txtStatus.setText(a.getStatus());
        }
    }
    @FXML
    private void clearForm(){
        txtId.clear();
        txtPatientId.clear();
        txtDoctorId.clear();
        dpDate.setValue(null);
        txtStatus.clear();
        tableAppointments.getSelectionModel().clearSelection();
    }
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
