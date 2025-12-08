package projet_jpa.lancerApplication;

import projet_jpa.classe.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class LancerApplication
{
    public static void main(String[] args) throws IOException, ParseException {
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("connexion");
        EntityManager entityManager = managerFactory.createEntityManager();
        Menu.demmarerApplication(entityManager);
    }
}
