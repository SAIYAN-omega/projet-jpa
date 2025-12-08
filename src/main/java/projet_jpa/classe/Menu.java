package projet_jpa.classe;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import javax.swing.plaf.synth.SynthTextAreaUI;
import javax.xml.crypto.dom.DOMCryptoContext;
import java.util.*;

public class Menu
{
    public static void afficherMenu()
    {
        System.out.println("----------------------WikiFoot--------------------------------------------------------------");
        System.out.println("1) Afficher les N meilleurs buteurs de tous les temps ");
        System.out.println("2) Afficher les N meilleurs buteurs d’une compétition donnée");
        System.out.println("3) Afficher les N meilleurs buteurs d’une équipe donnée");
        System.out.println("4) Afficher les N équipes qui ont gagné le plus de match en % ");
        System.out.println("5) Afficher les matchs entre 2 équipes données et afficher le % de victoire de chaque équipe");
        System.out.println("6) quitter");
        System.out.print("votre choix : ");
    }

    public static void afficherMenu1()
    {
        System.out.println("choisisser le nombre de buteur ? max(13 588)");
        System.out.println("votre choix : ");
    }

    public static void demmarerApplication(EntityManager entityManager)
    {
        afficherMenu();
        Scanner scanner = new Scanner(System.in);
        List<String> listButeur = new ArrayList<>();
        List<String> listEquipe = new ArrayList<>();
        int saisi = scanner.nextByte();

        while (saisi != 6)
        {
            switch (saisi)
            {
                case 1:
                    afficherMenu1();
                    saisi = scanner.nextInt();
                    listButeur = chercherLesMeilleurButeur(entityManager,saisi);
                    afficherLesMeilleurButeur(listButeur);
                    break;
                case 2:
                    afficherMenu1();
                    saisi = scanner.nextInt();
                    listButeur = chercherLesMeilleurButeurParCompetition(entityManager,saisi,"FIFA World Cup qualification");
                    afficherLesMeilleurButeur(listButeur);
                    break;
                case 3:
                    afficherMenu1();
                    saisi = scanner.nextInt();
                    listButeur = chercherLesMeilleursButeurParEquipe(entityManager,saisi,"France");
                    afficherLesMeilleurButeur(listButeur);
                    break;
                case 4:
                    afficherMenu1();
                    saisi = scanner.nextInt();
                    listEquipe = chercherMeilleurRatioEquipeDeVictoire(entityManager,saisi);
                    afficherLesMeilleurButeur(listEquipe);
                    break;
                case 5:
                    listEquipe = chercherEntreDeuxEquipe(entityManager,"France","Spain");
                    afficherLesMeilleurButeur(listEquipe);
                    break;
                    default:
                case 6:
                    System.out.println("a bientot");

            }
            afficherMenu();
            saisi = scanner.nextByte();
        }
    }

