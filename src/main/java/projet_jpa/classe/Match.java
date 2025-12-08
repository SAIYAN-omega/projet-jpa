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


    public Match() {
    }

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Equipe getEquipeHote() {
        return equipeHote;
    }

    public void setEquipeHote(Equipe equipeHote) {
        this.equipeHote = equipeHote;
    }

    public Equipe getEquipInviter() {
        return equipInviter;
    }

    public void setEquipInviter(Equipe equipInviter) {
        this.equipInviter = equipInviter;
    }

    public Equipe getEquipGagnante() {
        return equipGagnante;
    }

    public void setEquipGagnante(Equipe equipGagnante) {
        this.equipGagnante = equipGagnante;
    }

    public Tournois getTournois() {
        return tournois;
    }

    public void setTournois(Tournois tournois) {
        this.tournois = tournois;
    }

    public Integer getScoreEquipeHote() {
        return scoreEquipeHote;
    }

    public void setScoreEquipeHote(Integer scoreEquipeHote) {
        this.scoreEquipeHote = scoreEquipeHote;
    }

    public Integer getScoreEquipeInviter() {
        return scoreEquipeInviter;
    }

    public void setScoreEquipeInviter(Integer scoreEquipeInviter) {
        this.scoreEquipeInviter = scoreEquipeInviter;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public boolean isPaysNeutre() {
        return paysNeutre;
    }

    public void setPaysNeutre(boolean paysNeutre) {
        this.paysNeutre = paysNeutre;
    }



    public Lieu getLieu() {
        return lieu;
    }

    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }

    public TirAuBut getTirAuBut() {
        return tirAuBut;
    }

    public void setTirAuBut(TirAuBut tirAuBut) {
        this.tirAuBut = tirAuBut;
    }

    public List<Buteur> getListButeur() {
        return listButeur;
    }

    public void setListButeur(List<Buteur> listButeur) {
        this.listButeur = listButeur;
    }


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

    public static long getDernierIdMatch(EntityManager entityManager)
    {
        long IdMatch = 0;
        TypedQuery<Integer> query = entityManager.createQuery("select m.id from Match m order by m.id DESC", Integer.class);
        List<Integer> dernierIdMatche = query.getResultList();
        IdMatch = dernierIdMatche.get(0);
        return IdMatch;
    }

















}
