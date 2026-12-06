public class Employe {
    protected final String matricule;
    protected final String nom;
    protected double salaireBase;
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
            manager = new Manager();
        }
    }

    boolean aLeRoleDeveloppeur() {
        return developpeur != null;
    }

    void ajouterLangage(String langage) {
        roleDeveloppeur().ajouterLangage(langage);
    }

    void revoirCode(String pullRequest) {
        roleDeveloppeur().revoirCode(pullRequest);
    }

    void ajouterMembre(Employe employe) {
        roleManager().ajouterMembre(employe);
    }

    void evaluer(Employe employe) {
        roleManager().evaluer(employe, nom);
    }

    double calculerSalaire() {
        double primeDeveloppeur = developpeur == null ? 0 : developpeur.calculerPrime();
        double primeManager = manager == null ? 0 : manager.calculerPrime();
        return salaireBase + primeDeveloppeur + primeManager;
    }

    String getNom() {
        return nom;
    }

    public String getMatricule() {
        return matricule;
    }

    private Developpeur roleDeveloppeur() {
        if (developpeur == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de développeur.");
        }
        return developpeur;
    }

    private Manager roleManager() {
        if (manager == null) {
            throw new IllegalStateException("L'employé n'a pas le rôle de manager.");
        }
        return manager;
    }
}