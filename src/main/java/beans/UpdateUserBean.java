package beans;

import controller.UserController;
import datatier.persistence.entities.User;
import java.io.Serializable;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("updateUserBean")
@ViewScoped
public class UpdateUserBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserController userController;

    @Inject
    private AdminBean adminBean;

    private int id;
    private String name;
    private String surname;
    private String email;
    private String password;
    private String type;

    @PostConstruct
    public void init() {
        Map<String, String> map = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String idParam = map.get("id");
        if (idParam != null) {
            this.id = Integer.parseInt(idParam);
            User user = userController.show(id);
            populateBeanFromModel(user);
        }
    }

    public void populateBeanFromModel(User user) {
        id = user.getId();
        name = user.getName();
        surname = user.getSurname();
        email = user.getEmail();
        password = user.getPassword();
        type = user.getType();
    }

    public void populateModelFromBean(User user) {
        user.setId(id);
        user.setName(name);
        user.setSurname(surname);
        user.setEmail(email);
        user.setPassword(password);
        user.setType(type);
    }

    public void update() {
        User user = userController.show(id);
        populateModelFromBean(user);
        userController.update(user);

        FacesContext.getCurrentInstance().getExternalContext().getFlash().put("confirmationMessage", "User saved!");
        adminBean.loadUsers();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
