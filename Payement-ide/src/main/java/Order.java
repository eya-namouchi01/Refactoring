// Etudiants : a completer

/**
 * Une commande a traiter.
 */
public class Order {
    private final String customerEmail;
    private final double amount;

    public Order(String customerEmail, double amount) {
        if (customerEmail == null || customerEmail.isBlank()) {
            throw new IllegalArgumentException("L'adresse e-mail est obligatoire.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant doit etre strictement positif.");
        }

        this.customerEmail = customerEmail;
        this.amount = amount;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public double getAmount() {
        return amount;
    }
}
