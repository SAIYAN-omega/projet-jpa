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

    /**
     * Constructeur par défaut.
     * Initialise une instance vide de lieu.
     */
    public Lieu() {
    }

    /**
     * Constructeur paramétré.
     *
     * @param ville Le nom de la ville.
     * @param pays  Le nom du pays.
     */
    public Lieu(String ville, String pays) {
        this.ville = ville;
        this.pays = pays;
    }

    /**
     * Récupère l'identifiant du lieu.
     *
     * @return L'ID du lieu.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant du lieu.
     *
     * @param id L'ID à définir.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère la ville du lieu.
     *
     * @return Le nom de la ville.
     */
    public String getVille() {
        return ville;
    }

    /**
     * Définit la ville du lieu.
     *
     * @param ville Le nom de la ville à définir.
     */
    public void setVille(String ville) {
        this.ville = ville;
    }

    /**
     * Récupère le pays du lieu.
     *
     * @return Le nom du pays.
     */
    public String getPays() {
        return pays;
    }

    /**
     * Définit le pays du lieu.
     *
     * @param pays Le nom du pays à définir.
     */
    public void setPays(String pays) {
        this.pays = pays;
    }

    /**
     * Récupère la liste des matchs associés à ce lieu.
     *
     * @return La liste des matchs.
     */
    public List<Match> getMatche() {
        return matche;
    }

    /**
     * Définit la liste des matchs associés à ce lieu.
     *
     * @param matche La liste des matchs à associer.
     */
    public void setMatche(List<Match> matche) {
        this.matche = matche;
    }

    /**
     * Remplit ou récupère un lieu à partir des données fournies.
     * Si le lieu n'existe pas, il est créé et persisté dans la base.
     *
     * @param donnerNettoyer  Le tableau de chaînes contenant les données du lieu.
     * @param entityManager   L'EntityManager pour les opérations JPA.
     * @param transaction     La transaction JPA pour persister le lieu si nécessaire.
     * @return Le lieu rempli ou existant.
     */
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

    /**
     * Vérifie si un lieu avec la ville et le pays fournis existe déjà dans la base.
     *
     * @param ville          La ville du lieu.
     * @param pays           Le pays du lieu.
     * @param entityManager  L'EntityManager pour la requête JPA.
     * @return true si le lieu existe déjà, false sinon.
     */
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
