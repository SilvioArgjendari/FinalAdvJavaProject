package beans;

import controller.UserController;
import datatier.persistence.entities.User;
import java.io.Serializable;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import util.PasswordUtil;

@Named("createUserBean")
@RequestScoped
public class CreateUserBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserController userController;

    @Inject
    private AdminBean adminBean;

    private String name;
    private String surname;
    private String email;
    private String password;
    private String type;

    private User initUser() {
        User user = new User();
        user.setName(name);
        user.setSurname(surname);
        user.setEmail(email);
        user.setPassword(PasswordUtil.hash(password));
        user.setType(type);
        return user;
    }

    public String create() {
        User user = initUser();
        userController.store(user);
        adminBean.loadUsers();
        return "admin/admin-panel?faces-redirect=true";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
