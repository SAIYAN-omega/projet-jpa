package projet_jpa.lancerApplication;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class LancerApplication
{
    public static void main(String[] args)
    {
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("connexion");
        EntityManager entityManager = managerFactory.createEntityManager();
    }
}
