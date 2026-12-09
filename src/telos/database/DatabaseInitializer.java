
package telos.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseInitializer {

    public static void initialize() {

        String usersTable = """
            CREATE TABLE IF NOT EXISTS users (
                user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT NOT NULL UNIQUE,
                email TEXT NOT NULL UNIQUE,
                password_hash TEXT NOT NULL,
                total_xp INTEGER DEFAULT 0
            )
            """;

        String tasksTable = """
            CREATE TABLE IF NOT EXISTS tasks (
                task_id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER NOT NULL,
                title TEXT NOT NULL,
                description TEXT,
                duration_days INTEGER NOT NULL DEFAULT 1,
                status TEXT DEFAULT 'pending',
                xp_reward INTEGER DEFAULT 0,
                created_at TEXT DEFAULT CURRENT_TIMESTAMP,
                completed_at TEXT,
                xp_awarded INTEGER DEFAULT 0,
                FOREIGN KEY (user_id) REFERENCES users(user_id)
                    ON DELETE CASCADE
            )
            """;

        String challengesTable = """
            CREATE TABLE IF NOT EXISTS challenges (
                challenge_id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                description TEXT,
                duration INTEGER,
                xp_reward INTEGER DEFAULT 0
            )
            """;

        String userChallengesTable = """
            CREATE TABLE IF NOT EXISTS user_challenges (
                user_id INTEGER NOT NULL,
                challenge_id INTEGER NOT NULL,
                start_date TEXT DEFAULT CURRENT_TIMESTAMP,
                status TEXT DEFAULT 'active',
                completion_date TEXT,

                PRIMARY KEY (user_id, challenge_id),

                FOREIGN KEY (user_id)
                    REFERENCES users(user_id)
                    ON DELETE CASCADE,

                FOREIGN KEY (challenge_id)
                    REFERENCES challenges(challenge_id)
                    ON DELETE CASCADE
            )
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(usersTable);
            stmt.execute(tasksTable);

            // Add duration_days to an existing tasks table if missing
            try {
                stmt.executeUpdate("""
                    ALTER TABLE tasks
                    ADD COLUMN duration_days INTEGER NOT NULL DEFAULT 1
                    """);
            } catch (SQLException e) {
                // Ignore only if the column already exists
                if (!e.getMessage().contains("duplicate column name")) {
                    throw e;
                }
            }

            stmt.execute(challengesTable);
            stmt.execute(userChallengesTable);

            System.out.println("All TELOS tables created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
