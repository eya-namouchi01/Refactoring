public class ServiceRH {
    Employe promouvoir(Employe employe) {
        if (!employe.aLeRoleDeveloppeur()) {
            throw new IllegalArgumentException("Seul un développeur peut être promu tech lead.");
        }
        employe.ajouterRoleManager();
        return employe;
    }
}