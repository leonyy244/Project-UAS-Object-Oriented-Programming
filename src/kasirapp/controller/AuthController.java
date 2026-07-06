package kasirapp.controller;

import kasirapp.dao.IUserDAO;
import kasirapp.dao.UserDAO;
import kasirapp.model.User;

/**
 * Controller untuk proses autentikasi (login).
 * View hanya memanggil controller ini, tidak boleh akses DAO langsung.
 */
public class AuthController {

    private final IUserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAO();
    }

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            return null;
        }
        return userDAO.login(username.trim(), password);
    }
}
