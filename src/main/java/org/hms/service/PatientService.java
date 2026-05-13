package org.hms.service;

import org.hms.dao.PatientDao;
import org.hms.model.Patient;

import java.sql.SQLException;
import java.util.List;

public class PatientService {

    private final PatientDao patientDao = new PatientDao();

    // ===================== SAVE =====================
    public void savePatient(Patient patient) throws SQLException {

        // Validation rules
        if (patient.getFirstName() == null || patient.getFirstName().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty!");
        }

        if (patient.getLastName() == null || patient.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty!");
        }

        if (patient.getPhoneNumber() == null || patient.getPhoneNumber().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty!");
        }

        // Call DAO
        patientDao.save(patient);
    }

    // ===================== GET ALL =====================
    public List<Patient> getAllPatients() throws SQLException {
        return patientDao.findAll();
    }

    // ===================== UPDATE =====================
    public void updatePatient(Patient patient) throws SQLException {

        if (patient.getId() <= 0) {
            throw new IllegalArgumentException("Invalid patient ID!");
        }

        patientDao.update(patient);
    }

    // ===================== DELETE =====================
    public void deletePatient(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid patient ID!");
        }

        patientDao.delete(id);
    }

    // ===================== FIND BY ID =====================
    public Patient getPatientById(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid patient ID!");
        }

        return patientDao.findBy(id);
    }
}
