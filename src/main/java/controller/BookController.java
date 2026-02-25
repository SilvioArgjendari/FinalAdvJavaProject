package controller;

import datatier.dao.BookDAO;
import datatier.persistence.entities.Book;
import java.io.Serializable;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ApplicationScoped
public class BookController implements IController<Book>, Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookDAO bookDAO;

    @Override
    public List<Book> index() {
        return bookDAO.index();
    }

    @Override
    public Book show(Object key) {
        return bookDAO.show(key);
    }

    @Override
    public void store(Book book) {
        bookDAO.store(book);
    }

    @Override
    public void update(Book book) {
        bookDAO.update(book);
    }

    @Override
    public void destroy(Book book) {
        bookDAO.destroy(book);
    }

    public List<Book> search(String title, String author, String genre) {
        return bookDAO.search(title, author, genre);
    }

    public Double getAverageReview(Integer bookId) {
        return bookDAO.getAverageReview(bookId);
    }

    public List<Book> getTopRated(int limit) {
        return bookDAO.getTopRated(limit);
    }

    public List<Book> getMostRecent(int limit) {
        return bookDAO.getMostRecent(limit);
    }
}
