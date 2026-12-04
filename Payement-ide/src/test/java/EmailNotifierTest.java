import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailNotifierTest {
    @Test
    void sendsAndStoresConfirmation() {
        EmailNotifier notifier = new EmailNotifier();

        notifier.sendConfirmation("alice@example.com", 35.0);

        assertEquals(1, notifier.getSentMessages().size());
        assertEquals(
                "Confirmation envoyee a alice@example.com pour 35.0 euros.",
                notifier.getSentMessages().get(0)
        );
    }

    @Test
    void returnedMessageListCannotBeModified() {
        EmailNotifier notifier = new EmailNotifier();

        assertThrows(UnsupportedOperationException.class,
                () -> notifier.getSentMessages().add("message interdit"));
    }
}
