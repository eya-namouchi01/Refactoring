public class ServiceRH {
    /*
     * Promotion d'un développeur en tech lead : impossible de modifier
     * l'objet existant, son type est figé à la création. On doit en construire
     * un nouveau et recopier l'état à la main (au risque d'oublier un champ).
     * Toutes les références vers l'ancien objet (équipes, projets...) pointent
     * désormais vers un employé « périmé ».
     */
    TechLead promouvoir(Developpeur dev) {
        TechLead lead = new TechLead(dev.matricule, dev.nom, dev.salaireBase);
        for (String l : dev.langages) {
            lead.ajouterLangage(l);
        }
        return lead;
    }
}