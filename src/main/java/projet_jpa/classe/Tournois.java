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
