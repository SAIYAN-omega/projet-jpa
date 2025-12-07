package projet_jpa.classe;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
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

    public static void demmarerApplication(EntityManager entityManager)
    {
        afficherMenu();
        Scanner scanner = new Scanner(System.in);
        List<Joueur> listButeur = new ArrayList<>();
        List<Buteur> listButeurTournois = new ArrayList<>();
        List<Match> equipeGagnante = new ArrayList<>();
        List<Match> equipeHote = new ArrayList<>();
        List<Match> equipeInviter = new ArrayList<>();
        int saisi = scanner.nextByte();

        while (saisi != 6)
        {
            switch (saisi)
            {
                case 1:
                    listButeur = requete1(entityManager);
                    afficherRequete1(listButeur);
                    break;
                case 2:
                    listButeurTournois = requete2(entityManager,"Friendly");
                    compterBut(listButeurTournois);
                    break;
                case 3:
                    listButeur = requete3(entityManager,"France");
                    compterButRequete3(listButeur);
                    break;
                case 4:
                    equipeGagnante = requete4EquipeGagnante(entityManager);
                    compterVictoire(equipeGagnante);
                    break;
                case 5:
                    equipeInviter = requete5Aller(entityManager,"France","Spain");
                    equipeHote = requete5Aller(entityManager,"Spain","France");
                    compterVictoire(equipeInviter);
                    compterVictoire(equipeHote);
                    break;
                    default:

            }
            afficherMenu();
            saisi = scanner.nextByte();
        }
    }

    public static List<Joueur> requete1(EntityManager entityManager)
    {
        TypedQuery<Joueur> query = entityManager.createQuery("select j from Joueur j where j.nombreBut between 20 and 100 order by j.nombreBut desc",Joueur.class);
        List<Joueur> listMeilleurButeur = query.getResultList();
        return listMeilleurButeur;
    }

    public static void afficherRequete1(List<Joueur> listMeilleurButeur)
    {
        for (int i = 0; i < listMeilleurButeur.size(); i++)
        {
            System.out.println("#" + (i + 1) + "    prenom : " + listMeilleurButeur.get(i).getPrenom() + "      nom : " + listMeilleurButeur.get(i).getNom() + "        nombre BUT : " + listMeilleurButeur.get(i).getNombreBut());
        }
    }

    public static List<Buteur> requete2(EntityManager entityManager,String tournois)
    {
        TypedQuery<Buteur> query = entityManager.createQuery("select b from Buteur b join b.equipe e join e.tournois t where t.nom='"+tournois+"'",Buteur.class);
        List<Buteur> listMeilleurButeur = query.getResultList();
        return listMeilleurButeur;
    }

    public static void compterBut(List<Buteur> listButeur)
    {
        HashMap<String,Integer> compteurs = new HashMap<>();

        for (int i = 0; i < listButeur.size(); i++)
        {
            Buteur buteur = listButeur.get(i);
            String nom = "Prenom : " + buteur.getJoueur().getPrenom() + "   nom : " + buteur.getJoueur().getNom();

            Integer compteur = compteurs.get(nom);
            if(compteur == null)
            {
                compteur = 0;
            }
            compteur++;
            compteurs.put(nom,compteur);
        }
        Set<String> nom = compteurs.keySet();
        Iterator<String> iterator = nom.iterator();
        System.out.println("voici tous les buteurs de la competition : " + listButeur.get(0).getEquipe().getTournois());
        while (iterator.hasNext())
        {
            String noms = iterator.next();;
            Integer nombreBut = compteurs.get(noms);
            System.out.println(noms + "     nombre de but : " + nombreBut);
        }
    }

    public static List<Joueur> requete3(EntityManager entityManager,String nomEquipe)
    {
        TypedQuery<Joueur> query = entityManager.createQuery("select j from Joueur j join j.equipe e where e.nom='" + nomEquipe + "'",Joueur.class);
        List<Joueur> listMeilleurButeur = query.getResultList();
        return listMeilleurButeur;
    }

    public static void compterButRequete3(List<Joueur> listButeur)
    {
        for (int i = 0; i < listButeur.size(); i++)
        {
            System.out.println("Prenoms : " + listButeur.get(i).getPrenom() + "     nom : " + listButeur.get(i).getNom() + " nombreBut : " + listButeur.get(i).getNombreBut());
        }
    }

    public static List<Match> requete4EquipeGagnante(EntityManager entityManager)
    {
        TypedQuery<Match> query = entityManager.createQuery("select m from Match m ", Match.class);
        List<Match> listEquipeGagnante = query.getResultList();
        return listEquipeGagnante;
    }

    public static void compterVictoire(List<Match> ListEquipGagnante)
    {
        HashMap<String,Integer> compteurGagnant = new HashMap<>();
        HashMap<String,Integer> compteursHote = new HashMap<>();
        HashMap<String,Integer> compteurInviter = new HashMap<>();

        for (int i = 0; i < ListEquipGagnante.size(); i++)
        {
            Equipe equipeGagnante = ListEquipGagnante.get(i).getEquipGagnante();
            Equipe equipeHote = ListEquipGagnante.get(i).getEquipeHote();
            Equipe equipeInviter = ListEquipGagnante.get(i).getEquipInviter();
            if(equipeGagnante != null)
            {
                String nomEquipeGagnante = "nom : " + equipeGagnante.getNom();

                Integer compteurGagnants = compteurGagnant.get(nomEquipeGagnante);

                if(compteurGagnants == null)
                {
                    compteurGagnants = 0;
                }
                compteurGagnants++;
                compteurGagnant.put(nomEquipeGagnante,compteurGagnants);
            }
            String nomEquipeHote = "nom : " + equipeHote.getNom();
            String nomEquipeInviter = "nom : " + equipeInviter.getNom();
            Integer compteurHotes = compteursHote.get(nomEquipeHote);
            Integer compteurInviters = compteurInviter.get(nomEquipeInviter);
            if(compteurHotes == null)
            {
                compteurHotes = 0;
            }
            if(compteurInviters == null)
            {
                compteurInviters = 0;
            }
            compteurHotes++;
            compteurInviters++;
            compteursHote.put(nomEquipeHote,compteurHotes);
            compteurInviter.put(nomEquipeInviter,compteurInviters);
        }
        Set<String> nomInviter = compteurInviter.keySet();
        Set<String> nomgagnant = compteurGagnant.keySet();
        Set<String> nomHote = compteursHote.keySet();
        Iterator<String> iterator = nomInviter.iterator();
        while (iterator.hasNext())
        {
            String noms = iterator.next();
            Integer nombreVictoire = compteurGagnant.getOrDefault(noms,0);
            Integer nombreMatcDisputer = compteurInviter.getOrDefault(noms,0) + compteursHote.getOrDefault(noms,0);
            if(nombreVictoire != null)
            {
                System.out.println("nom : " + noms + " ratio Victoire : " +  nombreVictoire/nombreMatcDisputer);
                System.out.println(nombreVictoire + " / " + nombreMatcDisputer);
            }
            else
            {
                System.out.println("nom : " + noms + " ratio Victoire : " +  0);
                System.out.println(0 + " / " + nombreMatcDisputer);
            }


        }

    }

    public static List<Match> requete5Aller(EntityManager entityManager,String equipe1,String equipe2)
    {
        TypedQuery<Match> query = entityManager.createQuery("select m from Match m join m.equipeHote h join m.equipInviter i where h.nom='" + equipe1 + "' and i.nom='" + equipe2 + "'", Match.class);
        List<Match> listEquipeGagnante = query.getResultList();
        return listEquipeGagnante;
    }

    public static List<Match> requete5Retour(EntityManager entityManager,String equipe1,String equipe2)
    {
        TypedQuery<Match> query = entityManager.createQuery("select m from Match m join m.equipeHote h join m.equipInviter i where h.nom='" + equipe2 + "' and i.nom='" + equipe1 + "'", Match.class);
        List<Match> listEquipeGagnante = query.getResultList();
        return listEquipeGagnante;
    }




















}
