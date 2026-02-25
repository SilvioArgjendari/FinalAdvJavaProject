package api;

import controller.BookController;
import datatier.persistence.entities.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.inject.Inject;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

@WebService(serviceName = "BookSOAP")
public class BookSOAP {

    @Inject
    private BookController bookController;

    @WebMethod(operationName = "getBooks")
    public List<Book> getBooks(
            @WebParam(name = "title") String title,
            @WebParam(name = "author") String author,
            @WebParam(name = "genre") String genre,
            @WebParam(name = "min") String min,
            @WebParam(name = "max") String max) {

        // Validate at least one parameter supplied
        boolean hasTitle = title != null && !title.trim().isEmpty();
        boolean hasAuthor = author != null && !author.trim().isEmpty();
        boolean hasGenre = genre != null && !genre.trim().isEmpty();
        boolean hasMin = min != null && !min.trim().isEmpty();
        boolean hasMax = max != null && !max.trim().isEmpty();

        if (!hasTitle && !hasAuthor && !hasGenre && !hasMin && !hasMax) {
            return new ArrayList<>();
        }

        List<Book> results = bookController.search(
            hasTitle ? title : null,
            hasAuthor ? author : null,
            hasGenre ? genre : null
        );

        // Apply rating range filter if specified
        int minRating = hasMin ? Integer.parseInt(min) : 0;
        int maxRating = hasMax ? Integer.parseInt(max) : 5;

        return results.stream()
            .filter(b -> {
                double avg = bookController.getAverageReview(b.getId());
                return avg >= minRating && avg <= maxRating;
            })
            .collect(Collectors.toList());
    }
}
