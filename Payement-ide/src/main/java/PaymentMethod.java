/**
 * Moyen de paiement utilise pour regler une commande.
 */
public interface PaymentMethod {
    boolean pay(double amount);
}
