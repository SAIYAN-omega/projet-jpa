package projet_jpa.classe;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Equipe")
public class Equipe
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "nom")
    private String nom;
    @OneToMany(mappedBy = "equipe")
    private List<Joueur> listJoueur;
    @ManyToOne
    @JoinColumn(name = "ID_tournois")
    private Tournois tournois;

    @OneToMany(mappedBy = "equipeHote")
    private List<Match> listeMatchHote;

    @OneToMany(mappedBy = "equipInviter")
    private List<Match> listeMatchInviter;

    @OneToMany(mappedBy = "equipGagnante")
    private List<Match> listeMatchGagnante;

    @OneToMany(mappedBy = "equipe")
    private List<Buteur> listebuteur;


    public Equipe() {
    }

    public Equipe(String nom, List<Joueur> listJoueur, Tournois tournois, List<Match> listeMatchHote, List<Match> listeMatchInviter, List<Match> listeMatchGagnante) {
        this.nom = nom;
        this.listJoueur = listJoueur;
        this.tournois = tournois;
        this.listeMatchHote = listeMatchHote;
        this.listeMatchInviter = listeMatchInviter;
        this.listeMatchGagnante = listeMatchGagnante;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Joueur> getListJoueur() {
        return listJoueur;
    }

    public void setListJoueur(List<Joueur> listJoueur) {
        this.listJoueur = listJoueur;
    }

    public Tournois getTournois() {
        return tournois;
    }

    public void setTournois(Tournois tournois) {
        this.tournois = tournois;
    }

    public List<Match> getListeMatchHote() {
        return listeMatchHote;
    }

    public void setListeMatchHote(List<Match> listeMatchHote) {
        this.listeMatchHote = listeMatchHote;
    }

    public List<Match> getListeMatchInviter() {
        return listeMatchInviter;
    }

    public void setListeMatchInviter(List<Match> listeMatchInviter) {
        this.listeMatchInviter = listeMatchInviter;
    }

    public List<Match> getListeMatchGagnante() {
        return listeMatchGagnante;
    }

    public void setListeMatchGagnante(List<Match> listeMatchGagnante) {
        this.listeMatchGagnante = listeMatchGagnante;
    }
}
