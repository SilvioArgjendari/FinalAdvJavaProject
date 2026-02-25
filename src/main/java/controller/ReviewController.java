package controller;

import datatier.dao.ReviewDAO;
import datatier.persistence.entities.Review;
import java.io.Serializable;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ApplicationScoped
public class ReviewController implements IController<Review>, Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ReviewDAO reviewDAO;

    @Override
    public List<Review> index() {
        return reviewDAO.index();
    }

    @Override
    public Review show(Object key) {
        return reviewDAO.show(key);
    }

    @Override
    public void store(Review review) {
        reviewDAO.store(review);
    }

    @Override
    public void update(Review review) {
        reviewDAO.update(review);
    }

    @Override
    public void destroy(Review review) {
        reviewDAO.destroy(review);
    }

    public List<Review> findByUserId(int userId) {
        return reviewDAO.findByUserId(userId);
    }
}
