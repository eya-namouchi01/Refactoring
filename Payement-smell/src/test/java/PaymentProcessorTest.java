import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentProcessorTest {
    @Test
    void acceptsPaymentWithinAvailableBalance() {
        PaymentProcessor processor = new PaymentProcessor(100.0);

        assertTrue(processor.pay(35.0));
        assertEquals(65.0, processor.getAvailableBalance());
    }

    @Test
    void rejectsPaymentAboveAvailableBalanceWithoutChangingBalance() {
        PaymentProcessor processor = new PaymentProcessor(20.0);

        assertFalse(processor.pay(25.0));
        assertEquals(20.0, processor.getAvailableBalance());
    }

    @Test
    void rejectsZeroAndNegativePayments() {
        PaymentProcessor processor = new PaymentProcessor(20.0);

        assertFalse(processor.pay(0.0));
        assertFalse(processor.pay(-5.0));
        assertEquals(20.0, processor.getAvailableBalance());
    }

    @Test
    void rejectsNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new PaymentProcessor(-1.0));
    }

    @Test
    void updatesBalanceAcrossSeveralPayments() {
        PaymentProcessor processor = new PaymentProcessor(50.0);

        assertTrue(processor.pay(10.0));
        assertTrue(processor.pay(40.0));
        assertFalse(processor.pay(1.0));
        assertEquals(0.0, processor.getAvailableBalance());
    }
}
