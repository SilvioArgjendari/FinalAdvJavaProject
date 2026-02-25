package beans;

import controller.BookController;
import controller.UserController;
import datatier.persistence.entities.Book;
import datatier.persistence.entities.User;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("adminBean")
@SessionScoped
public class AdminBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookController bookController;

    @Inject
    private UserController userController;

    private String filterUserName;
    private String filterBookTitle;

    private List<Book> bookList;
    private List<User> userList;

    @PostConstruct
    public void init() {
        loadBooks();
        loadUsers();
    }

    public String getFilterUserName() {
        return filterUserName;
    }

    public void setFilterUserName(String filterUserName) {
        this.filterUserName = filterUserName;
    }

    public String getFilterBookTitle() {
        return filterBookTitle;
    }

    public void setFilterBookTitle(String filterBookName) {
        this.filterBookTitle = filterBookName;
    }

    public List<Book> getBookList() {
        return bookList;
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public String filterBook() {
        List<Book> temp = bookController.index();

        bookList = temp.stream()
            .filter(book -> book.getTitle().toLowerCase().contains(
                filterBookTitle != null ? filterBookTitle.toLowerCase() : ""))
            .collect(Collectors.toList());

        return "";
    }

    public String filterUser() {
        List<User> temp = userController.index();

        userList = temp.stream()
            .filter(user -> user.getName().toLowerCase().contains(
                filterUserName != null ? filterUserName.toLowerCase() : ""))
            .collect(Collectors.toList());

        return "";
    }

    public void loadBooks() {
        bookList = bookController.index();
    }

    public void loadUsers() {
        userList = userController.index();
    }

    public void removeBook(Integer id) {
        Book book = bookController.show(id);
        book.setDeleted(true);
        bookController.update(book);
        loadBooks();
    }

    public void removeUser(Integer id) {
        User user = userController.show(id);
        user.setDeleted(true);
        userController.update(user);
        loadUsers();
    }
}
