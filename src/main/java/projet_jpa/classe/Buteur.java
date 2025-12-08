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



    public Buteur() {
        this.listeMatch = new ArrayList<>();
    }

    public Buteur(int minuteBut, boolean butCsc, boolean butPenalty, Equipe equipe, Joueur joueur) {
        this.minuteBut = minuteBut;
        this.butCsc = butCsc;
        this.butPenalty = butPenalty;
        this.listeMatch = new ArrayList<>();
        this.equipe = equipe;
        this.joueur = joueur;
    }

    public List<Match> getListeMatch() {
        return listeMatch;
    }

    public void setListeMatch(List<Match> listeMatch) {
        this.listeMatch = listeMatch;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    public int getMinuteBut() {
        return minuteBut;
    }

    public void setMinuteBut(int minuteBut) {
        this.minuteBut = minuteBut;
    }

    public boolean isButCsc() {
        return butCsc;
    }

    public void setButCsc(boolean butCsc) {
        this.butCsc = butCsc;
    }

    public boolean isButPenalty() {
        return butPenalty;
    }

    public void setButPenalty(boolean butPenalty) {
        this.butPenalty = butPenalty;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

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
