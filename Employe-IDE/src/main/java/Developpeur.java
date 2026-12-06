import java.util.ArrayList;
import java.util.List;

class Developpeur {
    private final Employe employe;
    private final List<String> langages = new ArrayList<>();

    Developpeur(Employe employe) {
        this.employe = employe;
    }

    void ajouterLangage(String langage) {
        langages.add(langage);
    }

    void revoirCode(String pullRequest) {
        System.out.println(employe.getNom() + " relit la PR " + pullRequest);
    }

    double calculerPrime() {
        return 150 * langages.size();
    }
}