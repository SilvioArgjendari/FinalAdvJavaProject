package datatier.dao;

import datatier.persistence.PersistenceUtil;
import datatier.persistence.entities.Review;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ReviewDAO extends AbstractDAO<Review> {

    public ReviewDAO() {
        super(Review.class, "Review.findAll");
    }

    public List<Review> findByUserId(int userId) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            return em.createNamedQuery("Review.findByReviewerId", Review.class)
                .setParameter("reviewerId", userId)
                .getResultList();
        } finally {
            em.close();
        }
    }
}
