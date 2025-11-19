public class Passport {
   private int numero;
   private String nationalite;
   private int dateExpiration;


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(int dateExpiration) {
        this.dateExpiration = dateExpiration;
    }


    public Passport(int numero, String nationalite, int dateExpiration){
       this.numero=numero;
       this.nationalite=nationalite;
       this.dateExpiration=dateExpiration;
   }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }


    @Override
    public String toString() {
        return "Passport{" +
                "numero=" + numero +
                ", nationalite='" + nationalite + '\'' +
                ", dateExpiration=" + dateExpiration +

                '}';
    }
}
