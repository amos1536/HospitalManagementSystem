package org.hms.dao;

import org.hms.model.Queue;
import org.hms.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QueueDao {

    // SAVE QUEUE
    public void save(Queue queue) throws SQLException {

        String sql = "INSERT INTO queue(patient_id, queue_number, status) " +
                "VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, queue.getPatientId());
            ps.setInt(2, queue.getQueueNumber());
            ps.setString(3, queue.getStatus());

            ps.executeUpdate();
        }
    }

    // FIND ALL QUEUE RECORDS
    public List<Queue> findAll() throws SQLException {

        List<Queue> queueList = new ArrayList<>();
        String sql = "SELECT * FROM queue";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Queue queue = new Queue();
                queue.setId(rs.getInt("id"));
                queue.setPatientId(rs.getInt("patient_id"));
                queue.setQueueNumber(rs.getInt("queue_number"));
                queue.setStatus(rs.getString("status"));

                queueList.add(queue);
            }
        }

        return queueList;
    }

    // UPDATE QUEUE
    public void update(Queue queue) throws SQLException {

        String sql = "UPDATE queue SET patient_id=?, queue_number=?, status=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, queue.getPatientId());
            ps.setInt(2, queue.getQueueNumber());
            ps.setString(3, queue.getStatus());
            ps.setInt(4, queue.getId());

            ps.executeUpdate();
        }
    }

    // DELETE QUEUE RECORD
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM queue WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // FIND QUEUE BY ID
    public Queue findBy(int id) throws SQLException {

        Queue queue = null;
        String sql = "SELECT * FROM queue WHERE id=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                queue = new Queue();
                queue.setId(rs.getInt("id"));
                queue.setPatientId(rs.getInt("patient_id"));
                queue.setQueueNumber(rs.getInt("queue_number"));
                queue.setStatus(rs.getString("status"));
            }
        }

        return queue;
    }
}
