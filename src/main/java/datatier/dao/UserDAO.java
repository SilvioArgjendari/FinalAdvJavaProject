package datatier.dao;

import datatier.persistence.PersistenceUtil;
import datatier.persistence.entities.User;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import util.PasswordUtil;

@ApplicationScoped
public class UserDAO extends AbstractDAO<User> implements UserIDAO {

    private static final Logger LOG = Logger.getLogger(UserDAO.class.getName());

    public UserDAO() {
        super(User.class, "User.findAllActive");
    }

    @Override
    public User authenticateUser(String email, String password) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            User user = em.createQuery(
                "SELECT u FROM User u WHERE u.email = :email AND u.deleted = false", User.class)
                .setParameter("email", email)
                .getSingleResult();

            if (PasswordUtil.verify(password, user.getPassword())) {
                return user;
            }
            return null;
        } catch (NoResultException e) {
            LOG.log(Level.INFO, "Authentication failed for email: {0}", email);
            return null;
        } finally {
            em.close();
        }
    }
}
