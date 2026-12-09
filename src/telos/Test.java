
package telos;

import telos.dao.UserDAO;
import telos.database.DatabaseInitializer;
import telos.view.*;

import javax.swing.SwingUtilities;
import java.util.concurrent.atomic.AtomicReference;

public class Test {

    public static void main(String[] args) {
        DatabaseInitializer.initialize();
        SwingUtilities.invokeLater(() -> {

            AtomicReference<LandingPage> landingRef =
                    new AtomicReference<>();

            LandingPage landingPage = new LandingPage(() -> {

                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);

                landingRef.get().setVisible(false);
            });

            landingRef.set(landingPage);
            landingPage.setVisible(true);

            // Database testing
            UserDAO userDAO = new UserDAO();

//            userDAO.insertUser(
//                    "sania",
//                    "sania@test.com",
//                    "test_hash"
//            );

            userDAO.displayUsers();
        });
    }
}
