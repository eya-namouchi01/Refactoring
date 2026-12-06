public class ServiceRH {
    Employe promouvoir(Employe employe) {
        if (!employe.estDeveloppeur()) {
            throw new IllegalArgumentException("Seul un développeur peut être promu");
        }
        employe.ajouterRoleManager();
        return employe;
    }
}