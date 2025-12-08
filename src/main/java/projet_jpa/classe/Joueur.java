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

    /**
     * Constructeur par défaut.
     * Initialise une instance vide de joueur.
     */
    public Joueur() {
    }

    /**
     * Constructeur paramétré.
     *
     * @param id         L'identifiant unique du joueur.
     * @param nom        Le nom du joueur.
     * @param prenom     Le prénom du joueur.
     * @param nombreBut  Le nombre de buts marqués par le joueur.
     * @param equipe     L'équipe à laquelle le joueur appartient.
     */
    public Joueur(int id, String nom, String prenom, Integer nombreBut, Equipe equipe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nombreBut = nombreBut;
        this.equipe = equipe;
    }

    /**
     * Récupère l'identifiant du joueur.
     *
     * @return L'ID du joueur.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant du joueur.
     *
     * @param id L'ID à définir.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère le nom du joueur.
     *
     * @return Le nom du joueur.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom du joueur.
     *
     * @param nom Le nom à définir.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Récupère le prénom du joueur.
     *
     * @return Le prénom du joueur.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Définit le prénom du joueur.
     *
     * @param prenom Le prénom à définir.
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    /**
     * Récupère le nombre de buts marqués par le joueur.
     *
     * @return Le nombre de buts.
     */
    public Integer getNombreBut() {
        return nombreBut;
    }

    /**
     * Définit le nombre de buts marqués par le joueur.
     *
     * @param nombreBut Le nombre de buts à définir.
     */
    public void setNombreBut(Integer nombreBut) {
        this.nombreBut = nombreBut;
    }

    /**
     * Récupère l'équipe à laquelle le joueur appartient.
     *
     * @return L'équipe du joueur.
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
     * Remplit ou récupère un joueur à partir des données fournies.
     * Si le joueur n'existe pas, il est créé et persisté dans la base.
     * Si le joueur existe déjà, le nombre de buts est incrémenté.
     *
     * @param donnerNetoyer  Le tableau de chaînes contenant les données du joueur.
     * @param transaction    La transaction JPA pour persister le joueur si nécessaire.
     * @param entityManager  L'EntityManager pour les opérations JPA.
     * @return Le joueur rempli ou existant avec le nombre de buts mis à jour.
     */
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

    /**
     * Vérifie si un joueur avec le nom et le prénom fournis existe déjà dans la base.
     *
     * @param prenomNom      Un tableau contenant le prénom et le nom du joueur.
     * @param entityManager  L'EntityManager pour la requête JPA.
     * @return true si le joueur existe déjà, false sinon.
     */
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
}
