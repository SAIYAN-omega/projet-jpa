package projet_jpa.classe;

import javax.persistence.*;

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

    public TirAuBut() {
    }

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
}
