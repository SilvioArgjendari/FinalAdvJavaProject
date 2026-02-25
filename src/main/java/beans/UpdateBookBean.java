package beans;

import controller.BookController;
import datatier.persistence.entities.Book;
import java.io.Serializable;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("updateBookBean")
@ViewScoped
public class UpdateBookBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookController bookController;

    @Inject
    private AdminBean adminBean;

    private int bookId;
    private String title;
    private String author;
    private String publishingHouse;
    private String publicationYear;
    private String genre;
    private String dateAdded;
    private String synopsis;
    private String thumbnail;

    @PostConstruct
    public void init() {
        Map<String, String> map = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String idParam = map.get("bookId");
        if (idParam != null) {
            this.bookId = Integer.parseInt(idParam);
            Book book = bookController.show(bookId);
            populateBeanFromModel(book);
        }
    }

    public void populateBeanFromModel(Book book) {
        bookId = book.getId();
        title = book.getTitle();
        author = book.getAuthor();
        publicationYear = book.getPublicationYear();
        publishingHouse = book.getPublishingHouse();
        genre = book.getGenre();
        dateAdded = book.getDateAdded();
        synopsis = book.getSynopsis();
        thumbnail = book.getThumbnail();
    }

    public void populateModelFromBean(Book book) {
        book.setId(bookId);
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(publicationYear);
        book.setPublishingHouse(publishingHouse);
        book.setGenre(genre);
        book.setDateAdded(dateAdded);
        book.setSynopsis(synopsis);
        book.setThumbnail(thumbnail);
    }

    public void update() {
        Book book = bookController.show(bookId);
        populateModelFromBean(book);
        bookController.update(book);

        FacesContext.getCurrentInstance().getExternalContext().getFlash().put("confirmationMessage", "Book saved!");
        adminBean.loadBooks();
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublishingHouse() {
        return publishingHouse;
    }

    public void setPublishingHouse(String publishingHouse) {
        this.publishingHouse = publishingHouse;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}
