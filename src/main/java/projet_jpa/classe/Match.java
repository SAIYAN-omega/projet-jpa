package projet_jpa.classe;


import org.hibernate.CacheMode;
import org.hibernate.FlushMode;
import org.hibernate.Session;

import javax.persistence.*;
import javax.xml.crypto.Data;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Entity
@Table(name = "Matchs")
public class Match
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "ID")
    private int id;

    @Column(name = "score_equipe_hote")
    private Integer scoreEquipeHote;
    @Column(name = "score_equipe_inviter")
    private Integer scoreEquipeInviter;
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Column(name = "pays_neutre")
    private boolean paysNeutre;

    @ManyToOne
    @JoinColumn(name = "ID_lieu")
    private Lieu lieu;
    @OneToOne
    @JoinColumn(name = "ID_tirAuBut")
    private TirAuBut tirAuBut;
    @ManyToMany
    @JoinTable(name = "BUT_MAT",
            joinColumns = @JoinColumn(name = "ID_mat",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "ID_but",referencedColumnName = "id"))
    private List<Buteur> listButeur;
    @ManyToOne
    @JoinColumn(name = "ID_tournois")
    private Tournois tournois;

    @ManyToOne
    @JoinColumn(name = "ID_equipHote")
    private Equipe equipeHote;

    @ManyToOne
    @JoinColumn(name = "ID_equipInviter")
    private Equipe equipInviter;

    @ManyToOne
    @JoinColumn(name = "ID_equipgagnant")
    private Equipe equipGagnante;

    /**
     * Constructeur par défaut.
     * Initialise une instance vide de match.
     */
    public Match() {
    }

    /**
     * Constructeur paramétré.
     *
     * @param scoreEquipeHote   Le score de l'équipe hôte.
     * @param scoreEquipeInviter Le score de l'équipe invitée.
     * @param dateDebut         La date de début du match.
     * @param paysNeutre        Indique si le match se joue sur un terrain neutre.
     * @param lieu              Le lieu du match.
     * @param tirAuBut          Les informations sur le tir au but si nécessaire.
     * @param listButeur        La liste des buteurs du match.
     * @param tournois          Le tournoi auquel le match appartient.
     * @param equipeHote        L'équipe hôte.
     * @param equipInviter      L'équipe invitée.
     * @param equipGagnante     L'équipe gagnante du match.
     */
    public Match(Integer scoreEquipeHote, Integer scoreEquipeInviter, Date dateDebut, boolean paysNeutre, Lieu lieu, TirAuBut tirAuBut, List<Buteur> listButeur, Tournois tournois, Equipe equipeHote, Equipe equipInviter, Equipe equipGagnante) {
        this.scoreEquipeHote = scoreEquipeHote;
        this.scoreEquipeInviter = scoreEquipeInviter;
        this.dateDebut = dateDebut;
        this.paysNeutre = paysNeutre;
        this.lieu = lieu;
        this.tirAuBut = tirAuBut;
        this.listButeur = listButeur;
        this.tournois = tournois;
        this.equipeHote = equipeHote;
        this.equipInviter = equipInviter;
        this.equipGagnante = equipGagnante;
    }

    /**
     * Récupère l'identifiant du match.
     *
     * @return L'ID du match.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant du match.
     *
     * @param id L'ID à définir.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère l'équipe hôte du match.
     *
     * @return L'équipe hôte.
     */
    public Equipe getEquipeHote() {
        return equipeHote;
    }

    /**
     * Définit l'équipe hôte du match.
     *
     * @param equipeHote L'équipe hôte à définir.
     */
    public void setEquipeHote(Equipe equipeHote) {
        this.equipeHote = equipeHote;
    }

    /**
     * Récupère l'équipe invitée du match.
     *
     * @return L'équipe invitée.
     */
    public Equipe getEquipInviter() {
        return equipInviter;
    }

    /**
     * Définit l'équipe invitée du match.
     *
     * @param equipInviter L'équipe invitée à définir.
     */
    public void setEquipInviter(Equipe equipInviter) {
        this.equipInviter = equipInviter;
    }

    /**
     * Récupère l'équipe gagnante du match.
     *
     * @return L'équipe gagnante.
     */
    public Equipe getEquipGagnante() {
        return equipGagnante;
    }

    /**
     * Définit l'équipe gagnante du match.
     *
     * @param equipGagnante L'équipe gagnante à définir.
     */
    public void setEquipGagnante(Equipe equipGagnante) {
        this.equipGagnante = equipGagnante;
    }

    /**
     * Récupère le tournoi auquel le match appartient.
     *
     * @return Le tournoi du match.
     */
    public Tournois getTournois() {
        return tournois;
    }

    /**
     * Définit le tournoi auquel le match appartient.
     *
     * @param tournois Le tournoi à associer au match.
     */
    public void setTournois(Tournois tournois) {
        this.tournois = tournois;
    }

    /**
     * Récupère le score de l'équipe hôte.
     *
     * @return Le score de l'équipe hôte.
     */
    public Integer getScoreEquipeHote() {
        return scoreEquipeHote;
    }

    /**
     * Définit le score de l'équipe hôte.
     *
     * @param scoreEquipeHote Le score à définir.
     */
    public void setScoreEquipeHote(Integer scoreEquipeHote) {
        this.scoreEquipeHote = scoreEquipeHote;
    }

    /**
     * Récupère le score de l'équipe invitée.
     *
     * @return Le score de l'équipe invitée.
     */
    public Integer getScoreEquipeInviter() {
        return scoreEquipeInviter;
    }

    /**
     * Définit le score de l'équipe invitée.
     *
     * @param scoreEquipeInviter Le score à définir.
     */
    public void setScoreEquipeInviter(Integer scoreEquipeInviter) {
        this.scoreEquipeInviter = scoreEquipeInviter;
    }

    /**
     * Récupère la date de début du match.
     *
     * @return La date de début.
     */
    public Date getDateDebut() {
        return dateDebut;
    }

    /**
     * Définit la date de début du match.
     *
     * @param dateDebut La date à définir.
     */
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    /**
     * Indique si le match se joue sur un terrain neutre.
     *
     * @return true si le match est sur terrain neutre, false sinon.
     */
    public boolean isPaysNeutre() {
        return paysNeutre;
    }

    /**
     * Définit si le match se joue sur un terrain neutre.
     *
     * @param paysNeutre true si le match est sur terrain neutre, false sinon.
     */
    public void setPaysNeutre(boolean paysNeutre) {
        this.paysNeutre = paysNeutre;
    }

    /**
     * Récupère le lieu du match.
     *
     * @return Le lieu.
     */
    public Lieu getLieu() {
        return lieu;
    }

    /**
     * Définit le lieu du match.
     *
     * @param lieu Le lieu à définir.
     */
    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }

    /**
     * Récupère les informations sur le tir au but si nécessaire.
     *
     * @return Le tir au but.
     */
    public TirAuBut getTirAuBut() {
        return tirAuBut;
    }

    /**
     * Définit les informations sur le tir au but.
     *
     * @param tirAuBut Le tir au but à définir.
     */
    public void setTirAuBut(TirAuBut tirAuBut) {
        this.tirAuBut = tirAuBut;
    }

    /**
     * Récupère la liste des buteurs du match.
     *
     * @return La liste des buteurs.
     */
    public List<Buteur> getListButeur() {
        return listButeur;
    }

    /**
     * Définit la liste des buteurs du match.
     *
     * @param listButeur La liste de buteurs à définir.
     */
    public void setListButeur(List<Buteur> listButeur) {
        this.listButeur = listButeur;
    }

    /**
     * Ajoute un match dans la base de données en remplissant toutes les informations à partir des fichiers de résultats.
     *
     * @param transaction         La transaction JPA pour persister le match.
     * @param entitymanager       L'EntityManager pour les opérations JPA.
     * @param fichierResultatMatch La liste des lignes du fichier des résultats.
     * @param fichierTirAuBut      La liste des lignes du fichier des tirs au but.
     * @param fichierBut           La liste des lignes du fichier des buteurs.
     * @throws ParseException Si une date dans les fichiers ne peut pas être parsée.
     */
    public void ajouterMatchBdd(EntityTransaction transaction,EntityManager entitymanager,List<String> fichierResultatMatch,List<String> fichierTirAuBut,List<String> fichierBut) throws ParseException {
        String[] donnerNettoyerResultat = {};
        String[] donnerNettoyerButeur = {};
        List<Buteur> buteurs = new ArrayList<>();
        Lieu lieus = new Lieu();
        Tournois tournois = new Tournois();
        Equipe equipeHote = new Equipe();
        Equipe equipeInviter = new Equipe();
        int j = 0;
        int h = 0;
        boolean paysNeutres = false;
        for (int i = 44763; i < fichierResultatMatch.size(); i++)
        {
            Match match = new Match();
            Equipe equipeGagnat = new Equipe();
            donnerNettoyerResultat = TraitementFichier.nettoyerDonner(fichierResultatMatch,i);

//            donnerNettoyerButeur = TraitementFichier.nettoyerDonner(fichierBut,h);

            lieus = lieus.remplirLieu(donnerNettoyerResultat,entitymanager,transaction);
            match.setLieu(lieus);

            Date dateDebut = TraitementFichier.convertirStringEnDate(donnerNettoyerResultat);
            match.setDateDebut(dateDebut);

            paysNeutres = TraitementFichier.TransformeStringEnBool(donnerNettoyerResultat,8);
            match.setPaysNeutre(paysNeutres);

            match.setScoreEquipeHote(Integer.parseInt(donnerNettoyerResultat[3]));
            match.setScoreEquipeInviter(Integer.parseInt(donnerNettoyerResultat[4]));

            tournois = tournois.remplirTournois(donnerNettoyerResultat,transaction,entitymanager);
            match.setTournois(tournois);

            equipeHote = equipeHote.remplirEquipe(donnerNettoyerResultat,1,transaction,entitymanager);
            match.setEquipeHote(equipeHote);

            equipeInviter = equipeInviter.remplirEquipe(donnerNettoyerResultat,2,transaction,entitymanager);
            match.setEquipInviter(equipeInviter);

            equipeGagnat = equipeGagnat.equipeGagnante(match,fichierTirAuBut,transaction,entitymanager);
            match.setEquipGagnante(equipeGagnat);

            transaction.begin();
            entitymanager.unwrap(Session.class).setCacheMode(CacheMode.IGNORE);
            entitymanager.persist(match);
            if(i % 100 == 0)
            {
                entitymanager.flush();
                entitymanager.clear();
            }
            transaction.commit();
            Date dateBut = TraitementFichier.convertirStringEnDate(donnerNettoyerButeur);

            if((h != 41113) || (h < 41113))
            {
                if(dateDebut.equals(dateBut) && donnerNettoyerButeur[1].equals(donnerNettoyerResultat[1]))
                {
                    buteurs = Buteur.remplirButeur(fichierBut,match,transaction,entitymanager);
                    match.setListButeur(buteurs);
                    h += buteurs.size();
                    transaction.begin();
                    entitymanager.persist(buteurs);
                    if(i % 100 == 0)
                    {
                        entitymanager.flush();
                        entitymanager.clear();
                    }
                    transaction.commit();
                }
            }
        }
    }

    /**
     * Récupère l'identifiant du dernier match ajouté dans la base.
     *
     * @param entityManager L'EntityManager pour la requête JPA.
     * @return L'ID du dernier match.
     */
    public static long getDernierIdMatch(EntityManager entityManager)
    {
        long IdMatch = 0;
        TypedQuery<Integer> query = entityManager.createQuery("select m.id from Match m order by m.id DESC", Integer.class);
        List<Integer> dernierIdMatche = query.getResultList();
        IdMatch = dernierIdMatche.get(0);
        return IdMatch;
    }

















}
