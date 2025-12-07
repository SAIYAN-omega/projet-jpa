package projet_jpa.classe;

import javax.persistence.*;
import javax.xml.crypto.Data;
import java.sql.Date;
import java.util.Calendar;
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
    }

    public Buteur(int minuteBut, boolean butCsc, boolean butPenalty, Equipe equipe, Joueur joueur) {
        this.minuteBut = minuteBut;
        this.butCsc = butCsc;
        this.butPenalty = butPenalty;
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

    public void remplirButeur(List<String> lines,EntityTransaction transaction,EntityManager entityManager)
    {
        Equipe equipe = new Equipe();
        Joueur joueur = new Joueur();
        String[] donnerNettoyer = {};
        String[] date = {};
        boolean butCsc = false;
        boolean penalty = false;
        int minuteBut = 0;

        for (int i = 0; i < lines.size(); i++)
        {
            Buteur buteur = new Buteur();
            donnerNettoyer = TraitementFichier.nettoyerDonner(lines,i);
            if(donnerNettoyer[3] == donnerNettoyer[1])
            {
                date = TraitementFichier.separateurDate(donnerNettoyer);
                equipe = equipe.equipeQuiAMarquer(date,donnerNettoyer[1],entityManager);
            }
            else
            {
                date = TraitementFichier.separateurDate(donnerNettoyer);
                equipe = equipe.equipeQuiAMarquer(date,donnerNettoyer[2],entityManager);
            }
            buteur.setEquipe(equipe);

            joueur = joueur.remplirJoueur(donnerNettoyer,transaction,entityManager);
            buteur.setJoueur(joueur);

            butCsc = TraitementFichier.TransformeStringEnBool(donnerNettoyer,6);
            buteur.setButCsc(butCsc);

            penalty = TraitementFichier.TransformeStringEnBool(donnerNettoyer,7);
            buteur.setButPenalty(penalty);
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
            if(i % 100 == 0)
            {
                entityManager.flush();
                entityManager.clear();
            }
            transaction.commit();
        }
    }
}
