package until;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManegerUntil{
    private static final EntityManagerFactory em =
            Persistence.createEntityManagerFactory("default");

    public static EntityManager getEntityManager() {
        return em.createEntityManager();
    }
}
