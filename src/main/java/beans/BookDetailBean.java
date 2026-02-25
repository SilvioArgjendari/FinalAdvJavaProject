package beans;

import controller.BookController;
import controller.ReviewController;
import datatier.persistence.entities.Book;
import datatier.persistence.entities.Review;
import datatier.persistence.entities.ReviewPK;
import java.io.Serializable;
import java.util.List;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("bookDetailBean")
@ViewScoped
public class BookDetailBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private BookController bookController;

    @Inject
    private ReviewController reviewController;

    @Inject
    private UserBean userBean;

    private int bookId;
    private Book book;
    private int newReviewStar = 3;
    private String newReviewComment;

    public void init() {
        book = bookController.show(bookId);
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getNewReviewStar() {
        return newReviewStar;
    }

    public void setNewReviewStar(int newReviewStar) {
        this.newReviewStar = newReviewStar;
    }

    public String getNewReviewComment() {
        return newReviewComment;
    }

    public void setNewReviewComment(String newReviewComment) {
        this.newReviewComment = newReviewComment;
    }

    public Double getAverageReview() {
        return bookController.getAverageReview(bookId);
    }

    public List<Review> getReviews() {
        if (book != null && book.getReviewList() != null) {
            return book.getReviewList();
        }
        return java.util.Collections.emptyList();
    }

    public boolean hasUserReviewed() {
        if (userBean == null || !userBean.hasCurrentUser() || book == null) {
            return false;
        }
        int userId = userBean.getCurrentUser().getId();
        ReviewPK pk = new ReviewPK(userId, bookId);
        Review existing = reviewController.show(pk);
        return existing != null;
    }

    public void addReview() {
        if (userBean == null || !userBean.hasCurrentUser()) {
            return;
        }
        int userId = userBean.getCurrentUser().getId();
        Review review = new Review(userId, bookId);
        review.setReviewStar(newReviewStar);
        review.setComment(newReviewComment);
        reviewController.store(review);

        // Reload book to reflect new review
        book = bookController.show(bookId);
        newReviewComment = "";
        newReviewStar = 3;

        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Review added", "Your review has been submitted."));
    }

    public void removeReview() {
        if (userBean == null || !userBean.hasCurrentUser()) {
            return;
        }
        int userId = userBean.getCurrentUser().getId();
        ReviewPK pk = new ReviewPK(userId, bookId);
        Review existing = reviewController.show(pk);
        if (existing != null) {
            reviewController.destroy(existing);
            book = bookController.show(bookId);
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Review removed", "Your review has been removed."));
        }
    }
}
