# Correction du code smell par un LLM

**Smell :** Code depends on concrete classes instead of abstractions/interfaces; reduces flexibility.

**LLM utilisé :** Claude (claude.ai)

## Prompt envoyé

```
Voici un projet Java qui contient le code smell suivant : « Code depends on
concrete classes instead of abstractions/interfaces; reduces flexibility. »
Réalise intégralement la correction de ce code smell :
1. Identifie précisément où se trouve le smell dans le code.
2. Applique les refactorings nécessaires et donne-moi le code complet de
   chaque fichier modifié ou créé.
3. Pour chaque modification, indique le nom du refactoring appliqué
   (selon le catalogue de Fowler) et les classes concernées.
4. Vérifie que les tests existants restent valides.
```

## Réponse de Claude

Je commence par extraire le projet et examiner le code.

Le smell est clair : `OrderService` dépend directement de `PaymentProcessor` et `EmailNotifier`. Je vérifie d'abord que les tests passent avant toute modification.

Le smell est corrigé : les 16 tests JUnit et le `Main` passent sans modification après le refactoring.

### 1. Où se trouve le smell

Le problème est dans `OrderService`, à trois endroits :

- Les champs sont typés avec des classes concrètes : `private final PaymentProcessor paymentProcessor;` et `private final EmailNotifier emailNotifier;`.
- Le constructeur exige ces mêmes types : `OrderService(PaymentProcessor, EmailNotifier)`.
- `process()` appelle `pay()` et `sendConfirmation()` directement sur ces implémentations.

Conséquence : pour payer autrement (carte, PayPal…) ou notifier par un autre canal (SMS…), il faut modifier `OrderService`. On ne peut pas non plus lui passer une fausse implémentation dans les tests. `PaymentProcessor` et `EmailNotifier` en eux-mêmes ne posent pas de problème. Le smell vient du client qui dépend d'eux.

### 2. Refactorings appliqués (catalogue de Fowler)

| # | Refactoring | Classes concernées | Effet |
|---|---|---|---|
| 1 | Extract Interface | `PaymentProcessor` → nouvelle `PaymentMethod` | Extrait `pay(double)` dans une interface que `PaymentProcessor` implémente |
| 2 | Extract Interface | `EmailNotifier` → nouvelle `Notifier` | Extrait `sendConfirmation(String, double)` dans une interface que `EmailNotifier` implémente |
| 3 | Change Function Declaration (Change Signature) | `OrderService` (constructeur) | Les paramètres passent de `PaymentProcessor, EmailNotifier` à `PaymentMethod, Notifier` |
| 4 | Rename Field (+ Rename Variable sur les paramètres) | `OrderService` | `paymentProcessor` → `paymentMethod`, `emailNotifier` → `notifier`, pour que les noms ne désignent plus l'implémentation |

Remarques :

- Extract Interface figure dans la 1ʳᵉ édition du catalogue (1999). La 2ᵉ édition ne l'a plus comme entrée séparée.
- Les étapes 3 et 4 correspondent à ce qu'IntelliJ appelle *Use Interface Where Possible*. C'est un nom de l'IDE, pas une entrée du catalogue de Fowler.
- Ensemble, ces refactorings appliquent le principe d'inversion des dépendances (le D de SOLID) : `OrderService` reçoit ses dépendances par le constructeur, sous forme d'abstractions.

### 3. Code complet des fichiers

**PaymentMethod.java (créé)**

```java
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
```

**Notifier.java (créé)**

```java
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
```

**PaymentProcessor.java (modifié : `implements PaymentMethod` + `@Override`)**

```java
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
```

**EmailNotifier.java (modifié : `implements Notifier` + `@Override`)**

```java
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
```

**OrderService.java (modifié : types, noms, Javadoc)**

```java
// Etudiant : BARATAY Mallory

/**
 * Service de traitement des commandes.
 *
 * Le service depend uniquement des abstractions PaymentMethod et Notifier,
 * injectees par le constructeur. Le moyen de paiement et le canal de
 * notification peuvent ainsi etre remplaces sans modifier cette classe.
 *
 * Realisation : programme realise avec l'aide d'un LLM. Demande formulee :
 * "Proposer un programme Java autonome illustrant une dependance a des
 * classes concretes au lieu d'interfaces, avec une methode main de test."
 * La proposition a ete adaptee manuellement : decoupage en plusieurs
 * fichiers, ajout des validations, des cas de test et des verifications
 * du solde et des notifications. Le resultat obtenu fonctionne apres ces
 * modifications.
 */
public class OrderService {
    private final PaymentMethod paymentMethod;
    private final Notifier notifier;

    public OrderService(PaymentMethod paymentMethod, Notifier notifier) {
        if (paymentMethod == null || notifier == null) {
            throw new IllegalArgumentException("Les dependances sont obligatoires.");
        }
        this.paymentMethod = paymentMethod;
        this.notifier = notifier;
    }

    public boolean process(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("La commande est obligatoire.");
        }

        boolean paymentAccepted = paymentMethod.pay(order.getAmount());
        if (paymentAccepted) {
            notifier.sendConfirmation(order.getCustomerEmail(), order.getAmount());
        }
        return paymentAccepted;
    }
}
```

Dans la Javadoc de `OrderService`, j'ai remplacé le paragraphe qui décrivait le smell et la « correction visée », puisqu'il n'est plus exact. J'ai gardé tel quel le paragraphe « Réalisation » écrit par Mallory.

Fichiers inchangés : `Order.java`, `Main.java` et les 4 classes de test. `Main` et les tests continuent de créer `PaymentProcessor` et `EmailNotifier` directement. C'est normal : c'est là qu'on choisit les implémentations à injecter, et ils ont besoin des méthodes propres à ces classes (`getAvailableBalance()`, `getSentMessages()`) pour leurs vérifications. Un point à revoir si tu veux : la Javadoc de `Main` dit encore que le programme est « volontairement écrit avant refactoring ». Je ne l'ai pas modifiée.

### 4. Vérification des tests

- Avant le refactoring : 16/16 tests verts, et `Main` affiche « Tous les tests sont passes. »
- Après le refactoring : 16/16 tests verts, et `Main` donne le même résultat. Aucun fichier de test n'a été modifié.

Ils restent valides parce que `PaymentProcessor` et `EmailNotifier` implémentent les nouvelles interfaces. On peut donc toujours les passer au nouveau constructeur. `new OrderService(null, …)` lève toujours l'exception attendue.

Substitution vérifiée : j'ai aussi fait un essai hors du projet. J'ai passé à `OrderService` un paiement et une notification « SMS » écrits en lambdas, sans toucher à sa classe, et ça fonctionne. Les deux interfaces n'ont qu'une méthode chacune, ce qui le permet.

Limite : Maven Central n'est pas accessible depuis mon environnement, donc je n'ai pas pu lancer `mvn test`. J'ai exécuté les vrais fichiers de test avec un petit substitut de JUnit 5 (`@Test` et les assertions utilisées) et un lanceur. Lance `mvn test` chez toi pour confirmer avec le vrai JUnit 5.11.4.

Le projet complet refactoré est dans `Payement-refactored.zip`, avec la même arborescence que l'original, pour le mettre dans la branche du smell.

## Vérification locale

- `mvn clean package` : 16 tests exécutés, 0 échec, 0 erreur (`OrderTest` 4, `PaymentProcessorTest` 5, `EmailNotifierTest` 2, `OrderServiceTest` 5).
- Exécution de `Main` : « Tous les tests sont passes. »
