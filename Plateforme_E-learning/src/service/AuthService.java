package service;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public User login(String username, String password) throws Exception {
        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
            throw new Exception("Username et mot de passe obligatoires.");
        }

        User u = userDAO.findByUsername(username.trim());
        if (u == null) throw new Exception("Username incorrect.");

        if (!PasswordUtil.verifyPassword(password, u.getPasswordHash())) {
            throw new Exception("Mot de passe incorrect.");
        }
        return u;
    }

    public int register(String username, String password) throws Exception {
        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
            throw new Exception("Username et mot de passe obligatoires.");
        }

        User exists = userDAO.findByUsername(username.trim());
        if (exists != null) throw new Exception("Username déjà utilisé.");

        String hash = PasswordUtil.hashPassword(password);
        User u = new User(0, username.trim(), hash);
        return userDAO.create(u);
    }
}