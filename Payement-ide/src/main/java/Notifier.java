/**
 * Canal de notification utilise pour confirmer une commande.
 */
public interface Notifier {
    void sendConfirmation(String customerEmail, double amount);
}
