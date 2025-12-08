package projet_jpa.classe;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class TraitementFichier
{
    /**
     * Nettoie une ligne d'un fichier CSV en la séparant par des virgules.
     *
     * @param fichier Liste des lignes du fichier CSV.
     * @param indice  Indice de la ligne à nettoyer.
     * @return Un tableau de chaînes représentant les champs de la ligne.
     */
    public static String[] nettoyerDonner(List<String> fichier,int indice)
    {
        String[] listeNettoyer = {};
        listeNettoyer = fichier.get(indice).split(",",-1);
        return listeNettoyer;
    }

    /**
     * Sépare le prénom et le nom d'un joueur à partir d'une ligne nettoyée.
     *
     * @param listeNettoyer Tableau contenant les données d'une ligne.
     * @return Un tableau de chaînes contenant le prénom et le nom du joueur.
     */
    public static String[] separateurPrenomNom(String[] listeNettoyer)
    {
        String[] prenomNom = {};
        prenomNom = listeNettoyer[4].split(" ",2);
        return prenomNom;
    }

    /**
     * Sépare la date contenue dans une ligne nettoyée en un tableau d'entiers [année, mois, jour].
     *
     * @param listeNettoyer Tableau contenant les données d'une ligne.
     * @return Tableau d'entiers représentant la date [année, mois, jour].
     */
    public static int[] separateurDate(String[] listeNettoyer)
    {
        int[] date = new int[3];
        String[] dateseparer = {};
        dateseparer = listeNettoyer[0].split("-");
        date[0] = Integer.parseInt(dateseparer[0]);
        date[1] = Integer.parseInt(dateseparer[1]);
        date[2] = Integer.parseInt(dateseparer[2]);
        return date;
    }

    /**
     * Transforme une valeur "TRUE" ou "FALSE" d'une ligne nettoyée en booléen.
     *
     * @param listeNettoyer Tableau contenant les données d'une ligne.
     * @param index         Indice de la valeur à convertir.
     * @return true si la valeur est différente de "FALSE", false sinon.
     */
    public static boolean TransformeStringEnBool(String[] listeNettoyer,int index)
    {
        boolean resultat;
        if(listeNettoyer[index].equals("FALSE"))
        {
            resultat = false;
        }
        else
        {
            resultat = true;
        }
        return resultat;
    }

    /**
     * Remplit une liste de tableaux de chaînes représentant chaque ligne nettoyée d'un fichier CSV.
     *
     * @param fichier Liste des lignes du fichier CSV.
     * @return Liste de tableaux de chaînes correspondant aux lignes nettoyées.
     */
    public static List<String[]> remplirListeDonneNettoyer(List<String> fichier)
    {
        String[] ligneNettoyer = {};
        List<String[]> listDonnerNettoyer = new ArrayList<>();
        for (int i = 0; i < fichier.size(); i++)
        {
            ligneNettoyer = nettoyerDonner(fichier,i);
            listDonnerNettoyer.add(ligneNettoyer);
        }
        return listDonnerNettoyer;
    }

    /**
     * Convertit la première valeur d'une ligne nettoyée représentant une date en un objet Date.
     *
     * @param donnerNettoyer Ligne nettoyée contenant la date au format "yyyy-MM-dd".
     * @return Objet Date correspondant à la valeur de la ligne.
     * @throws ParseException si la date n'est pas au format attendu.
     */
    public static Date convertirStringEnDate(String[] donnerNettoyer) throws ParseException
    {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse(donnerNettoyer[0]);
        return date;
    }




}

