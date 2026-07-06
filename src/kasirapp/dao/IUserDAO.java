package kasirapp.dao;

import kasirapp.model.User;

/**
 * Kontrak (interface) untuk operasi autentikasi user.
 */
public interface IUserDAO {

    User login(String username, String password);
}
