package telos;

import telos.dao.UserDAO;
import telos.view.LandingPage;
import telos.view.LoginFrame;

import javax.swing.SwingUtilities;

public class Test {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LandingPage landingPage = new LandingPage(() -> {
                System.out.println("Get Started clicked!");
                new LoginFrame();
            });

            landingPage.setVisible(true);
            new LoginFrame();

            UserDAO userDAO = new UserDAO();
            userDAO.insertUser(
                    "sania",
                    "sania@test.com",
                    "test_hash"
            );
            userDAO.displayUsers();
        });
    }
}



