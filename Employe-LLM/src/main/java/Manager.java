import java.util.ArrayList;
import java.util.List;

class Manager {
    private final Employe employe;
    private final List<Employe> equipe = new ArrayList<>();

    Manager(Employe employe) {
        this.employe = employe;
    }

    void ajouterMembre(Employe membre) {
        equipe.add(membre);
    }

    void evaluer(Employe membre) {
        System.out.println(employe.getNom() + " évalue " + membre.getNom());
    }

    double calculerPrime() {
        return 200 * equipe.size();
    }
}