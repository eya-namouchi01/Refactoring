# Code smell : dépendance à des classes concrètes

> *Code depends on concrete classes instead of abstractions/interfaces; reduces flexibility.*

Cette branche (`smell/concrete-class-dependency`) traite un seul code smell. Elle contient trois versions du même programme de traitement de commandes : le code d'origine avec le smell, sa correction avec un IDE et sa correction par un LLM.

## Organisation de la branche

| Dossier | Contenu | Tag |
|---|---|---|
| `Payement-smell/` | Programme d'origine, avant refactoring | `dependency-smell` |
| `Payement-ide/` | Correction avec les refactorings d'IntelliJ IDEA | `dependency-fix-ide` |
| `Payement-llm/` | Correction réalisée intégralement par un LLM (Claude) | `dependency-fix-llm` |

Chaque dossier est un projet Maven autonome (Java 17, JUnit 5) :

```bash
cd Payement-ide        # ou Payement-smell, Payement-llm
mvn clean test         # tests JUnit
mvn compile exec:java -Dexec.mainClass=Main   # ou exécuter Main depuis l'IDE
```

Pour comparer les versions :

```bash
diff -r Payement-smell/src Payement-ide/src
diff -r Payement-ide/src Payement-llm/src
git diff dependency-smell dependency-fix-ide
```

## 1. Programme avec le smell

**Auteur :** BARATAY Mallory

Le programme simule le traitement d'une commande : `OrderService` débite un moyen de paiement (`PaymentProcessor`), puis envoie une confirmation par e-mail (`EmailNotifier`) si le paiement est accepté.

**Localisation du smell :** la classe `OrderService` dépend directement de deux classes concrètes :

```java
private final PaymentProcessor paymentProcessor;
private final EmailNotifier emailNotifier;

public OrderService(PaymentProcessor paymentProcessor, EmailNotifier emailNotifier)
```

`OrderService` n'utilise pourtant que `pay()` et `sendConfirmation()`. Le smell a deux conséquences :

- ajouter un autre moyen de paiement (carte, PayPal) ou un autre canal de notification (SMS) oblige à modifier `OrderService` ;
- les tests de `OrderService` ne peuvent pas remplacer ces dépendances par des implémentations simulées.

Les autres classes ne sont pas concernées : `Order` est une classe de données sans comportement variable, et `Main` est l'endroit où les implémentations concrètes sont créées.

## 2. Correction avec l'IDE

**Réalisée par :** Eya NAMOUCHI, sur le programme de BARATAY Mallory
**IDE :** IntelliJ IDEA

### Refactorings appliqués

| # | Refactoring (menu *Refactor*) | Classes concernées | Effet |
|---|---|---|---|
| 1 | Extract Interface, suivi du remplacement des usages et du renommage des variables proposés par IntelliJ | `PaymentProcessor` → `PaymentMethod`, `OrderService` | Crée l'interface `PaymentMethod` (méthode `pay(double)`), remplace le type `PaymentProcessor` par `PaymentMethod` dans le champ et le paramètre du constructeur de `OrderService`, et les renomme `paymentProcessor` → `paymentMethod` |
| 2 | Extract Interface, suivi du remplacement des usages proposé par IntelliJ | `EmailNotifier` → `Notifier`, `OrderService` | Crée l'interface `Notifier` (méthode `sendConfirmation(String, double)`) et remplace le type `EmailNotifier` par `Notifier` dans `OrderService` ; le nom du champ n'a pas été modifié par cette opération |
| 3 | Rename (Shift+F6) | `OrderService` | Renomme le champ et le paramètre `emailNotifier` → `notifier`, pour que leur nom ne désigne plus l'implémentation |

Après Extract Interface, IntelliJ affiche une prévisualisation des références de `OrderService` à remplacer par l'interface (« References to 'PaymentProcessor' to be replaced with references to 'PaymentMethod' »), puis applique le remplacement après validation. Les fichiers de test et `Main` ne sont pas modifiés, car ils utilisent des méthodes absentes des interfaces.

Les méthodes `getSentMessages()` et `getAvailableBalance()` sont restées hors des interfaces : elles sont propres à ces implémentations et `OrderService` ne les utilise pas.

### Modifications faites à la main

Aucun refactoring nécessaire n'a manqué dans l'IDE. Seuls les commentaires ont été modifiés à la main :

- la Javadoc de `OrderService`, qui décrivait encore le smell et la correction prévue ;
- la Javadoc de `Main`, qui présentait le programme comme écrit avant refactoring ;
- l'ajout d'une Javadoc aux interfaces `Notifier` et `PaymentMethod`.

## 3. Correction avec un LLM

**LLM utilisé :** Claude (claude.ai)

Le LLM a reçu le projet avec le smell et un prompt lui demandant de localiser le smell, de le corriger intégralement, de nommer chaque refactoring appliqué selon le catalogue de Fowler et de vérifier les tests. Le prompt et la réponse complète sont dans [`Payement-llm/LLM.md`](Payement-llm/LLM.md).

### Refactorings annoncés par le LLM

| # | Refactoring (catalogue de Fowler) | Classes concernées |
|---|---|---|
| 1 | Extract Interface | `PaymentProcessor` → `PaymentMethod` |
| 2 | Extract Interface | `EmailNotifier` → `Notifier` |
| 3 | Change Function Declaration (Change Signature) | constructeur de `OrderService` |
| 4 | Rename Field (+ Rename Variable) | champs et paramètres de `OrderService` |

Le code produit a été copié sans modification. Vérification locale : `mvn clean package` exécute 16 tests sans échec, et `Main` passe tous ses contrôles.

## Comparaison des deux corrections

Les deux corrections aboutissent au même code : mêmes interfaces (`Notifier`, `PaymentMethod`), mêmes noms de champs, mêmes classes modifiées, tests inchangés. Cette convergence s'explique en partie par le commentaire d'origine de `OrderService`, qui suggérait déjà ces deux interfaces.

| Point | IDE | LLM |
|---|---|---|
| Changement de type des dépendances | Fait automatiquement par IntelliJ à la suite d'Extract Interface | Change Function Declaration (nom du catalogue de Fowler) |
| Renommage des champs | `paymentMethod` : proposé automatiquement par IntelliJ ; `notifier` : Rename appliqué séparément | Rename Field + Rename Variable |
| Javadoc des interfaces | Une ligne par interface | Javadoc détaillée sur chaque méthode (`@param`, `@return`) |
| Javadoc de `OrderService` | Mise à jour | Mise à jour |
| Javadoc de `Main` | Mise à jour | Non modifiée ; le LLM signale qu'elle n'est plus exacte |
| Vérification | Tests exécutés dans l'IDE et avec Maven | Tests exécutés par le LLM avec un substitut de JUnit, puis confirmés localement avec Maven |
