/**
 * Service de traitement des commandes.
 *
 * Le service depend des abstractions PaymentMethod et Notifier, injectees
 * par le constructeur. Le moyen de paiement et le canal de notification
 * peuvent ainsi etre remplaces sans modifier cette classe, et les tests
 * peuvent fournir leurs propres implementations de ces interfaces.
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
    private final PaymentMethod paymentMethod;
    private final Notifier notifier;

    public OrderService(PaymentMethod paymentMethod, Notifier notifier) {
        if (paymentMethod == null || notifier == null) {
            throw new IllegalArgumentException("Les dependances sont obligatoires.");
        }
        this.paymentMethod = paymentMethod;
        this.notifier = notifier;
    }

    public boolean process(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("La commande est obligatoire.");
        }

        boolean paymentAccepted = paymentMethod.pay(order.getAmount());
        if (paymentAccepted) {
            notifier.sendConfirmation(order.getCustomerEmail(), order.getAmount());
        }
        return paymentAccepted;
    }
}
