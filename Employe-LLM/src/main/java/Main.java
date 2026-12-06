import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employe chef = new Employe("M01", "Sarra", 3000);
        chef.ajouterRoleManager();
        Employe ali = new Employe("D01", "Ali", 2500);
        ali.ajouterRoleDeveloppeur();
        ali.ajouterLangage("Java");
        ali.ajouterLangage("Kotlin");
        chef.ajouterMembre(ali);

        new ServiceRH().promouvoir(ali);
        ali.ajouterMembre(new Employe("D02", "Lina", 2200));

        List<Employe> tous = List.of(chef, ali);
        for (Employe employe : tous) {
            System.out.println(employe.getNom() + " : " + employe.calculerSalaire());
        }
    }
}