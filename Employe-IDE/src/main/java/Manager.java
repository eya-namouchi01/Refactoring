import java.util.ArrayList;
import java.util.List;

class Manager {
    private final List<Employe> equipe = new ArrayList<>();

    void ajouterMembre(Employe e) {
        equipe.add(e);
    }

    void evaluer(Employe e, String nomManager) {
        System.out.println(nomManager + " évalue " + e.getNom());
    }

    double calculerPrime() {
        return 200 * equipe.size();
    }
}