package telos;

import telos.dao.UserDAO;

public class Test {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        userDAO.insertUser(
                "sania",
                "sania@test.com",
                "test_hash"
        );

        userDAO.displayUsers();
    }
}


