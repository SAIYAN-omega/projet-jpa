package projet_jpa.classe;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Lieu")
public class Lieu
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "ville")
    private String ville;
    @Column(name = "pays")
    private String pays;
    @OneToMany(mappedBy = "lieu")
    List<Match> matche;


    public Lieu() {
    }

    public Lieu(int id, String ville, String pays, List<Match> matche) {
        this.id = id;
        this.ville = ville;
        this.pays = pays;
        this.matche = matche;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public List<Match> getMatche() {
        return matche;
    }

    public void setMatche(List<Match> matche) {
        this.matche = matche;
    }
}
