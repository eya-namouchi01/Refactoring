public class Employe {
    private final String matricule;
    private final String nom;
    private final double salaireBase;
    private Developpeur developpeur;
    private Manager manager;

    Employe(String matricule, String nom, double salaireBase) {
        this.matricule = matricule;
        this.nom = nom;
        this.salaireBase = salaireBase;
    }

    void ajouterRoleDeveloppeur() {
        if (developpeur == null) {
            developpeur = new Developpeur(this);
        }
    }

    void ajouterRoleManager() {
        if (manager == null) {
            manager = new Manager(this);
        }
    }

    boolean estDeveloppeur() {
        return developpeur != null;
    }

    void ajouterLangage(String langage) {
        if (developpeur == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de développeur");
        }
        developpeur.ajouterLangage(langage);
    }

    void revoirCode(String pullRequest) {
        if (developpeur == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de développeur");
        }
        developpeur.revoirCode(pullRequest);
    }

    void ajouterMembre(Employe employe) {
        if (manager == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de manager");
        }
        manager.ajouterMembre(employe);
    }

    void evaluer(Employe employe) {
        if (manager == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de manager");
        }
        manager.evaluer(employe);
    }

    double calculerSalaire() {
        double salaire = salaireBase;
        if (developpeur != null) {
            salaire += developpeur.calculerPrime();
        }
        if (manager != null) {
            salaire += manager.calculerPrime();
        }
        return salaire;
    }

    String getMatricule() {
        return matricule;
    }

    String getNom() {
        return nom;
    }
}
