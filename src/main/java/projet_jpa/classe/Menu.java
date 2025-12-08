package projet_jpa.classe;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import javax.swing.plaf.synth.SynthTextAreaUI;
import javax.xml.crypto.dom.DOMCryptoContext;
import java.util.*;

public class Menu
{
    /**
     * Affiche le menu principal de l'application WikiFoot.
     */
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

    /**
     * Affiche le menu pour choisir le nombre de buteurs à afficher et autre.
     */
    public static void afficherMenu1()
    {
        System.out.println("choisisser le nombre de buteur ? max(13 588)");
        System.out.print("votre choix : ");
    }

    public static void afficherMenu2()
    {
        System.out.println("choisisser le nombre d'equipe ? max(317)");
        System.out.print("votre choix : ");
    }

    public static void afficherMenu4()
    {
        System.out.println("quelle equipe (sensible a la casse et nom en anglais) ");
        System.out.print("votre choix : ");
    }

    public static void afficherMenu3()
    {
        System.out.println("quelle tournois (senssible a la casse) ? ");
        System.out.print("votre choix : ");
    }

    public static void afficherMenu5()
    {
        System.out.println("quelle equipe (senssible a la casse) ? ");
        System.out.print("votre choix : ");
    }


    /**
     * Démarre l'application et gère l'interaction utilisateur via la console.
     *
     * @param entityManager L'EntityManager pour exécuter les requêtes JPA.
     */
    public static void demmarerApplication(EntityManager entityManager)
    {
        Scanner scanner = new Scanner(System.in);
        List<String> listButeur = new ArrayList<>();
        List<String> listEquipe = new ArrayList<>();
        int saisis = 0;
        int saisi = 0;
        do {
            afficherMenu();
            saisis = scanner.nextByte();
            switch (saisis)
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
                    afficherMenu3();
                    scanner.nextLine();
                    String nomTournois = scanner.nextLine();
                    listButeur = chercherLesMeilleurButeurParCompetition(entityManager,saisi,nomTournois);
                    afficherLesMeilleurButeur(listButeur);
                    break;
                case 3:
                    afficherMenu1();
                    saisi = scanner.nextInt();
                    afficherMenu5();
                    scanner.nextLine();
                    String nomequipe = scanner.nextLine();
                    listButeur = chercherLesMeilleursButeurParEquipe(entityManager,saisi,nomequipe);
                    // /!\ BUG : ça affiche en meme temps avec la methode afficherMenu
                    // solution : quand on fait un debuggage il y a pas le bug ça doit venir de ma machine peut etre ?
                    afficherLesMeilleurButeur(listButeur);
                    break;
                case 4:
                    afficherMenu2();
                    saisi = scanner.nextInt();
                    listEquipe = chercherMeilleurRatioEquipeDeVictoire(entityManager,saisi);
                    afficherLesMeilleurButeur(listEquipe);
                    break;
                case 5:
                    afficherMenu4();
                    scanner.nextLine();
                    String nomequipe1 = scanner.nextLine();
                    String nomequipe2 = scanner.nextLine();
                    listEquipe = chercherEntreDeuxEquipe(entityManager,nomequipe1,nomequipe2);
                    afficherLesMeilleurButeur(listEquipe);
                    break;
                    default:
                case 6:
                    System.out.println("fin du programme");
                    break;
            }
        } while (saisi != 6);
    }

    /**
     * Cherche les N meilleurs buteurs de tous les temps.
     *
     * @param entityManager L'EntityManager pour exécuter la requête.
     * @param max           Le nombre de buteurs à récupérer.
     * @return Une liste de chaînes de caractères décrivant les meilleurs buteurs.
     */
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

    /**
     * Affiche une liste de chaînes de caractères représentant les meilleurs buteurs ou équipes.
     *
     * @param listMeilleurButeurs La liste de chaînes à afficher.
     */
    public static void afficherLesMeilleurButeur(List<String> listMeilleurButeurs)
    {
        if(listMeilleurButeurs != null)
        {
            Iterator<String> iterator = listMeilleurButeurs.iterator();
            while (iterator.hasNext())
            {
                System.out.println(iterator.next());
            }
        }
        else
        {
            System.err.println("aucun donner a se sujet :(");
        }

    }

    /**
     * Cherche les N meilleurs buteurs d'une compétition donnée.
     *
     * @param entityManager L'EntityManager pour exécuter la requête.
     * @param max           Le nombre de buteurs à récupérer.
     * @param nomTournois   Le nom du tournoi.
     * @return Une liste de chaînes de caractères décrivant les meilleurs buteurs du tournoi.
     */
    public static List<String> chercherLesMeilleurButeurParCompetition(EntityManager entityManager,int max,String nomTournois)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        List<Joueur> listjoueur = new ArrayList<>();
        for (int i = 0; i < max; i++)
        {
            TypedQuery<Object[]> queryCompteur = entityManager.createQuery("select j, count(b) from Buteur b join b.listeMatch m join b.joueur j join m.tournois t where t.nom='"
                    + nomTournois + "' group by j order by count(b) desc",Object[].class);
            List<Object[]> listJoueurCompteur = queryCompteur.getResultList();
            if(listJoueurCompteur.size() != 0)
            {
                listjoueur.add((Joueur)listJoueurCompteur.get(i)[0]);
                ListMeilleurButeurEnString.add("prenom : " + listjoueur.get(i).getPrenom() + "  nom : " + listjoueur.get(i).getNom() + "     nombre de but : " + listJoueurCompteur.get(i)[1]);
            }
            else
            {
                ListMeilleurButeurEnString = null;
                break;
            }
        }
        return ListMeilleurButeurEnString;
    }

    /**
     * Cherche les N meilleurs buteurs d'une équipe donnée.
     *
     * @param entityManager L'EntityManager pour exécuter la requête.
     * @param max           Le nombre de buteurs à récupérer.
     * @param nomEquipe     Le nom de l'équipe.
     * @return Une liste de chaînes de caractères décrivant les meilleurs buteurs de l'équipe.
     */
    public static  List<String> chercherLesMeilleursButeurParEquipe(EntityManager entityManager,int max,String nomEquipe)
    {
        List<String> ListMeilleurButeurEnString = new ArrayList<>();
        List<Joueur> listjoueur = new ArrayList<>();
        TypedQuery<Joueur> query = entityManager.createQuery("select j from Joueur j join j.equipe e where e.nom='" + nomEquipe + "' order by j.nombreBut desc",Joueur.class);
        List<Joueur> listeMatch = query.getResultList();
        for (int i = 0; i < max; i++)
        {
            if(listeMatch.size() != 0)
            {
                ListMeilleurButeurEnString.add("prenom : " + listeMatch.get(i).getPrenom() + "  nom : " + listeMatch.get(i).getNom() + "    Total de but : " + listeMatch.get(i).getNombreBut());
            }
            else
            {
                ListMeilleurButeurEnString = null;
                break;

            }
        }
        return ListMeilleurButeurEnString;
    }

    /**
     * Cherche les N équipes ayant le meilleur ratio de victoire.
     *
     * @param entityManager L'EntityManager pour exécuter les requêtes.
     * @param max           Le nombre d'équipes à récupérer.
     * @return Une liste de chaînes de caractères décrivant le ratio de victoire des équipes.
     */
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

            if(listMatchCompteurJ.get(0) != 0 && listMatchCompteurG.size() != 0)
            {
                ratio = calculerRatio(listMatchCompteurJ.get(0),(Long)listMatchCompteurG.get(i)[1]);
                ListMeilleurButeurEnString.add("nom : " + listEquipe.get(i).getNom() + "     nombre de victoire : " + listMatchCompteurG.get(i)[1] + "/" + listMatchCompteurJ + "  ratio en pourçentage : " + ratio + "%" );
            }
            else
            {
                ListMeilleurButeurEnString = null;
                break;
            }
        }
        return ListMeilleurButeurEnString;
    }

    /**
     * Calcule le ratio de victoire en pourcentage.
     *
     * @param matchTotale Nombre total de matchs joués.
     * @param matchGagner Nombre de matchs gagnés.
     * @return Le ratio en pourcentage avec un chiffre après la virgule.
     */
    public static String calculerRatio(Long matchTotale,Long matchGagner)
    {
        double ratio = 0.0;
        ratio = (double)matchGagner / (double)matchTotale  * 100.0;
        String resultat = String.format("%.1f",ratio);
        return resultat;
    }

    /**
     * Cherche le pourcentage de victoire pour deux équipes données.
     *
     * @param entityManager L'EntityManager pour exécuter les requêtes.
     * @param nomequipe1    Nom de la première équipe.
     * @param nomEquipe2    Nom de la deuxième équipe.
     * @return Une liste de chaînes décrivant le nombre de victoires et le ratio pour chaque équipe.
     */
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

            if(nombreDeMatchJouer.get(0) != 0 && nombreDeMatchGagner.get(0) != 0)
            {
                ratio = calculerRatio(nombreDeMatchJouer.get(0),nombreDeMatchGagner.get(0));
                ListMeilleurButeurEnString.add("nom equipe : " + rechercheCibler[i] + "     nombre de victoire : " + nombreDeMatchGagner + "/" + nombreDeMatchJouer + "      ratio : " + ratio + "%");
            }
            else
            {
                ListMeilleurButeurEnString = null;
                break;
            }
        }
        return ListMeilleurButeurEnString;
    }



}
