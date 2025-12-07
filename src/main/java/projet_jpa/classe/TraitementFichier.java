package projet_jpa.classe;

import java.util.ArrayList;
import java.util.List;

public class TraitementFichier
{

    public static String[] nettoyerDonner(List<String> fichier,int indice)
    {
        String[] listeNettoyer = {};
        listeNettoyer = fichier.get(indice).split(",",-1);
        return listeNettoyer;
    }

    public static String[] separateurPrenomNom(String[] listeNettoyer)
    {
        String[] prenomNom = {};
        prenomNom = listeNettoyer[4].split(" ",2);
        return prenomNom;
    }

    public static String[] separateurDate(String[] listeNettoyer)
    {
        String[] Date = {};
        Date = listeNettoyer[0].split("-");
        return Date;
    }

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




}

