import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {
    @Test
    void createsValidOrder() {
        Order order = new Order("alice@example.com", 35.0);

        assertEquals("alice@example.com", order.getCustomerEmail());
        assertEquals(35.0, order.getAmount());
    }

    @Test
    void rejectsMissingEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("  ", 10.0));
    }

    @Test
    void rejectsNullEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order(null, 10.0));
    }

    @Test
    void rejectsNullOrNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("alice@example.com", 0.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Order("alice@example.com", -5.0));
    }
}
