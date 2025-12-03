package projet_jpa.classe;

import javax.persistence.*;
import javax.xml.crypto.Data;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "Buteur")
public class Buteur
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "nom")
    private String nom;
    @Column(name = "prenom")
    private String prenom;
    @Column(name = "minuteBut")
    private Date minuteBut;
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

    public Buteur(String nom, String prenom, Date minuteBut, boolean butCsc, boolean butPenalty, List<Match> listeMatch, Equipe equipe) {
        this.nom = nom;
        this.prenom = prenom;
        this.minuteBut = minuteBut;
        this.butCsc = butCsc;
        this.butPenalty = butPenalty;
        this.listeMatch = listeMatch;
        this.equipe = equipe;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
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

    public Date getMinuteBut() {
        return minuteBut;
    }

    public void setMinuteBut(Date minuteBut) {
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
}