    public static List<String> chercherLesMeilleurButeur(EntityManager entityManager,int max)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        TypedQuery<Joueur> query = entityManager.createQuery("select j from Joueur j order by j.nombreBut desc",Joueur.class);
        List<Joueur> ListMeilleurButeur = query.getResultList();
        for (int i = 0; i < max; i++)
        {
            ListMeilleurButeurEnString.add("prenom : " + ListMeilleurButeur.get(i).getPrenom() + "  nom : " + ListMeilleurButeur.get(i).getNom() + "    Total de but : " + ListMeilleurButeur.get(i).getNombreBut());
        }
        return ListMeilleurButeurEnString;
    }

    public static void afficherLesMeilleurButeur(List<String> listMeilleurButeurs)
    {
        Iterator<String> iterator = listMeilleurButeurs.iterator();
        while (iterator.hasNext())
        {
            System.out.println(iterator.next());
        }
    }

    public static List<String> chercherLesMeilleurButeurParCompetition(EntityManager entityManager,int max,String nomTournois)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        List<Joueur> listjoueur = new ArrayList<>();
        for (int i = 0; i < max; i++)
        {
            TypedQuery<Object[]> queryCompteur = entityManager.createQuery("select j, count(b) from Buteur b join b.listeMatch m join b.joueur j join m.tournois t where t.nom='"
                    + nomTournois + "' group by j order by count(b) desc",Object[].class);
            List<Object[]> listJoueurCompteur = queryCompteur.getResultList();
            listjoueur.add((Joueur)listJoueurCompteur.get(i)[0]);
            ListMeilleurButeurEnString.add("prenom : " + listjoueur.get(i).getPrenom() + "  nom : " + listjoueur.get(i).getNom() + "     nombre de but : " + listJoueurCompteur.get(i)[1]);
        }
        return ListMeilleurButeurEnString;
    }

    public static  List<String> chercherLesMeilleursButeurParEquipe(EntityManager entityManager,int max,String nomEquipe)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        List<Joueur> listjoueur = new ArrayList<>();
        TypedQuery<Joueur> query = entityManager.createQuery("select j from Joueur j join j.equipe e where e.nom='" + nomEquipe + "' order by j.nombreBut desc",Joueur.class);
        List<Joueur> listeMatch = query.getResultList();
        for (int i = 0; i < max; i++)
        {
            ListMeilleurButeurEnString.add("prenom : " + listeMatch.get(i).getPrenom() + "  nom : " + listeMatch.get(i).getNom() + "    Total de but : " + listeMatch.get(i).getNombreBut());
        }

        return ListMeilleurButeurEnString;
    }

    public static List<String> chercherMeilleurRatioEquipeDeVictoire(EntityManager entityManager,int max)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        List<Equipe> listEquipe = new ArrayList<>();
        String ratio = "";
        for (int i = 0; i < max; i++)
        {
            TypedQuery<Object[]> queryCompteurG = entityManager.createQuery("select g, count(m) from Match m join m.equipGagnante g group by g order by count(m) desc",Object[].class);
            List<Object[]> listMatchCompteurG = queryCompteurG.getResultList();
            listEquipe.add((Equipe)listMatchCompteurG.get(i)[0]);

            TypedQuery<Long> queryCompteurJ = entityManager.createQuery("select count(m) from Match m join m.equipeHote h join m.equipInviter i where h.nom='"
                    + listEquipe.get(i).getNom() + "' or i.nom='" + listEquipe.get(i).getNom() + "'",Long.class);
            List<Long> listMatchCompteurJ = queryCompteurJ.getResultList();

            ratio = calculerRatio(listMatchCompteurJ.get(0),(Long)listMatchCompteurG.get(i)[1]);
            ListMeilleurButeurEnString.add("nom : " + listEquipe.get(i).getNom() + "     nombre de victoire : " + listMatchCompteurG.get(i)[1] + "/" + listMatchCompteurJ + "  ratio en pourçentage : " + ratio + "%" );
        }
        return ListMeilleurButeurEnString;
    }

    public static String calculerRatio(Long matchTotale,Long matchGagner)
    {
        double ratio = 0.0;
        ratio = (double)matchGagner / (double)matchTotale  * 100.0;
        String resultat = String.format("%.1f",ratio);
        return resultat;
    }

    public static List<String> chercherEntreDeuxEquipe(EntityManager entityManager,String nomequipe1,String nomEquipe2)
    {
        String[] rechercheCibler = {nomequipe1,nomEquipe2};
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        String ratio = "";
        for (int i = 0; i < rechercheCibler.length; i++)
        {
            TypedQuery<Long> queryCompteurG = entityManager.createQuery("select count(m) from Match m join m.equipGagnante g where g.nom='" + rechercheCibler[i] + "'", Long.class);
            List<Long> nombreDeMatchGagner = queryCompteurG.getResultList();

            TypedQuery<Long> queryCompteurJ = entityManager.createQuery("select count(m) from Match m join m.equipeHote h join m.equipInviter i where h.nom='"
                    + rechercheCibler[i] + "' or i.nom='" + rechercheCibler[1] + "'",Long.class);
            List<Long> nombreDeMatchJouer = queryCompteurJ.getResultList();

            ratio = calculerRatio(nombreDeMatchJouer.get(0),nombreDeMatchGagner.get(0));
            ListMeilleurButeurEnString.add("nom equipe : " + rechercheCibler[i] + "     nombre de victoire : " + nombreDeMatchGagner + "/" + nombreDeMatchJouer + "      ratio : " + ratio + "%");
        }
        return ListMeilleurButeurEnString;
    }



}
