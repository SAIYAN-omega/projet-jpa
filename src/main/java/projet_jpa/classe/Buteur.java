package projet_jpa.classe;

import javax.persistence.*;
import javax.xml.crypto.Data;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Buteur")
public class Buteur
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
//    @Column(name = "nom")
//    private String nom;
//    @Column(name = "prenom")
//    private String prenom;
    @Column(name = "minuteBut")
    private int minuteBut;
    @Column(name = "butCsc")
    private boolean butCsc;
    @Column(name = "butPenalty")
    private boolean butPenalty;

    @ManyToMany
    @JoinTable(name = "BUT_MAT",
            joinColumns = @JoinColumn(name = "ID_but",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "ID_mat",referencedColumnName = "id"))
    private List<Match> listeMatch;

    @ManyToOne
    @JoinColumn(name = "ID_equipe")
    private Equipe equipe;

    @ManyToOne
    @JoinColumn(name = "ID_joueur")
    private Joueur joueur;


    /**
     * Constructeur par défaut.
     * Initialise la liste des matchs à une nouvelle ArrayList vide.
     */
    public Buteur() {
        this.listeMatch = new ArrayList<>();
    }

    /**
     * Constructeur paramétré.
     *
     * @param minuteBut Le minute du but marqué.
     * @param butCsc    Indique si le but est un but contre son camp (true) ou non (false).
     * @param butPenalty Indique si le but est marqué sur penalty (true) ou non (false).
     * @param equipe    L'équipe du joueur ayant marqué le but.
     * @param joueur    Le joueur qui a marqué le but.
     */
    public Buteur(int minuteBut, boolean butCsc, boolean butPenalty, Equipe equipe, Joueur joueur) {
        this.minuteBut = minuteBut;
        this.butCsc = butCsc;
        this.butPenalty = butPenalty;
        this.listeMatch = new ArrayList<>();
        this.equipe = equipe;
        this.joueur = joueur;
    }


    /**
     * Récupère la liste des matchs associés à ce buteur.
     *
     * @return La liste des matchs.
     */
    public List<Match> getListeMatch() {
        return listeMatch;
    }


    /**
     * Définit la liste des matchs associés à ce buteur.
     *
     * @param listeMatch La nouvelle liste de matchs.
     */
    public void setListeMatch(List<Match> listeMatch) {
        this.listeMatch = listeMatch;
    }

    /**
     * Récupère l'équipe du joueur.
     *
     * @return L'équipe.
     */

    public Equipe getEquipe() {
        return equipe;
    }

    /**
     * Définit l'équipe du joueur.
     *
     * @param equipe L'équipe à associer au joueur.
     */
    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    /**
     * Récupère la minute du but.
     *
     * @return La minute du but.
     */
    public int getMinuteBut() {
        return minuteBut;
    }

    /**
     * Définit la minute du but.
     *
     * @param minuteBut La minute à définir.
     */
    public void setMinuteBut(int minuteBut) {
        this.minuteBut = minuteBut;
    }

    /**
     * Indique si le but est un but contre son camp.
     *
     * @return true si c'est un CSC, false sinon.
     */
    public boolean isButCsc() {
        return butCsc;
    }

    /**
     * Définit si le but est un but contre son camp.
     *
     * @param butCsc true si c'est un CSC, false sinon.
     */
    public void setButCsc(boolean butCsc) {
        this.butCsc = butCsc;
    }

    /**
     * Indique si le but est marqué sur penalty.
     *
     * @return true si c'est un penalty, false sinon.
     */
    public boolean isButPenalty() {
        return butPenalty;
    }

    /**
     * Définit si le but est marqué sur penalty.
     *
     * @param butPenalty true si c'est un penalty, false sinon.
     */
    public void setButPenalty(boolean butPenalty) {
        this.butPenalty = butPenalty;
    }

    /**
     * Récupère le joueur ayant marqué le but.
     *
     * @return Le joueur.
     */
    public Joueur getJoueur() {
        return joueur;
    }

    /**
     * Définit le joueur ayant marqué le but.
     *
     * @param joueur Le joueur à associer au but.
     */
    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    /**
     * Remplit une liste de buteurs à partir d'une liste de chaînes représentant les données.
     * Cette méthode crée et persiste les instances de Buteur associées à un match donné.
     *
     * @param lines         La liste de chaînes contenant les données des buteurs.
     * @param match         Le match auquel les buteurs sont associés.
     * @param transaction   La transaction JPA utilisée pour persister les objets.
     * @param entityManager L'EntityManager utilisé pour les opérations JPA.
     * @return Une liste de Buteur remplie et persistée correspondant aux données fournies.
     * @throws ParseException Si une date fournie dans les données ne peut pas être parsée.
     */
    public static List<Buteur> remplirButeur(List<String> lines,Match match , EntityTransaction transaction,EntityManager entityManager) throws ParseException
    {
        Equipe equipe = new Equipe();
        Joueur joueur = new Joueur();
        String[] donnerNettoyer = {};
        boolean butCsc = false;
        boolean penalty = false;
        int minuteBut = 0;
        List<Buteur> listeButeur = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++)
        {
            Buteur buteur = new Buteur();
            donnerNettoyer = TraitementFichier.nettoyerDonner(lines,i);
            Date dateBut = TraitementFichier.convertirStringEnDate(donnerNettoyer);
            if(!dateBut.after(match.getDateDebut()))
            {
                if(dateBut.equals(match.getDateDebut()))
                {
                    buteur.getListeMatch().add(match);

                    joueur = joueur.remplirJoueur(donnerNettoyer,transaction,entityManager);
                    buteur.setJoueur(joueur);

                    equipe = equipe.equipeQuiAMarquer(donnerNettoyer[3],entityManager);
                    buteur.setEquipe(equipe);

                    penalty = TraitementFichier.TransformeStringEnBool(donnerNettoyer,7);
                    buteur.setButPenalty(penalty);

                    butCsc = TraitementFichier.TransformeStringEnBool(donnerNettoyer,6);
                    buteur.setButCsc(butCsc);

                    if(!donnerNettoyer[5].equals("NA"))
                    {
                        buteur.setMinuteBut(Integer.parseInt(donnerNettoyer[5]));
                    }
                    else
                    {
                        buteur.setMinuteBut(0);
                    }

                    transaction.begin();
                    entityManager.persist(buteur);
                    entityManager.flush();
                    entityManager.clear();
                    transaction.commit();

                    listeButeur.add(buteur);
                }
            }
            else
            {
                break;
            }
        }
        return listeButeur;
    }
}
