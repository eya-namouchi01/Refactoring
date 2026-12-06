public class Employe {
    protected final String matricule;
    protected final String nom;
    protected double salaireBase;

    Employe(String matricule, String nom, double salaireBase) {
        this.matricule = matricule;
        this.nom = nom;
        this.salaireBase = salaireBase;
    }

    double calculerSalaire() {
        return salaireBase;
    }

    String getNom() {
        return nom;
    }
}