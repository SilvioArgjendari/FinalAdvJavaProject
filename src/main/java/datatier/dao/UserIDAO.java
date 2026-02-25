package datatier.dao;

import datatier.persistence.entities.User;

public interface UserIDAO extends IDAO<User> {

    User authenticateUser(String email, String password);
}
