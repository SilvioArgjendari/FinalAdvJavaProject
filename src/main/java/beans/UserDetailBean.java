package beans;

import controller.UserController;
import datatier.persistence.entities.User;
import java.io.Serializable;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

@Named("userDetailBean")
@RequestScoped
public class UserDetailBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserController userController;

    private int id;
    private User user;

    public void init() {
        user = userController.show(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
