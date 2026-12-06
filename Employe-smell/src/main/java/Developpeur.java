import java.util.ArrayList;
import java.util.List;

public class Developpeur extends Employe {
    protected final List<String> langages = new ArrayList<>();

    Developpeur(String matricule, String nom, double salaireBase) {
        super(matricule, nom, salaireBase);
    }

    void ajouterLangage(String langage) {
        langages.add(langage);
    }

    void revoirCode(String pullRequest) {
        System.out.println(nom + " relit la PR " + pullRequest);
    }

    @Override
    double calculerSalaire() {
        return salaireBase + 150 * langages.size();
    }
}