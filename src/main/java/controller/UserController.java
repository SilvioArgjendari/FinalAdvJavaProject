package controller;

import datatier.dao.UserDAO;
import datatier.persistence.entities.User;
import java.io.Serializable;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ApplicationScoped
public class UserController implements IController<User>, Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserDAO userDAO;

    @Override
    public List<User> index() {
        return userDAO.index();
    }

    @Override
    public User show(Object key) {
        return userDAO.show(key);
    }

    @Override
    public void store(User user) {
        userDAO.store(user);
    }

    @Override
    public void update(User user) {
        userDAO.update(user);
    }

    @Override
    public void destroy(User user) {
        userDAO.destroy(user);
    }

    public User authenticateUser(String email, String password) {
        return userDAO.authenticateUser(email, password);
    }
}
