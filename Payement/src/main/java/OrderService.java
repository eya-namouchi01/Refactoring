// Etudiant : BARATAY Mallory

/**
 * Service de traitement des commandes.
 *
 * Code smell present : cette classe depend directement de deux classes
 * concretes (PaymentProcessor et EmailNotifier), au lieu de dependre
 * d'interfaces ou d'abstractions.
 *
 * Correction visee pour la suite du TP : introduire par exemple les
 * interfaces PaymentMethod et Notifier, puis injecter ces abstractions.
 * Cela permettra de remplacer facilement le moyen de paiement ou le
 * canal de notification, et facilitera les tests avec des implementations
 * simulant ces dependances.
 *
 * Realisation : programme realise avec l'aide d'un LLM. Demande formulee :
 * "Proposer un programme Java autonome illustrant une dependance a des
 * classes concretes au lieu d'interfaces, avec une methode main de test."
 * La proposition a ete adaptee manuellement : decoupage en plusieurs
 * fichiers, ajout des validations, des cas de test et des verifications
 * du solde et des notifications. Le resultat obtenu fonctionne apres ces
 * modifications.
 */
public class OrderService {
    private final PaymentProcessor paymentProcessor;
    private final EmailNotifier emailNotifier;

    public OrderService(PaymentProcessor paymentProcessor, EmailNotifier emailNotifier) {
        if (paymentProcessor == null || emailNotifier == null) {
            throw new IllegalArgumentException("Les dependances sont obligatoires.");
        }
        this.paymentProcessor = paymentProcessor;
        this.emailNotifier = emailNotifier;
    }

    public boolean process(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("La commande est obligatoire.");
        }

        boolean paymentAccepted = paymentProcessor.pay(order.getAmount());
        if (paymentAccepted) {
            emailNotifier.sendConfirmation(order.getCustomerEmail(), order.getAmount());
        }
        return paymentAccepted;
    }
}
