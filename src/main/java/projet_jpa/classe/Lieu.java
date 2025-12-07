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

    public Lieu(String ville, String pays) {
        this.ville = ville;
        this.pays = pays;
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

    public Lieu remplirLieu(String[] donnerNettoyer,EntityManager entityManager,EntityTransaction transaction)
    {
        Lieu lieu = new Lieu();
        if(!doublonExistant(donnerNettoyer[6],donnerNettoyer[7],entityManager))
        {
            lieu.setVille(donnerNettoyer[6]);
            lieu.setPays(donnerNettoyer[7]);
            transaction.begin();
            entityManager.persist(lieu);
            transaction.commit();
        }
        else
        {
            String requete = "select l from Lieu l where l.ville='" + donnerNettoyer[6].replaceAll("'", " ") + "' and l.pays='" + donnerNettoyer[7] + "'";
            TypedQuery<Lieu> query = entityManager.createQuery(requete, Lieu.class);
            List<Lieu> listeLieu = query.getResultList();
            lieu = listeLieu.get(0);
        }
        return lieu;
    }

    public boolean doublonExistant(String ville,String pays,EntityManager entityManager)
    {
        String requete = "";
        requete = "select l from Lieu l where l.ville='" + ville.replaceAll("'", " ") + "' and l.pays='" + pays + "'";
        TypedQuery<Lieu> query = entityManager.createQuery(requete, Lieu.class);
        List<Lieu> listeLieu = query.getResultList();
        if(listeLieu.size() == 0)
        {
            return false;
        }
        return true;
    }


}
