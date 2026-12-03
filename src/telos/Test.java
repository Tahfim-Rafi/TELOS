package telos;


import telos.database.DatabaseConnection;
import java.sql.Connection;
public class Test{

    public static void main(String[] args) {

        try (Connection conn = DatabaseConnection.getConnection()) {

            System.out.println("TELOS database connected successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

