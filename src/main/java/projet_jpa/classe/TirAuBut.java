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


    public Equipe selectionnerEquipe(String nomEquipe,Tournois tournois,EntityManager entityManager)
    {
        System.out.println(tournois.getNom());
        System.out.println(nomEquipe);
        String requete = "select e from Equipe e join e.tournois t where e.nom='" + nomEquipe + "' and t.nom='" + tournois.getNom().replaceAll("'"," ") + "'";
        TypedQuery<Equipe> query = entityManager.createQuery(requete, Equipe.class);
        List<Equipe> equipe = query.getResultList();
        return equipe.get(0);
    }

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
