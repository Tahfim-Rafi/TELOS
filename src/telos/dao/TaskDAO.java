
package telos.dao;

import telos.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    // CALCULATE XP BASED ON TASK DURATION
    public int calculateXP(int durationDays) {

        if (durationDays < 1) {
            return 2;
        } else if (durationDays <= 3) {
            return 5;
        } else if (durationDays <= 7) {
            return 10;
        } else if (durationDays <= 14) {
            return 20;
        } else if (durationDays <= 30) {
            return 50;
        } else {
            return 100;
        }
    }


    // CREATE: INSERT A NEW TASK
    public void insertTask(int userId, String title,
                           String description, int durationDays)
            throws SQLException {

        int xpReward = calculateXP(durationDays);

        String sql = """
            INSERT INTO tasks
            (user_id, title, description, duration_days, xp_reward)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setString(2, title);
            pstmt.setString(3, description);
            pstmt.setInt(4, durationDays);
            pstmt.setInt(5, xpReward);

            pstmt.executeUpdate();
        }
    }


    // READ: GET ALL TASKS BELONGING TO A USER
    public List<String[]> getUserTasks(int userId) {

        List<String[]> tasks = new ArrayList<>();

        String sql = """
            SELECT task_id, title, description,
                   duration_days, created_at, status, xp_reward
            FROM tasks
            WHERE user_id = ?
            ORDER BY task_id DESC
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    String[] task = {
                            String.valueOf(rs.getInt("task_id")),
                            rs.getString("title"),
                            rs.getString("description"),
                            String.valueOf(rs.getInt("duration_days")),
                            rs.getString("created_at"),
                            rs.getString("status"),
                            String.valueOf(rs.getInt("xp_reward"))
                    };

                    tasks.add(task);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;
    }


    // UPDATE: COMPLETE TASK AND AWARD XP
    public void completeTask(int taskId, int userId)
            throws SQLException {

        String updateTask = """
            UPDATE tasks
            SET status = 'completed',
                completed_at = CURRENT_TIMESTAMP,
                xp_awarded = 1
            WHERE task_id = ?
              AND user_id = ?
              AND status != 'completed'
              AND xp_awarded = 0
            """;

        String getXP = """
            SELECT xp_reward
            FROM tasks
            WHERE task_id = ? AND user_id = ?
            """;

        String updateUser = """
            UPDATE users
            SET total_xp = total_xp + ?
            WHERE user_id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int xpReward = 0;

                // First, update the task
                try (PreparedStatement pstmt =
                             conn.prepareStatement(updateTask)) {

                    pstmt.setInt(1, taskId);
                    pstmt.setInt(2, userId);

                    int rowsUpdated = pstmt.executeUpdate();

                    // Task was already completed or not found
                    if (rowsUpdated == 0) {
                        conn.commit();
                        return;
                    }
                }

                // Get the task's XP reward
                try (PreparedStatement pstmt =
                             conn.prepareStatement(getXP)) {

                    pstmt.setInt(1, taskId);
                    pstmt.setInt(2, userId);

                    try (ResultSet rs = pstmt.executeQuery()) {

                        if (rs.next()) {
                            xpReward = rs.getInt("xp_reward");
                        } else {
                            throw new SQLException("Task not found.");
                        }
                    }
                }

                // Add XP to the user's total
                try (PreparedStatement pstmt =
                             conn.prepareStatement(updateUser)) {

                    pstmt.setInt(1, xpReward);
                    pstmt.setInt(2, userId);

                    int rowsUpdated = pstmt.executeUpdate();

                    if (rowsUpdated == 0) {
                        throw new SQLException("User not found.");
                    }
                }

                // Save both changes
                conn.commit();

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }
}
