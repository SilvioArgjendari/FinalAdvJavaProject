package beans;

import controller.UserController;
import datatier.persistence.entities.User;
import java.io.Serializable;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import util.PasswordUtil;

@Named("userBean")
@SessionScoped
public class UserBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserController userController;

    private User currentUser;
    private String name;
    private String surname;
    private String email;
    private String password;
    private String type;

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public boolean hasCurrentUser() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        if (hasCurrentUser())
            return "admin".equals(currentUser.getType());
        return false;
    }

    public boolean isStandard() {
        if (hasCurrentUser())
            return "standard".equals(currentUser.getType());
        return false;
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

    public void clearAttributes() {
        currentUser = null;
        name = "";
        surname = "";
        email = "";
        password = "";
    }

    public String updateProfile() {
        currentUser.setName(name);
        currentUser.setSurname(surname);
        currentUser.setEmail(email);
        if (password != null && !password.trim().isEmpty()) {
            currentUser.setPassword(PasswordUtil.hash(password));
        }

        userController.update(currentUser);

        return "index?faces-redirect=true";
    }

    public String login() {
        try {
            currentUser = userController.authenticateUser(email, password);
            if (currentUser == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login failed", "Invalid email or password."));
                return null;
            }
            if ("admin".equals(currentUser.getType())) {
                return "admin/admin-panel?faces-redirect=true";
            }
            return "index?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login failed", "An error occurred during login."));
            return null;
        }
    }

    public String logout() {
        clearAttributes();
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index?faces-redirect=true";
    }

    public String logoutAdmin() {
        clearAttributes();
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index?faces-redirect=true";
    }
}
