# Code smell : héritage utilisé là où la composition convient

> *Les rôles des employés sont représentés par une hiérarchie de classes. Les rôles peuvent pourtant être cumulés et modifier un employé existant devrait être possible sans changer son type.*

Ce dépôt contient trois versions Maven d'un même programme de gestion des employés :

| Dossier | Contenu |
|---|---|
| `Employe-smell/` | Version avec le code smell |
| `Employe-IDE/` | Correction réalisée avec les refactorings de l'IDE |
| `Employe-LLM/` | Correction réalisée avec un LLM |

Chaque dossier est autonome et utilise Java 17 et JUnit 5.

```bash
cd Employe-smell  # ou Employe-IDE, Employe-LLM
mvn test
mvn compile
java -cp target/classes Main
```

Pour comparer les implémentations :

```bash
diff -ru Employe-smell/src Employe-IDE/src
diff -ru Employe-IDE/src Employe-LLM/src
```

## 1. Programme avec le smell

Le programme modélise les employés, les développeurs, les managers et les tech lead.

Dans `Employe-smell`, chaque rôle est une sous-classe de `Employe` :

```java
class Developpeur extends Employe
class Manager extends Employe
class TechLead extends Developpeur
```

Cette hiérarchie utilise l'héritage pour représenter des rôles qui correspondent plutôt à des capacités combinables :

- promouvoir un développeur en tech lead nécessite de créer un nouvel objet ;
- les autres références peuvent continuer à viser l'ancien objet ;
- les données et le savoir-faire du développeur doivent être copiés manuellement ;
- cumuler les rôles développeur et manager crée une nouvelle combinaison de classes ;
- ajouter des rôles ou des combinaisons supplémentaires ferait augmenter la hiérarchie.

`ServiceRH.promouvoir()` illustre ce problème : il construit un `TechLead` à partir d'un `Developpeur`, sans modifier l'objet initial.

## 2. Correction avec l'IDE

La correction utilise une relation de composition. `Employe` reste la seule classe métier principale et garde ses rôles optionnels dans ses champs :

```java
private Developpeur developpeur;
private Manager manager;
```

Les méthodes de `Employe` ajoutent ou délèguent les comportements associés à chaque rôle. `Developpeur` et `Manager` ne sont plus des sous-classes : ce sont des classes auxiliaires qui calculent leurs primes respectives et conservent les données propres à leur rôle.

Les refactorings principaux sont :

| Refactoring | Effet |
|---|---|
| Replace Inheritance with Delegation | Les rôles ne sont plus modélisés comme des sous-classes de `Employe` |
| Extract Class | `Developpeur` et `Manager` extraient les données et comportements spécifiques aux rôles |
| Encapsulate Field / changement des constructeurs | Les classes auxiliaires utilisent `Employe` pour accéder aux informations communes |
| Move Method / Move Field | Les primes et les données propres aux rôles sont déplacées hors de la hiérarchie |
| Inline / suppression de la hiérarchie | `TechLead` est remplacé par la combinaison des rôles développeur et manager |

La promotion devient une modification de l'objet existant :

```java
Employe lead = rh.promouvoir(ali);
// lead est la même instance que ali
```

`ServiceRH` ajoute simplement le rôle manager à un employé qui possède déjà le rôle développeur. Cela conserve toutes les références vers l'employé original.

## 3. Correction avec un LLM

La version `Employe-LLM/` applique la même architecture fondée sur la composition :

- `Employe` possède éventuellement un objet `Developpeur` et un objet `Manager` ;
- les rôles peuvent être ajoutés indépendamment ;
- le salaire de base est complété par les primes de chaque rôle actif ;
- la promotion conserve l'identité de l'objet ;
- les classes `Developpeur` et `Manager` conservent une référence vers l'employé concerné.

La différence principale avec la correction de l'IDE est visible dans l'encapsulation et l'organisation des délégations :

| Point | IDE | LLM |
|---|---|---|
| Champs de rôle | `developpeur` et `manager` | `developpeur` et `manager` |
| Visibilité des données | Plusieurs champs restés `protected` | Champs d'`Employe` rendus `private` |
| Délégation développeur | Méthode privée `roleDeveloppeur()` centralise le contrôle | Contrôles explicites dans chaque méthode |
| Délégation manager | `Manager.evaluer(e, nomManager)` reçoit le nom | `Manager` garde une référence à `Employe` |
| Vérification du rôle développeur | `aLeRoleDeveloppeur()` | `estDeveloppeur()` |
| Promotion | Retourne l'employé après ajout du rôle manager | Retourne l'employé après ajout du rôle manager |

## Comparaison des corrections

Les deux corrections éliminent `TechLead` et remplacent la hiérarchie par des rôles optionnels composés dans `Employe`. Elles permettent notamment :

- de promouvoir sans remplacer l'objet ;
- de cumuler développeur et manager ;
- de conserver les données métier et les références existantes ;
- d'étendre les rôles sans multiplier les sous-classes ;
- de conserver un salaire calculé à partir du salaire de base et des primes actives.

Les deux versions corrigées passent les 15 tests JUnit. Dans la version avec le smell, les 13 tests passent également.
