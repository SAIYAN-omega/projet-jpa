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
//        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("connexion");
//        EntityManager entityManager = managerFactory.createEntityManager();
//        Match match = new Match();
//        Buteur buteur = new Buteur();
//        TirAuBut tirAuBut = new TirAuBut();
//        Path fichier1 = Paths.get("D:/results.csv");
//        Path fichier2 = Paths.get("D:/goalscorers.csv");
//        Path fichierTirAuBut = Paths.get("D:/shootouts.csv");
//        List<String> ligneFichierResult = Files.readAllLines(fichier1);
//        List<String> lines2 = Files.readAllLines(fichier2);
//        List<String> ligneFichierTirAuBut = Files.readAllLines(fichierTirAuBut);
//        List<Match> listeMatch = new ArrayList<>();
//        ligneFichierResult.remove(0);
//        lines2.remove(0);
//        ligneFichierTirAuBut.remove(0);
//        EntityTransaction transaction = entityManager.getTransaction();
//        match.ajouterMatchBdd(transaction,entityManager,ligneFichierResult,ligneFichierTirAuBut);
//        buteur.remplirButeur(lines2,transaction,entityManager);

        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("connexion");
        EntityManager entityManager = managerFactory.createEntityManager();
        Menu.demmarerApplication(entityManager);




    }
}
