import java.util.ArrayList;
import java.util.List;

/*
 * Un tech lead développe ET encadre une équipe.
 * Il ne peut hériter que d'une seule classe : on choisit Developpeur
 * et on RECOPIE toute la partie management de Manager.
 */

public class TechLead extends Developpeur {
    // --- Duplication de Manager ---
    protected final List<Employe> equipe = new ArrayList<>();

    TechLead(String matricule, String nom, double salaireBase) {
        super(matricule, nom, salaireBase);
    }

    void ajouterMembre(Employe e) {
        equipe.add(e);
    }

    void evaluer(Employe e) {
        System.out.println(nom + " évalue " + e.getNom());
    }
    // --- Fin de la duplication ---

    @Override
    double calculerSalaire() {
        // Les deux formules de prime sont réécrites à la main
        return salaireBase + 150 * langages.size() + 200 * equipe.size();
    }
}