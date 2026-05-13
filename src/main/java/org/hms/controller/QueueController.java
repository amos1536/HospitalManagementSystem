package org.hms.controller;
import javafx.fxml.FXML;
import org.hms.model.Queue;
import org.hms.dao.QueueDao;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.collections.*;


import java.util.List;
import java.sql.*;
public class QueueController {
    @FXML private TextField txtId;
    @FXML private TextField txtPatientId;
    @FXML private TextField txtQueueNumber;
    @FXML private TextField txtStatus;

    @FXML private TableView<Queue> tableQueue;
    @FXML private TableColumn<Queue, Integer>colId;
    @FXML private TableColumn<Queue,Integer>colPatientId;
    @FXML private TableColumn<Queue,Integer>colQueueNumber;
    @FXML private TableColumn<Queue, String>colStatus;

    private final QueueDao queueDao=new QueueDao();
    private ObservableList<Queue> queueList=FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPatientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        colQueueNumber.setCellValueFactory(new PropertyValueFactory<>("queueNumber"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadQueue();

        tableQueue.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> populateForm(newSel)
        );
    }
    @FXML
    private void handleSave(){
        try{
            Queue q=new Queue();
            q.setPatientId(Integer.parseInt(txtPatientId.getText()));
            q.setQueueNumber(Integer.parseInt(txtQueueNumber.getText()));
            q.setStatus(txtStatus.getText());

            queueDao.save(q);
            showAlert("Success","Queue saved Successfully");
            clearForm();
            loadQueue();
        }catch (SQLException e){
            showAlert("Database Error", e.getMessage());
        }
    }
    @FXML
    private void handleUpdate(){
        try{
            if(txtId.getText().isEmpty()){
                showAlert("Validation Error","Select a Queue to update");
                return;
            }
            Queue q=new Queue();
            q.setId(Integer.parseInt(txtId.getText()));
            q.setPatientId(Integer.parseInt(txtPatientId.getText()));
            q.setQueueNumber(Integer.parseInt(txtQueueNumber.getText()));
            q.setStatus(txtStatus.getText());

            queueDao.update(q);
            showAlert("Success", "Patient updated successfully");
            clearForm();
            loadQueue();
        }catch (SQLException e){
            showAlert("Database Error",e.getMessage());
        }
    }
    @FXML
    private void handleDelete(){
        try{
            if(txtId.getText().isEmpty()){
                showAlert("Validation Error","Select a Patient from the queue to delete");
                return;
            }
            int id=Integer.parseInt(txtId.getText());
            queueDao.delete(id);

            showAlert("Success","patient deleted from the queue successfully");
            clearForm();
            loadQueue();
        }catch (SQLException e){
            showAlert("Database Error", e.getMessage());
        }
    }
    private void loadQueue(){
        try {
            List<Queue> queue = queueDao.findAll();
            queueList.setAll(queue);
            tableQueue.setItems(queueList);

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }
    private void populateForm(Queue q){
        if(q !=null){
            txtId.setText(String.valueOf(q.getId()));
            txtPatientId.setText(String.valueOf(q.getId()));
            txtQueueNumber.setText(String.valueOf(q.getId()));
            txtStatus.setText(q.getStatus());
        }
    }
    @FXML
    private void clearForm(){
        txtId.clear();
        txtPatientId.clear();
        txtQueueNumber.clear();
        txtStatus.clear();
        tableQueue.getSelectionModel().clearSelection();
    }
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


}
