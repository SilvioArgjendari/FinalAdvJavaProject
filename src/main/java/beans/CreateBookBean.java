package beans;

import controller.BookController;
import datatier.persistence.entities.Book;
import java.io.Serializable;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("createBookBean")
@RequestScoped
public class CreateBookBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookController bookController;

    @Inject
    private AdminBean adminBean;

    private String title;
    private String author;
    private String publishingHouse;
    private String publicationYear;
    private String genre;
    private String dateAdded;
    private String synopsis;
    private String thumbnail;

    private Book initBook() {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublishingHouse(publishingHouse);
        book.setPublicationYear(publicationYear);
        book.setGenre(genre);
        book.setDateAdded(dateAdded);
        book.setSynopsis(synopsis);
        book.setThumbnail(thumbnail);
        return book;
    }

    public String create() {
        Book book = initBook();
        bookController.store(book);
        adminBean.loadBooks();
        return "admin/admin-panel?faces-redirect=true";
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
