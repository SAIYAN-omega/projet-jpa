package projet_jpa.classe;


import javax.persistence.*;
import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;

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
    private Date dateDebut;
    @Column(name = "pays_neutre")
    private boolean paysNeutre;

    @ManyToOne
    @JoinColumn(name = "ID_lieu")
    private Lieu lieu;
    @OneToOne
    @JoinColumn(name = "TIR_ID")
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
}
