import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {
    @Test
    void processesValidOrderAndSendsConfirmation() {
        PaymentProcessor processor = new PaymentProcessor(100.0);
        EmailNotifier notifier = new EmailNotifier();
        OrderService service = new OrderService(processor, notifier);

        boolean processed = service.process(
                new Order("alice@example.com", 35.0)
        );

        assertTrue(processed);
        assertEquals(65.0, processor.getAvailableBalance());
        assertEquals(1, notifier.getSentMessages().size());
    }

    @Test
    void rejectsOrderWithoutPaymentAndDoesNotNotifyCustomer() {
        PaymentProcessor processor = new PaymentProcessor(20.0);
        EmailNotifier notifier = new EmailNotifier();
        OrderService service = new OrderService(processor, notifier);

        boolean processed = service.process(
                new Order("bob@example.com", 25.0)
        );

        assertFalse(processed);
        assertEquals(20.0, processor.getAvailableBalance());
        assertEquals(0, notifier.getSentMessages().size());
    }

    @Test
    void handlesSeveralOrders() {
        PaymentProcessor processor = new PaymentProcessor(50.0);
        EmailNotifier notifier = new EmailNotifier();
        OrderService service = new OrderService(processor, notifier);

        assertTrue(service.process(new Order("carol@example.com", 10.0)));
        assertTrue(service.process(new Order("david@example.com", 40.0)));
        assertFalse(service.process(new Order("erin@example.com", 1.0)));
        assertEquals(0.0, processor.getAvailableBalance());
        assertEquals(2, notifier.getSentMessages().size());
    }

    @Test
    void rejectsNullOrder() {
        OrderService service = new OrderService(
                new PaymentProcessor(100.0),
                new EmailNotifier()
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.process(null));
    }

    @Test
    void rejectsNullDependencies() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderService(null, new EmailNotifier()));
        assertThrows(IllegalArgumentException.class,
                () -> new OrderService(new PaymentProcessor(100.0), null));
    }
}
