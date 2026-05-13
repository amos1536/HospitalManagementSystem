package org.hms.model;
import java.util.Date;
import java.time.*;

public class Patient {
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private LocalDateTime registrationDate;
    private String residences;
    private String phoneNumber;

    public Patient() {
    }
    //constructor
    public Patient(int id,String firstName,String lastName,LocalDate dateOfBirth,LocalDateTime registrationDate,String residences,String phoneNumber){
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.dateOfBirth=dateOfBirth;
        this.registrationDate=registrationDate;
        this.residences=residences;
        this.phoneNumber=phoneNumber;
    }
    //getters and setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate= registrationDate;
    }

    public String getResidences() {
        return residences;
    }

    public void setResidences(String residences) {
        this.residences = residences;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}