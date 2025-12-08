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
    private List<Match> match;

    /**
     * Constructeur par défaut.
     */
    public Tournois() {
    }

    /**
     * Constructeur avec initialisation des attributs.
     *
     * @param nom   Nom du tournoi.
     * @param match Liste des matchs associés au tournoi.
     */
    public Tournois(String nom, List<Match> match) {
        this.nom = nom;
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

    public List<Match> getMatch() {
        return match;
    }

    public void setMatch(List<Match> match) {
        this.match = match;
    }

    /**
     * Remplit une instance de Tournois à partir d'un tableau de données.
     * Si le tournoi n'existe pas encore en base, il sera créé et persisté.
     *
     * @param donneNettoyer Tableau de chaînes contenant les données du tournoi.
     * @param transaction   Transaction JPA pour persister le tournoi si nécessaire.
     * @param entityManager L'EntityManager pour exécuter les opérations JPA.
     * @return Une instance de Tournois remplie et persistée si nécessaire.
     */
    public Tournois remplirTournois(String[] donneNettoyer,EntityTransaction transaction,EntityManager entityManager)
    {
        Tournois tournois = new Tournois();
        if(!verificationDoublen(donneNettoyer[5],entityManager))
        {
            tournois.setNom(donneNettoyer[5].replaceAll("'"," "));
            transaction.begin();
            entityManager.persist(tournois);
            transaction.commit();
        }
        else
        {
            String requete = "select t from Tournois t where t.nom='" + donneNettoyer[5].replaceAll("'"," ") + "'";
            TypedQuery<Tournois> query = entityManager.createQuery(requete,Tournois.class);
            List<Tournois> tournois5 = query.getResultList();
            tournois = tournois5.get(0);
        }
        return tournois;
    }

    /**
     * Vérifie si un tournoi avec un nom donné existe déjà en base.
     *
     * @param nom           Nom du tournoi à vérifier.
     * @param entityManager L'EntityManager pour exécuter la requête JPA.
     * @return true si le tournoi existe déjà, false sinon.
     */
    public boolean verificationDoublen(String nom,EntityManager entityManager)
    {

        String nomNettoyer = nom.replaceAll("'"," ");
        String requete = "select t from Tournois t where t.nom='" + nomNettoyer + "'";
        TypedQuery<Tournois> query = entityManager.createQuery(requete,Tournois.class);
        List<Tournois> tournois = query.getResultList();
        if(tournois.size() == 0)
        {
            return false;
        }
        return true;
    }
}
