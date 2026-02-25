package beans;

import controller.BookController;
import datatier.persistence.entities.Book;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("bookBean")
@SessionScoped
public class BookBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookController bookController;

    private List<Book> allBooks;
    private List<Book> recentlyAddedBooks;
    private List<Book> topRatedBooks;
    private List<Book> filteredBooks;

    private String filterTitle;
    private String filterAuthor;
    private String lowerRange;
    private String upperRange;
    private String filterGenre;

    @PostConstruct
    public void init() {
        loadList();
        mostRecentlyAdded();
        bestRated();
    }

    public List<Book> getAllBooks() {
        return allBooks;
    }

    public void setAllBooks(List<Book> allBooks) {
        this.allBooks = allBooks;
    }

    public List<Book> getRecentlyAddedBooks() {
        return recentlyAddedBooks;
    }

    public void setRecentlyAddedBooks(List<Book> recentlyAddedBooks) {
        this.recentlyAddedBooks = recentlyAddedBooks;
    }

    public List<Book> getTopRatedBooks() {
        return topRatedBooks;
    }

    public void setTopRatedBooks(List<Book> topRatedBooks) {
        this.topRatedBooks = topRatedBooks;
    }

    public boolean hasBook() {
        return allBooks != null && !allBooks.isEmpty();
    }

    public List<Book> getFilteredBooks() {
        return filteredBooks != null ? filteredBooks : new ArrayList<>();
    }

    public void setFilteredBooks(List<Book> filteredBooks) {
        this.filteredBooks = filteredBooks;
    }

    public String getFilterTitle() {
        return filterTitle;
    }

    public void setFilterTitle(String filterTitle) {
        this.filterTitle = filterTitle;
    }

    public String getFilterAuthor() {
        return filterAuthor;
    }

    public void setFilterAuthor(String filterAuthor) {
        this.filterAuthor = filterAuthor;
    }

    public String getLowerRange() {
        return lowerRange;
    }

    public void setLowerRange(String lowerRange) {
        this.lowerRange = lowerRange;
    }

    public String getUpperRange() {
        return upperRange;
    }

    public void setUpperRange(String upperRange) {
        this.upperRange = upperRange;
    }

    public String getFilterGenre() {
        return filterGenre;
    }

    public void setFilterGenre(String filterGenre) {
        this.filterGenre = filterGenre;
    }

    public void loadList() {
        allBooks = bookController.index();
    }

    public String actionReload() {
        loadList();
        mostRecentlyAdded();
        bestRated();
        return "index?faces-redirect=true";
    }

    public void mostRecentlyAdded() {
        recentlyAddedBooks = bookController.getMostRecent(5);
    }

    public void bestRated() {
        topRatedBooks = bookController.getTopRated(5);
    }

    public Double getAverageReview(Integer id) {
        return bookController.getAverageReview(id);
    }

    public String filter() {
        List<Book> list = bookController.search(filterTitle, filterAuthor, filterGenre);

        int lower = 0;
        int upper = 5;
        try {
            if (lowerRange != null && !lowerRange.trim().isEmpty()) {
                lower = Integer.parseInt(lowerRange);
            }
            if (upperRange != null && !upperRange.trim().isEmpty()) {
                upper = Integer.parseInt(upperRange);
            }
        } catch (NumberFormatException e) {
            // keep defaults
        }

        final int lowerBound = lower;
        final int upperBound = upper;

        filteredBooks = list.stream()
            .filter(book -> {
                double avg = bookController.getAverageReview(book.getId());
                return avg >= lowerBound && avg <= upperBound;
            })
            .collect(Collectors.toList());

        return "";
    }
}
