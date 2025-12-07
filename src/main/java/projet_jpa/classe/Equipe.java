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

    public Equipe remplirEquipe(String[] donnerNettoyer,int index,EntityTransaction transaction,EntityManager entityManager,Tournois tournois)
    {
        Equipe equipe = new Equipe();
        if(!verificationDoublen(donnerNettoyer[index], tournois.getNom(), entityManager))
        {
            equipe.setNom(donnerNettoyer[index]);
            equipe.setTournois(tournois);
            transaction.begin();
            entityManager.persist(equipe);
            entityManager.flush();
            entityManager.clear();
            transaction.commit();
        }
        else
        {
            String requete = "SELECT e FROM Equipe e JOIN e.tournois t WHERE e.nom='" + donnerNettoyer[index] + "' and t.nom='" + tournois.getNom() + "'";
            TypedQuery<Equipe> query = entityManager.createQuery(requete,Equipe.class);
            List<Equipe> equipeP = query.getResultList();
            equipe = equipeP.get(0);
        }
        return equipe;
    }

    public boolean verificationDoublen(String nomEquipe,String nomTournoi,EntityManager entityManager)
    {
        //String requeteEquipe = "select e from Equipe e where e.nom='" + nomEquipe + "'";
        String requete = "SELECT e FROM Equipe e JOIN e.tournois t WHERE e.nom='" + nomEquipe + "' and t.nom='" + nomTournoi + "'";
        //String requeteTournoi = "select t from Tournois t where t.nom='" + nomTournoi + "'";

        TypedQuery<Equipe> query = entityManager.createQuery(requete,Equipe.class);
        List<Equipe> equipe = query.getResultList();

        if(equipe.size() == 0)
        {
            return false;
        }
        return true;
    }
    public Equipe equipeQuiAMarquer(String[] date,String nomEquipe, EntityManager entityManager)
    {
        Equipe equipe = new Equipe();
        String requete = "select e from Equipe e where e.nom ='" + nomEquipe + "'";
        TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
        List<Equipe> equipes = query.getResultList();
        return equipes.get(0);
    }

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
                    String requete = "select e from Equipe e join e.tournois t where e.nom='" + tirAuBut.getGagnantTirAuBut() + "' and t.nom='" + match.getTournois().getNom() + "'";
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
