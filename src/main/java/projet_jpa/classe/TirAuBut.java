package projet_jpa.classe;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "TirAuBut")
public class TirAuBut
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "ID")
    private int id;
    @Column(name = "gagnant_tir_au_but")
    private String gagnantTirAuBut;
    @Column(name = "premier_tireur")
    private String premierTireur;
    @OneToOne(mappedBy = "tirAuBut")
    private Match match;

    /**
     * Constructeur par défaut.
     */
    public TirAuBut() {
    }

    /**
     * Constructeur avec initialisation des attributs.
     *
     * @param gagnantTirAuBut Nom de l'équipe gagnante.
     * @param premierTireur   Nom du premier tireur.
     * @param match           Le match associé à ce tir au but.
     */
    public TirAuBut(String gagnantTirAuBut, String premierTireur, Match match) {
        this.gagnantTirAuBut = gagnantTirAuBut;
        this.premierTireur = premierTireur;
        this.match = match;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getGagnantTirAuBut() {
        return gagnantTirAuBut;
    }

    public void setGagnantTirAuBut(String gagnantTirAuBut) {
        this.gagnantTirAuBut = gagnantTirAuBut;
    }

    public String getPremierTireur() {
        return premierTireur;
    }

    public void setPremierTireur(String premierTireur) {
        this.premierTireur = premierTireur;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    /**
     * Remplit une instance de TirAuBut à partir d'une liste de lignes de données.
     *
     * @param lines         Liste des données du fichier de tirs au but.
     * @param matchs         Le match associé à la séance.
     * @param transaction   La transaction JPA pour persister les données.
     * @param entityManager L'EntityManager pour exécuter les opérations JPA.
     * @return Une instance de TirAuBut remplie et persistée.
     */
    public TirAuBut remplirTirAuBut(List<String[]> lines, Match matchs, EntityTransaction transaction, EntityManager entityManager)
    {
        TirAuBut tirAuBut = new TirAuBut();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = "";
        for (int i = 0; i < lines.size(); i++)
        {
            date = format.format(matchs.getDateDebut());
            if(lines.get(i)[0].equals(date) && lines.get(i)[1].equals(matchs.getEquipeHote().getNom()))
            {
                tirAuBut.setPremierTireur(lines.get(i)[4]);
                tirAuBut.setGagnantTirAuBut(lines.get(i)[3]);
                break;
            }
        }
        transaction.begin();
        entityManager.persist(tirAuBut);
        transaction.commit();
        return tirAuBut;
    }

    /**
     * Sélectionne une équipe par son nom dans la base de données.
     *
     * @param nomEquipe     Le nom de l'équipe à sélectionner.
     * @param entityManager L'EntityManager pour exécuter la requête JPA.
     * @return L'objet Equipe correspondant au nom fourni.
     */
    public Equipe selectionnerEquipe(String nomEquipe,EntityManager entityManager)
    {
        String requete = "select e from Equipe e where e.nom='" + nomEquipe + "'";
        TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
        List<Equipe> equipe = query.getResultList();
        return equipe.get(0);
    }

    /**
     * Vérifie si une séance de tirs au but existe pour une équipe à une date donnée.
     *
     * @param listeTirAuBut Liste des données de tirs au but.
     * @param dateMatch     La date du match à vérifier.
     * @param nomEquipe     Nom de l'équipe à vérifier.
     * @return true si une séance de tirs au but existe pour l'équipe à cette date, sinon false.
     */
    public boolean verificationTirAuBut(List<String[]> listeTirAuBut,Date dateMatch,String nomEquipe)
    {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String dateDuMatch = format.format(dateMatch);
        for (int i = 0; i < listeTirAuBut.size(); i++)
        {
            if(dateDuMatch.equals(listeTirAuBut.get(i)[0]) && nomEquipe.equals(listeTirAuBut.get(i)[1]))
            {
                return true;
            }
        }
        return false;
    }
}
