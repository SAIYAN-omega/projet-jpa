package projet_jpa.classe;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Joueur")
public class Joueur
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "nom")
    private String nom;
    @Column(name = "prenom")
    private String prenom;
    @Column(name = "nombreBut")
    private Integer nombreBut;

    @ManyToOne
    @JoinColumn(name = "ID_equipe")
    private Equipe equipe;

    @OneToMany(mappedBy = "joueur")
    private List<Buteur> listeButeur;


    public Joueur() {
    }

    public Joueur(int id, String nom, String prenom, Integer nombreBut, Equipe equipe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nombreBut = nombreBut;
        this.equipe = equipe;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Integer getNombreBut() {
        return nombreBut;
    }

    public void setNombreBut(Integer nombreBut) {
        this.nombreBut = nombreBut;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

}
