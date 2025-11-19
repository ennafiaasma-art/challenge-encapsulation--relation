public void main() {
//Personne p1=new Personne("asma",15);
//
//    System.out.println("avant" +p1.afficheInfo());
//Passport p=new Passport(11,"maroc",14);
//
//p1.setPasport(p);
//    System.out.println(p1.afficheInfo());



    Instructeur in1=new Instructeur(11,"mohamed","physique");

    Cours cou1=new Cours(10,"le poids","have a good day");
    System.out.println(cou1.toString());
    in1.ajouterCours(cou1);
    System.out.println(in1.toString());

}