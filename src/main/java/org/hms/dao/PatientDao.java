/*package org.hms.dao;
import org.hms.model.Patient;
import java.sql.*;
import java.util.*;
import org.hms.config.DatabaseConfig;

public class PatientDao {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USER = "kemboi";
    private static final String PASS = "Kipngeno@1536";
    private static final String DB_NAME="hospital_ict";

    public void save(Patient p) throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO patients(firstName,lastName,dateOfBirth,registrationDate,residences,phoneNumber) VALUES(?,?,?,?,?,?)")) {
            ps.setString(1, p.getFirstName());
            ps.setString(2, p.getLastName());
            ps.setDate(3, java.sql.Date.valueOf(p.getDateOfBirth()));
            ps.setTimestamp(4, java.sql.Timestamp.valueOf(p.getRegistrationDate()));
            ps.setString(5, p.getResidences());
            ps.setString(6, p.getPhoneNumber());
            ps.executeUpdate();
        }
    }

    public List<Patient> findAll() throws SQLException {
        List<Patient> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL,USER,PASS);
             Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM patients");
            while (rs.next()) {
                Patient p = new Patient();
                p.setId(rs.getInt("id"));
                p.setFirstName(rs.getString("firstName"));
                p.setLastName(rs.getString("lastName"));
                p.setDateOfBirth(rs.getDate("dateOfBirth").toLocalDate());
                p.setRegistrationDate(rs.getTimestamp("registrationDate").toLocalDateTime());
                p.setResidences(rs.getString("residences"));
                p.setPhoneNumber(rs.getString("phoneNumber"));
                list.add(p);
            }
        }
        return list;
    }
    public void update (Patient patient) throws SQLException{
        try(Connection conn=DriverManager.getConnection(URL,USER,PASS);
        PreparedStatement ps=conn.prepareStatement(
        "UPDATE patients SET firstName=?,lastName=?,dateOfBirth=?,registrationDate=?,residences=?,phoneNumber=? WHERE id=? ")){
            ps.setString(1,patient.getFirstName());
            ps.setString(2,patient.getLastName());
            ps.setDate(3,java.sql.Date.valueOf(patient.getDateOfBirth()));
            ps.setTimestamp(4,java.sql.Timestamp.valueOf(patient.getRegistrationDate()));
            ps.setString(5,patient.getResidences());
            ps.setString(6, patient.getPhoneNumber());
            ps.setInt(7, patient.getId());
            ps.executeUpdate();
        }
    }
    public void delete (int id) throws SQLException{
        try(Connection conn=DriverManager.getConnection(URL,USER,PASS);
        PreparedStatement ps=conn.prepareStatement(
        "DELETE FROM patients WHERE id=?")){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
    public Patient findBy(int id) throws SQLException{
        Patient patient=null;
        try(Connection conn=DriverManager.getConnection(URL,USER,PASS);
        PreparedStatement ps=conn.prepareStatement(
                "SELECT * FROM patients WHERE id=?")){
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                patient=new Patient();
                patient.setId(rs.getInt("id"));
                patient.setFirstName(rs.getString("firstName"));
                patient.setLastName(rs.getString("lastName"));
                patient.setDateOfBirth(rs.getDate("dateOfBirth").toLocalDate());
                patient.setRegistrationDate(rs.getTimestamp("registrationDate").toLocalDateTime());
                patient.setResidences(rs.getString("residences"));
                patient.setPhoneNumber(rs.getString("phoneNumber"));

            }
        }
        return patient;
    }
}*/
package org.hms.dao;

import org.hms.model.Patient;
import org.hms.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDao {

    // SAVE PATIENT
    public void save(Patient patient) throws SQLException {

        String sql = "INSERT INTO patients(firstName, lastName, dateOfBirth, registrationDate, residences, phoneNumber) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patient.getFirstName());
            ps.setString(2, patient.getLastName());
            ps.setDate(3, Date.valueOf(patient.getDateOfBirth()));
            ps.setTimestamp(4, Timestamp.valueOf(patient.getRegistrationDate()));
            ps.setString(5, patient.getResidences());
            ps.setString(6, patient.getPhoneNumber());

            ps.executeUpdate();
        }
    }

    // FIND ALL PATIENTS
    public List<Patient> findAll() throws SQLException {

        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Patient patient = new Patient();
                patient.setId(rs.getInt("id"));
                patient.setFirstName(rs.getString("firstName"));
                patient.setLastName(rs.getString("lastName"));
                patient.setDateOfBirth(rs.getDate("dateOfBirth").toLocalDate());
                patient.setRegistrationDate(rs.getTimestamp("registrationDate").toLocalDateTime());
                patient.setResidences(rs.getString("residences"));
                patient.setPhoneNumber(rs.getString("phoneNumber"));

                patients.add(patient);
            }
        }

        return patients;
    }

    // UPDATE PATIENT
    public void update(Patient patient) throws SQLException {

        String sql = "UPDATE patients SET firstName=?, lastName=?, dateOfBirth=?, registrationDate=?, residences=?, phoneNumber=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patient.getFirstName());
            ps.setString(2, patient.getLastName());
            ps.setDate(3, Date.valueOf(patient.getDateOfBirth()));
            ps.setTimestamp(4, Timestamp.valueOf(patient.getRegistrationDate()));
            ps.setString(5, patient.getResidences());
            ps.setString(6, patient.getPhoneNumber());
            ps.setInt(7, patient.getId());

            ps.executeUpdate();
        }
    }

    // DELETE PATIENT
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM patients WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // FIND PATIENT BY ID
    public Patient findBy(int id) throws SQLException {

        Patient patient = null;
        String sql = "SELECT * FROM patients WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                patient = new Patient();
                patient.setId(rs.getInt("id"));
                patient.setFirstName(rs.getString("firstName"));
                patient.setLastName(rs.getString("lastName"));
                patient.setDateOfBirth(rs.getDate("dateOfBirth").toLocalDate());
                patient.setRegistrationDate(rs.getTimestamp("registrationDate").toLocalDateTime());
                patient.setResidences(rs.getString("residences"));
                patient.setPhoneNumber(rs.getString("phoneNumber"));
            }
        }

        return patient;
    }
}

