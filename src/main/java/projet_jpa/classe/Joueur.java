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

    public Joueur remplirJoueur(String[] donnerNetoyer,EntityTransaction transaction,EntityManager entityManager)
    {
        Joueur joueur = new Joueur();
        Equipe equipe = new Equipe();

        String[] prenomEtNom = {};
        String[] date = {};
        prenomEtNom = TraitementFichier.separateurPrenomNom(donnerNetoyer);
        if(!verificationDoublon(prenomEtNom,entityManager))
        {
            if(prenomEtNom.length == 1)
            {
                joueur.setNom(prenomEtNom[0]);
                joueur.setPrenom(null);
            }
            else
            {
                joueur.setNom(prenomEtNom[1]);
                joueur.setPrenom(prenomEtNom[0]);
            }
            joueur.setNombreBut(1);
            equipe = equipe.equipeQuiAMarquer(donnerNetoyer[3],entityManager);
            joueur.setEquipe(equipe);
            transaction.begin();
            entityManager.persist(joueur);
            transaction.commit();
        }
        else
        {
            String requete = "";
            if (prenomEtNom.length == 1)
            {
                requete = "SELECT j FROM Joueur j where j.nom='" + prenomEtNom[0].replaceAll("'", "-") + "'";
            }
            else
            {
                requete = "SELECT j FROM Joueur j where j.nom='" + prenomEtNom[1].replaceAll("'", "-") + "' and j.prenom='" + prenomEtNom[0].replaceAll("'", "-") + "'";
            }
            TypedQuery<Joueur> query = entityManager.createQuery(requete, Joueur.class);
            List<Joueur> joueurs = query.getResultList();
            joueur = joueurs.get(0);
            joueur.setNombreBut(joueur.getNombreBut()+1);
        }
        return joueur;
    }

    public boolean verificationDoublon(String[] prenomNom,EntityManager entityManager)
    {
        String requete = "";
        if(prenomNom.length == 1)
        {
            requete = "SELECT j FROM Joueur j where j.nom='" + prenomNom[0].replaceAll("'", "-") + "'";
        }
        else
        {
            requete = "SELECT j FROM Joueur j where j.nom='" + prenomNom[1].replaceAll("'", "-") + "' and j.prenom='" + prenomNom[0].replaceAll("'", "-") + "'";
        }
        TypedQuery<Joueur> query = entityManager.createQuery(requete,Joueur.class);
        List<Joueur> equipe = query.getResultList();
        if(equipe.size() == 0)
        {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Joueur{" +
                "prenom='" + prenom + '\'' +
                ", nom='" + nom + '\'' +
                '}';
    }
}
