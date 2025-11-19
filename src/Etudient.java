import java.util.ArrayList;
import java.util.List;
public class Etudient {
    int id;
    String nom;
    List<Cours> coursSuivis;
    Etudient(int id,String nom){
        this.id=id;
        this.nom=nom;
        coursSuivis=new ArrayList<>();
    }
    void inscrire(Cours c){
        coursSuivis.add(c);
    }


}
