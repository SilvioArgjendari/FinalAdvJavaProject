package beans;

import controller.ReviewController;
import datatier.persistence.entities.Review;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("myReviewsBean")
@RequestScoped
public class MyReviewsBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ReviewController reviewController;

    @Inject
    private UserBean userBean;

    private List<Review> myReviewsList;

    @PostConstruct
    public void init() {
        if (userBean != null && userBean.hasCurrentUser()) {
            myReviewsList = reviewController.findByUserId(userBean.getCurrentUser().getId());
        } else {
            myReviewsList = new ArrayList<>();
        }
    }

    public List<Review> getMyReviewsList() {
        return myReviewsList;
    }

    public void setMyReviewsList(List<Review> myReviewsList) {
        this.myReviewsList = myReviewsList;
    }

    public void removeReview(Review review) {
        reviewController.destroy(review);

        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Review removed", "Your review has been removed."));

        // Reload list
        if (userBean != null && userBean.hasCurrentUser()) {
            myReviewsList = reviewController.findByUserId(userBean.getCurrentUser().getId());
        }
    }
}
