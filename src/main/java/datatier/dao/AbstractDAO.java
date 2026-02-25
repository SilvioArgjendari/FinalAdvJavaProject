package datatier.dao;

import datatier.persistence.PersistenceUtil;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.persistence.EntityManager;

public abstract class AbstractDAO<T> implements IDAO<T> {

    private static final Logger LOG = Logger.getLogger(AbstractDAO.class.getName());

    private final Class<T> entityClass;
    private final String findAllQuery;

    protected AbstractDAO(Class<T> entityClass, String findAllQuery) {
        this.entityClass = entityClass;
        this.findAllQuery = findAllQuery;
    }

    @Override
    public List<T> index() {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            return em.createNamedQuery(findAllQuery, entityClass).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public T show(Object key) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            return em.find(entityClass, key);
        } finally {
            em.close();
        }
    }

    @Override
    public void store(T entity) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            LOG.log(Level.SEVERE, "Error storing entity", e);
            throw new RuntimeException("Error storing entity", e);
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public void update(T entity) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            LOG.log(Level.SEVERE, "Error updating entity", e);
            throw new RuntimeException("Error updating entity", e);
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public void destroy(T entity) {
        EntityManager em = PersistenceUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            T managed = em.merge(entity);
            em.remove(managed);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            LOG.log(Level.SEVERE, "Error destroying entity", e);
            throw new RuntimeException("Error destroying entity", e);
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }
}
