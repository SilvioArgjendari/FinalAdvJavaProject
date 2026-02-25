package datatier.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PersistenceUtil {

    private static final String PERSISTENCE_UNIT_NAME = "FinalAdvJavaProjectPU";
    private static final EntityManagerFactory EMF;

    static {
        EMF = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
    }

    public static EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }
}
