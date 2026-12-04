/**
 * Abstraction d'un canal de notification du client.
 */
public interface Notifier {

    /**
     * Informe le client que sa commande a ete payee.
     *
     * @param customerEmail adresse e-mail du client
     * @param amount montant paye
     */
    void sendConfirmation(String customerEmail, double amount);
}
