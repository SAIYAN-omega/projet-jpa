package projet_jpa.classe;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Tournois")
public class Tournois
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "nom")
    private String nom;
    @OneToMany(mappedBy = "tournois")
    private List<Equipe> listeEquipe;
    @OneToMany(mappedBy = "tournois")
    private List<Match> match;

    public Tournois() {
    }

    public Tournois(String nom, List<Equipe> listeEquipe, List<Match> match) {
        this.nom = nom;
        this.listeEquipe = listeEquipe;
        this.match = match;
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

    public List<Equipe> getListeEquipe() {
        return listeEquipe;
    }

    public void setListeEquipe(List<Equipe> listeEquipe) {
        this.listeEquipe = listeEquipe;
    }

    public List<Match> getMatch() {
        return match;
    }

    public void setMatch(List<Match> match) {
        this.match = match;
    }
}
