package projet_jpa.classe;

import javax.persistence.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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

    @OneToMany(mappedBy = "equipeHote")
    private List<Match> listeMatchHote;

    @OneToMany(mappedBy = "equipInviter")
    private List<Match> listeMatchInviter;

    @OneToMany(mappedBy = "equipGagnante")
    private List<Match> listeMatchGagnante;

    @OneToMany(mappedBy = "equipe")
    private List<Buteur> listebuteur;

    /**
     * Représente une équipe de football.
     * Contient des informations sur le nom de l'équipe, la liste des joueurs et les matchs associés (hôte, invité et gagnants).
     */
    public Equipe() {
    }

    /**
     * Constructeur paramétré.
     *
     * @param nom                  Le nom de l'équipe.
     * @param listJoueur           La liste des joueurs de l'équipe.
     * @param listeMatchHote       La liste des matchs où l'équipe était l'hôte.
     * @param listeMatchInviter    La liste des matchs où l'équipe était invitée.
     * @param listeMatchGagnante   La liste des matchs gagnés par l'équipe.
     */
    public Equipe(String nom, List<Joueur> listJoueur, List<Match> listeMatchHote, List<Match> listeMatchInviter, List<Match> listeMatchGagnante) {
        this.nom = nom;
        this.listJoueur = listJoueur;

        this.listeMatchHote = listeMatchHote;
        this.listeMatchInviter = listeMatchInviter;
        this.listeMatchGagnante = listeMatchGagnante;
    }

    /**
     * Récupère l'ID de l'équipe.
     *
     * @return L'ID de l'équipe.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'ID de l'équipe.
     *
     * @param id L'ID à définir.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère le nom de l'équipe.
     *
     * @return Le nom de l'équipe.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom de l'équipe.
     *
     * @param nom Le nom à définir.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Récupère la liste des joueurs de l'équipe.
     *
     * @return La liste des joueurs.
     */
    public List<Joueur> getListJoueur() {
        return listJoueur;
    }

    /**
     * Définit la liste des joueurs de l'équipe.
     *
     * @param listJoueur La liste de joueurs à associer à l'équipe.
     */
    public void setListJoueur(List<Joueur> listJoueur) {
        this.listJoueur = listJoueur;
    }

    /**
     * Récupère la liste des matchs où l'équipe était l'hôte.
     *
     * @return La liste des matchs hôte.
     */
    public List<Match> getListeMatchHote() {
        return listeMatchHote;
    }

    /**
     * Définit la liste des matchs où l'équipe était l'hôte.
     *
     * @param listeMatchHote La liste de matchs à associer.
     */
    public void setListeMatchHote(List<Match> listeMatchHote) {
        this.listeMatchHote = listeMatchHote;
    }

    /**
     * Récupère la liste des matchs où l'équipe était invitée.
     *
     * @return La liste des matchs invité.
     */
    public List<Match> getListeMatchInviter() {
        return listeMatchInviter;
    }

    /**
     * Définit la liste des matchs où l'équipe était invitée.
     *
     * @param listeMatchInviter La liste de matchs à associer.
     */
    public void setListeMatchInviter(List<Match> listeMatchInviter) {
        this.listeMatchInviter = listeMatchInviter;
    }

    /**
     * Récupère la liste des matchs gagnés par l'équipe.
     *
     * @return La liste des matchs gagnants.
     */
    public List<Match> getListeMatchGagnante() {
        return listeMatchGagnante;
    }

    /**
     * Définit la liste des matchs gagnés par l'équipe.
     *
     * @param listeMatchGagnante La liste des matchs gagnants à associer.
     */
    public void setListeMatchGagnante(List<Match> listeMatchGagnante) {
        this.listeMatchGagnante = listeMatchGagnante;
    }

    /**
     * Remplit ou récupère une équipe à partir des données fournies.
     * Si l'équipe n'existe pas, elle est persistée dans la base.
     *
     * @param donnerNettoyer  Le tableau de chaînes contenant les données.
     * @param index           L'index correspondant au nom de l'équipe dans le tableau.
     * @param transaction     La transaction JPA pour persister l'équipe si nécessaire.
     * @param entityManager   L'EntityManager pour les opérations JPA.
     * @return L'équipe remplie ou existante.
     */
    public Equipe remplirEquipe(String[] donnerNettoyer,int index,EntityTransaction transaction,EntityManager entityManager)
    {
        Equipe equipe = new Equipe();
        if(!verificationDoublen(donnerNettoyer[index], entityManager))
        {
            equipe.setNom(donnerNettoyer[index]);
            transaction.begin();
            entityManager.persist(equipe);
            entityManager.flush();
            entityManager.clear();
            transaction.commit();
        }
        else
        {
            String requete = "SELECT e FROM Equipe e WHERE e.nom='" + donnerNettoyer[index] + "'";
            TypedQuery<Equipe> query = entityManager.createQuery(requete,Equipe.class);
            List<Equipe> equipeP = query.getResultList();
            equipe = equipeP.get(0);
        }
        return equipe;
    }

    /**
     * Vérifie si une équipe avec le nom donné existe déjà dans la base.
     *
     * @param nomEquipe     Le nom de l'équipe à vérifier.
     * @param entityManager L'EntityManager pour la requête JPA.
     * @return true si l'équipe existe, false sinon.
     */
    public boolean verificationDoublen(String nomEquipe,EntityManager entityManager)
    {
        String requete = "SELECT e FROM Equipe e WHERE e.nom='" + nomEquipe + "'";
        TypedQuery<Equipe> query = entityManager.createQuery(requete,Equipe.class);
        List<Equipe> equipe = query.getResultList();
        if(equipe.size() == 0)
        {
            return false;
        }
        return true;
    }

    /**
     * Récupère une équipe existante dans la base à partir de son nom.
     *
     * @param nomEquipe     Le nom de l'équipe à récupérer.
     * @param entityManager L'EntityManager pour la requête JPA.
     * @return L'équipe correspondant au nom fourni.
     */
    public Equipe equipeQuiAMarquer(String nomEquipe, EntityManager entityManager)
    {
        Equipe equipe = new Equipe();
        String requete = "select e from Equipe e where e.nom ='" + nomEquipe + "'";
        TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
        List<Equipe> equipes = query.getResultList();
        return equipes.get(0);
    }

    /**
     * Détermine l'équipe gagnante d'un match.
     * Gère les cas de victoire, défaite ou tir au but en cas d'égalité.
     *
     * @param match         Le match pour lequel déterminer l'équipe gagnante.
     * @param lines2        Les lignes du fichier pour traiter les tirs au but si nécessaire.
     * @param transaction   La transaction JPA pour persister l'équipe gagnante.
     * @param entityManager L'EntityManager pour les opérations JPA.
     * @return L'équipe gagnante ou null si aucune détermination n'est possible.
     */
    public Equipe equipeGagnante(Match match,List<String> lines2,EntityTransaction transaction,EntityManager entityManager)
    {
        Equipe equipeGagnante = new Equipe();
        TirAuBut tirAuBut = new TirAuBut();
        if(match.getScoreEquipeHote() > match.getScoreEquipeInviter())
        {
            String requete = "select e from Equipe e where e.nom='" + match.getEquipeHote().getNom() + "'";
            TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
            List<Equipe> listeEquipe = query.getResultList();
            equipeGagnante = listeEquipe.get(0);
            transaction.begin();
            entityManager.persist(equipeGagnante);
            transaction.commit();
        }
        else
        {
            if(match.getScoreEquipeHote() < match.getScoreEquipeInviter())
            {
                String requete = "select e from Equipe e where e.nom='" + match.getEquipInviter().getNom() + "'";
                TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
                List<Equipe> listeEquipe = query.getResultList();
                equipeGagnante = listeEquipe.get(0);
                transaction.begin();
                entityManager.persist(equipeGagnante);
                transaction.commit();
            }
            else
            {
                List<String[]> listeTirAuBut = new ArrayList<>();
                listeTirAuBut = TraitementFichier.remplirListeDonneNettoyer(lines2);
                if(tirAuBut.verificationTirAuBut(listeTirAuBut,match.getDateDebut(),match.getEquipeHote().getNom()))
                {
                    tirAuBut = tirAuBut.remplirTirAuBut(listeTirAuBut,match,transaction,entityManager);
                    match.setTirAuBut(tirAuBut);
                    String requete = "select e from Equipe e where e.nom='" + tirAuBut.getGagnantTirAuBut() + "'";
                    TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
                    List<Equipe> listeEquipe = query.getResultList();
                    equipeGagnante = listeEquipe.get(0);
                    transaction.begin();
                    entityManager.persist(equipeGagnante);
                    transaction.commit();
                }
                else
                {
                    equipeGagnante = null;
                }
            }
        }
        return equipeGagnante;
    }


}
