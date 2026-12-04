/**
 * Abstraction d'un moyen de paiement.
 */
public interface PaymentMethod {

    /**
     * Tente de payer le montant indique.
     *
     * @param amount montant a payer
     * @return true si le paiement est accepte, false sinon
     */
    boolean pay(double amount);
}
