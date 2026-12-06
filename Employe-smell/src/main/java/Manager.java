import java.util.ArrayList;
import java.util.List;

class Manager extends Employe {
    protected final List<Employe> equipe = new ArrayList<>();

    Manager(String matricule, String nom, double salaireBase) {
        super(matricule, nom, salaireBase);
    }

    void ajouterMembre(Employe e) {
        equipe.add(e);
    }

    void evaluer(Employe e) {
        System.out.println(nom + " évalue " + e.getNom());
    }

    @Override
    double calculerSalaire() {
        return salaireBase + 200 * equipe.size();
    }
}