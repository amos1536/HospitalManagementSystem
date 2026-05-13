package org.hms.dao;

import org.hms.model.Appointments;
import org.hms.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentsDao {

    // SAVE APPOINTMENT
    public void save(Appointments appointment) throws SQLException {

        String sql = "INSERT INTO appointments(patient_id, doctor_id, date, status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setTimestamp(3, Timestamp.valueOf(appointment.getDate()));
            ps.setString(4, appointment.getStatus());

            ps.executeUpdate();
        }
    }

    // FIND ALL APPOINTMENTS
    public List<Appointments> findAll() throws SQLException {

        List<Appointments> appointmentsList = new ArrayList<>();
        String sql = "SELECT * FROM appointments";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Appointments appointment = new Appointments();
                appointment.setId(rs.getInt("id"));
                appointment.setPatientId(rs.getInt("patient_id"));
                appointment.setDoctorId(rs.getInt("doctor_id"));
                appointment.setDate(rs.getTimestamp("date").toLocalDateTime());
                appointment.setStatus(rs.getString("status"));

                appointmentsList.add(appointment);
            }
        }

        return appointmentsList;
    }

    // UPDATE APPOINTMENT
    public void update(Appointments appointment) throws SQLException {

        String sql = "UPDATE appointments SET patient_id=?, doctor_id=?, date=?, status=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setTimestamp(3, Timestamp.valueOf(appointment.getDate()));
            ps.setString(4, appointment.getStatus());
            ps.setInt(5, appointment.getId());

            ps.executeUpdate();
        }
    }

    // DELETE APPOINTMENT
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM appointments WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // FIND APPOINTMENT BY ID
    public Appointments findAllBy(int id) throws SQLException {

        Appointments appointment = null;
        String sql = "SELECT * FROM appointments WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                appointment = new Appointments();
                appointment.setId(rs.getInt("id"));
                appointment.setPatientId(rs.getInt("patient_id"));
                appointment.setDoctorId(rs.getInt("doctor_id"));
                appointment.setDate(rs.getTimestamp("date").toLocalDateTime());
                appointment.setStatus(rs.getString("status"));
            }
        }

        return appointment;
    }
}
