// Etudiant : BARATAY Mallory

/**
 * Programme de demonstration du code smell "dependance a des classes
 * concretes au lieu d'abstractions/interfaces".
 *
 * Le programme est volontairement ecrit avant refactoring. Les tests
 * utilisent donc directement PaymentProcessor et EmailNotifier concrets.
 */
public class Main {
    public static void main(String[] args) {
        testSuccessfulOrder();
        testRejectedOrderDoesNotSendEmail();
        testSeveralOrdersConsumeBalance();
        testInvalidOrder();

        System.out.println("Tous les tests sont passes.");
    }

    private static void testSuccessfulOrder() {
        PaymentProcessor paymentProcessor = new PaymentProcessor(100.0);
        EmailNotifier emailNotifier = new EmailNotifier();
        OrderService orderService = new OrderService(paymentProcessor, emailNotifier);

        boolean processed = orderService.process(new Order("alice@example.com", 35.0));

        check(processed, "Une commande payable doit etre acceptee.");
        checkEquals(65.0, paymentProcessor.getAvailableBalance(),
                "Le solde doit etre diminue du montant de la commande.");
        checkEquals(1, emailNotifier.getSentMessages().size(),
                "Une confirmation doit etre envoyee.");
    }

    private static void testRejectedOrderDoesNotSendEmail() {
        PaymentProcessor paymentProcessor = new PaymentProcessor(20.0);
        EmailNotifier emailNotifier = new EmailNotifier();
        OrderService orderService = new OrderService(paymentProcessor, emailNotifier);

        boolean processed = orderService.process(new Order("bob@example.com", 25.0));

        check(!processed, "Une commande trop chere doit etre refusee.");
        checkEquals(20.0, paymentProcessor.getAvailableBalance(),
                "Le solde ne doit pas changer apres un refus.");
        checkEquals(0, emailNotifier.getSentMessages().size(),
                "Aucune confirmation ne doit etre envoyee apres un refus.");
    }

    private static void testSeveralOrdersConsumeBalance() {
        PaymentProcessor paymentProcessor = new PaymentProcessor(50.0);
        EmailNotifier emailNotifier = new EmailNotifier();
        OrderService orderService = new OrderService(paymentProcessor, emailNotifier);

        check(orderService.process(new Order("carol@example.com", 10.0)),
                "La premiere commande doit etre acceptee.");
        check(orderService.process(new Order("david@example.com", 40.0)),
                "La seconde commande doit etre acceptee.");
        check(!orderService.process(new Order("erin@example.com", 1.0)),
                "Une commande depassant le solde restant doit etre refusee.");
        checkEquals(0.0, paymentProcessor.getAvailableBalance(),
                "Le solde doit etre nul apres deux commandes.");
        checkEquals(2, emailNotifier.getSentMessages().size(),
                "Deux confirmations doivent avoir ete envoyees.");
    }

    private static void testInvalidOrder() {
        boolean exceptionRaised = false;
        try {
            new Order("", 10.0);
        } catch (IllegalArgumentException exception) {
            exceptionRaised = true;
        }
        check(exceptionRaised, "Une commande sans e-mail doit etre refusee.");

        exceptionRaised = false;
        try {
            new Order("franck@example.com", 0.0);
        } catch (IllegalArgumentException exception) {
            exceptionRaised = true;
        }
        check(exceptionRaised, "Une commande avec un montant nul doit etre refusee.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void checkEquals(double expected, double actual, String message) {
        if (Double.compare(expected, actual) != 0) {
            throw new AssertionError(message + " Attendu : " + expected + ", obtenu : " + actual);
        }
    }

    private static void checkEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + " Attendu : " + expected + ", obtenu : " + actual);
        }
    }
}
