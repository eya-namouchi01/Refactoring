// Etudiants : a completer

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Simule un service concret d'envoi d'e-mails.
 */
public class EmailNotifier implements Notifier {
    private final List<String> sentMessages = new ArrayList<>();

    @Override
    public void sendConfirmation(String customerEmail, double amount) {
        sentMessages.add(
                "Confirmation envoyee a " + customerEmail + " pour " + amount + " euros."
        );
    }

    public List<String> getSentMessages() {
        return Collections.unmodifiableList(sentMessages);
    }
}
