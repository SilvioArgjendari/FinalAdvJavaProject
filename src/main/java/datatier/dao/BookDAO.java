package datatier.dao;

import datatier.persistence.PersistenceUtil;
import datatier.persistence.entities.Book;
import java.util.ArrayList;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class BookDAO extends AbstractDAO<Book> {

    public BookDAO() {
        super(Book.class, "Book.findAllActive");
    }

    public List<Book> search(String title, String author, String genre) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            StringBuilder ql = new StringBuilder("SELECT b FROM Book b WHERE b.deleted = false ");
            List<String> params = new ArrayList<>();

            if (title != null && !title.trim().isEmpty()) {
                ql.append("AND LOWER(b.title) LIKE LOWER(:title) ");
                params.add("title");
            }
            if (author != null && !author.trim().isEmpty()) {
                ql.append("AND LOWER(b.author) LIKE LOWER(:author) ");
                params.add("author");
            }
            if (genre != null && !genre.trim().isEmpty()) {
                ql.append("AND LOWER(b.genre) LIKE LOWER(:genre) ");
                params.add("genre");
            }

            var query = em.createQuery(ql.toString(), Book.class);

            if (params.contains("title")) {
                query.setParameter("title", "%" + title + "%");
            }
            if (params.contains("author")) {
                query.setParameter("author", "%" + author + "%");
            }
            if (params.contains("genre")) {
                query.setParameter("genre", "%" + genre + "%");
            }

            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public Double getAverageReview(Integer bookId) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            Double avg = em.createQuery(
                "SELECT AVG(r.reviewStar) FROM Review r WHERE r.reviewPK.bookId = :bookId", Double.class)
                .setParameter("bookId", bookId)
                .getSingleResult();
            return avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
        } finally {
            em.close();
        }
    }

    public List<Book> getTopRated(int limit) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT b FROM Book b WHERE b.deleted = false AND b.reviewList IS NOT EMPTY " +
                "ORDER BY (SELECT AVG(r.reviewStar) FROM Review r WHERE r.reviewPK.bookId = b.id) DESC", Book.class)
                .setMaxResults(limit)
                .getResultList();
        } catch (Exception e) {
            // Fallback: if subquery ordering isn't supported, get all and sort
            List<Book> all = index();
            all.sort((a, b2) -> {
                double avgA = getAverageReview(a.getId());
                double avgB = getAverageReview(b2.getId());
                return Double.compare(avgB, avgA);
            });
            return all.subList(0, Math.min(limit, all.size()));
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }

    public List<Book> getMostRecent(int limit) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT b FROM Book b WHERE b.deleted = false ORDER BY b.id DESC", Book.class)
                .setMaxResults(limit)
                .getResultList();
        } finally {
            em.close();
        }
    }
}
