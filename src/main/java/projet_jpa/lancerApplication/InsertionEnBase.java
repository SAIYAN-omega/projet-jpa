package projet_jpa.lancerApplication;

import projet_jpa.classe.Match;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.List;

public class InsertionEnBase
{
    public static void main(String[] args) throws IOException, ParseException {
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("connexion");
        EntityManager entityManager = managerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        Match match = new Match();

        Path fichierResultatMatch = Paths.get("D:/results.csv");
        Path fichierButeur = Paths.get("D:/goalscorers.csv");
        Path fichierTirAuBut = Paths.get("D:/shootouts.csv");

        List<String> contenuFichierResult = Files.readAllLines(fichierResultatMatch);
        List<String> contenuFichierButeur = Files.readAllLines(fichierButeur);
        List<String> contenuFichierTirAuBut = Files.readAllLines(fichierTirAuBut);

        //supprimer entete
        contenuFichierResult.remove(0);
        contenuFichierButeur.remove(0);
        contenuFichierTirAuBut.remove(0);

        match.ajouterMatchBdd(transaction,entityManager,contenuFichierResult,contenuFichierTirAuBut,contenuFichierButeur);
    }
}
