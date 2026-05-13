package org.hms.model;

public class Queue {
    private int id;
    private int patientId;
    private int queueNumber;
    private String status;// e.g. "Waiting", "Serving", "Completed"

    public Queue(){

    }
    //constructors
    public Queue(int id,int patientId,int queueNumber,String status){
        this.id=id;
        this.patientId=patientId;
        this.queueNumber=queueNumber;
        this.status=status;
    }
    // Getters and setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getPatientId() {
        return patientId;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getQueueNumber() {
        return queueNumber;
    }
    public void setQueueNumber(int queueNumber) {
        this.queueNumber = queueNumber;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}


