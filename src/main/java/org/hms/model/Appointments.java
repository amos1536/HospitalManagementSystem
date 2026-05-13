package org.hms.model;
import java.time.LocalDateTime;
public class Appointments {

    private int id;
    private int patientId;
    private int doctorId;
    private LocalDateTime date;
    private String status; // e.g. "Scheduled", "Completed", "Cancelled"

    public Appointments(){

    }
    //constructors
    public Appointments(int id,int patientId,int doctorId,LocalDateTime date,String status){
        this.id=id;
        this.patientId=patientId;
        this.doctorId=doctorId;
        this.date=date;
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

    public int getDoctorId() {
        return doctorId;
    }
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}