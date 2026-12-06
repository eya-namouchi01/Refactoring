/*
 * CODE SMELL : héritage utilisé là où la composition conviendrait mieux.
 *
 * Le rôle d'un employé (développeur, manager, tech lead) est modélisé par
 * une hiérarchie de classes. Or un rôle n'est pas ce qu'EST un employé,
 * c'est ce qu'il FAIT à un moment donné. Conséquences :
 *   1. Changer de rôle (promotion) oblige à créer un nouvel objet.
 *   2. Cumuler deux rôles impose une nouvelle sous-classe et du code dupliqué
 *      (Java n'a pas d'héritage multiple de classes).
 *   3. Chaque nouvelle combinaison de rôles fait grossir la hiérarchie.
 */

import java.util.List;

/*
 * Prochaine étape inévitable : un employé à mi-temps qui est aussi manager
 * → ManagerMiTemps ? DeveloppeurMiTemps ? TechLeadMiTemps ? ...
 * La hiérarchie explose de façon combinatoire.
 */
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Manager chef = new Manager("M01", "Sarra", 3000);
        Developpeur ali = new Developpeur("D01", "Ali", 2500);
        ali.ajouterLangage("Java");
        ali.ajouterLangage("Kotlin");
        chef.ajouterMembre(ali);

        // Ali devient tech lead
        TechLead aliLead = new ServiceRH().promouvoir(ali);
        aliLead.ajouterMembre(new Developpeur("D02", "Lina", 2200));

        List<Employe> tous = List.of(chef, aliLead);
        for (Employe employe : tous) {
            System.out.println(employe.getNom() + " : " + employe.calculerSalaire());
        }
    }
}