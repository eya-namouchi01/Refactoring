/**
 * Simule un moyen de paiement concret.
 */
public class PaymentProcessor implements PaymentMethod {
    private double availableBalance;

    public PaymentProcessor(double availableBalance) {
        if (availableBalance < 0) {
            throw new IllegalArgumentException("Le solde ne peut pas etre negatif.");
        }
        this.availableBalance = availableBalance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > availableBalance) {
            return false;
        }

        availableBalance -= amount;
        return true;
    }

    public double getAvailableBalance() {
        return availableBalance;
    }
}
