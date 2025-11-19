import java.util.List;
import java.util.ArrayList;
public class Instructeur {
    int id ;
    String nom;
    String specialisation;
    List<Cours>coursEnsigneé;
    public Instructeur(int id ,String nom,String specialisation){
        this.id=id;
        this.nom=nom;
        this.specialisation=specialisation;
        coursEnsigneé=new ArrayList<>();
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

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public List<Cours> getCoursEnsigneé() {
        return coursEnsigneé;
    }

    public void setCoursEnsigneé(List<Cours> coursEnsigneé) {
        this.coursEnsigneé = coursEnsigneé;

    }

    @Override
    public String toString() {
        return "Instructeur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", specialisation='" + specialisation + '\'' +
                ", coursEnsigneé=" + coursEnsigneé +
                '}';
    }
     public  void ajouterCours(Cours c){
        coursEnsigneé.add(c);

     }
     void afficheInfo(){

     }
}
