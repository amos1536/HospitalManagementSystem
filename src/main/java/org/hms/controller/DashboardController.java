package org.hms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class DashboardController {

    @FXML private Button patientBtn;
    @FXML private Button queueBtn;
    @FXML private Button doctorBtn;
    @FXML private Button appointmentsBtn;



    @FXML
    private void openPatientModule() {
        loadView("/patient.fxml", "patient Management");
    }

    @FXML
    private void openQueueModule() {
        loadView("/queue.fxml", "Queue Management");
    }

    @FXML
    private void openDoctorModule() {
        loadView("/doctor.fxml", "Doctor Management");
    }

    @FXML
    private void openAppointmentsModule() {
        loadView("/appointments.fxml", "Appointments Management");
    }




    private void loadView(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}