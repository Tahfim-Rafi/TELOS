package telos;
import telos.view.LandingPage;
import javax.swing.SwingUtilities;
import telos.dao.UserDAO;

public class Test {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LandingPage landingPage = new LandingPage(() -> {
                System.out.println("Get Started clicked!");
            });

            landingPage.setVisible(true);
        });
        UserDAO userDAO = new UserDAO();

        userDAO.insertUser(
                "sania",
                "sania@test.com",
                "test_hash"
        );

        userDAO.displayUsers();
    }
}




