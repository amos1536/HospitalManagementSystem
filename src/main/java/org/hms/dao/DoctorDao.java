package org.hms.dao;

import org.hms.model.Doctor;
import org.hms.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDao {

    // SAVE DOCTOR
    public void save(Doctor doctor) throws SQLException {

        String sql = "INSERT INTO doctors(firstName, lastName, phoneNumber, speciality) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getFirstName());
            ps.setString(2, doctor.getLastName());
            ps.setString(3, doctor.getPhoneNumber());
            ps.setString(4, doctor.getSpeciality());

            ps.executeUpdate();
        }
    }

    // FIND ALL DOCTORS
    public List<Doctor> findAll() throws SQLException {

        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Doctor doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFirstName(rs.getString("firstName"));
                doctor.setLastName(rs.getString("lastName"));
                doctor.setPhoneNumber(rs.getString("phoneNumber"));
                doctor.setSpeciality(rs.getString("speciality"));

                doctors.add(doctor);
            }
        }

        return doctors;
    }

    // UPDATE DOCTOR
    public void update(Doctor doctor) throws SQLException {

        String sql = "UPDATE doctors SET firstName=?, lastName=?, phoneNumber=?, speciality=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getFirstName());
            ps.setString(2, doctor.getLastName());
            ps.setString(3, doctor.getPhoneNumber());
            ps.setString(4, doctor.getSpeciality());
            ps.setInt(5, doctor.getId());

            ps.executeUpdate();
        }
    }

    // DELETE DOCTOR
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM doctors WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // FIND DOCTOR BY ID
    public Doctor findById(int id) throws SQLException {

        Doctor doctor = null;
        String sql = "SELECT * FROM doctors WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFirstName(rs.getString("firstName"));
                doctor.setLastName(rs.getString("lastName"));
                doctor.setPhoneNumber(rs.getString("phoneNumber"));
                doctor.setSpeciality(rs.getString("speciality"));
            }
        }

        return doctor;
    }
}
