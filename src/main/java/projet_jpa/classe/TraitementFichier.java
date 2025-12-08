package projet_jpa.classe;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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

    public static Date convertirStringEnDate(String[] donnerNettoyer) throws ParseException {
//        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
//        int[] dateseparer = {};
//        dateseparer = separateurDate(donnerNettoyer);
//        calendar.set(dateseparer[0],dateseparer[1] - 1,dateseparer[2]);
        Date date = format.parse(donnerNettoyer[0]);
        return date;
    }




}

