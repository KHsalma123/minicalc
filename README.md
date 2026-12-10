# MiniCalc

Petite calculatrice Java servant de **support à un projet de démonstration d'une pipeline CI/CD DevSecOps**.

L'application est volontairement simple : l'intérêt du projet n'est pas la calculatrice elle-même, mais la chaîne qui l'entoure (build automatisé, tests, mesure de couverture de code, contrôle qualité).

---

## 1. Objectif

Fournir une application minimale, propre et entièrement testée, sur laquelle on peut brancher une pipeline CI/CD pour illustrer :

- la compilation automatisée (Maven) ;
- l'exécution automatique des tests (JUnit 5) ;
- la mesure de la couverture de code (JaCoCo) ;
- un **quality gate** : le build échoue si la couverture est insuffisante.

La calculatrice réalise quatre opérations : addition, soustraction, multiplication et division (avec gestion de la division par zéro).

---

## 2. Technologies

| Outil | Version | Rôle |
|---|---|---|
| Java | 17 | Langage |
| Maven | 3.8+ | Build et gestion des dépendances |
| JUnit 5 (Jupiter) | 5.10.2 | Tests automatisés |
| Maven Surefire | 3.2.5 | Exécution des tests dans Maven |
| JaCoCo | 0.8.12 | Mesure de couverture et rapport HTML |

Aucun framework supplémentaire (pas de Spring Boot, de base de données ni d'interface graphique).

---

## 3. Structure du projet

```
minicalc/
├── pom.xml                                   Configuration Maven, JUnit 5, JaCoCo
├── README.md
├── .gitignore
└── src/
    ├── main/java/com/minicalc/
    │   ├── Calculator.java                   Logique métier
    │   └── Main.java                         Lanceur en console (test manuel)
    └── test/java/com/minicalc/
        └── CalculatorTest.java               Tests automatisés JUnit 5
```

La logique métier (`src/main/java`) est séparée des tests (`src/test/java`).

### Classes

- **`Calculator`** : contient les méthodes `add`, `subtract`, `multiply` et `divide`. La méthode `divide` lève une `ArithmeticException` (« Division par zéro impossible ») si le diviseur vaut 0.
- **`Main`** : petit programme en console qui demande deux nombres et un opérateur (`+`, `-`, `*`, `/`), puis affiche le résultat. Il sert uniquement à essayer l'application à la main. Il est **exclu de la mesure JaCoCo** (voir le `pom.xml`).

---

## 4. Lancer le projet

**Prérequis :** JDK 17 et Maven 3.8+ (vérifier avec `java -version` et `mvn -version`).

Depuis la racine du projet (là où se trouve `pom.xml`) :

| Commande | Effet |
|---|---|
| `mvn clean compile` | Nettoie `target/` et compile le code source |
| `mvn test` | Compile, exécute les tests JUnit 5 et génère le rapport JaCoCo |
| `mvn verify` | Fait tout ce qui précède, vérifie le seuil de couverture et construit le JAR |

**Rapport de couverture HTML :** `target/site/jacoco/index.html`

### Lancer l'application (console)

Dans Eclipse : clic droit sur `Main.java` > **Run As > Java Application**, puis saisir dans la console, par exemple :

```
Premier nombre : 10
Opérateur (+, -, *, /) : /
Deuxième nombre : 4
Résultat : 2.5
```

Les nombres décimaux s'écrivent avec un point (`2.5`).

### Utilisation dans Eclipse

1. **File > Import > Maven > Existing Maven Projects**, puis sélectionner le dossier contenant `pom.xml`.
2. Pour Maven : clic droit sur le projet > **Run As > Maven test** ou **Maven verify** (ou **Maven build...** avec le goal `clean verify`).
3. Pour JUnit seul : clic droit sur `CalculatorTest.java` > **Run As > JUnit Test**.

---

## 5. Les tests

Tous les tests sont dans une seule classe : **`com.minicalc.CalculatorTest`**
(`src/test/java/com/minicalc/CalculatorTest.java`).

**Résultat : 14 tests exécutés, 0 échec, 0 erreur.**
(10 méthodes `@Test` + 4 cas du test paramétré.)

| Opération | Méthode de test | Ce qui est vérifié | Type |
|---|---|---|---|
| Addition | `add_shouldReturnSum` | `2 + 3 = 5` | Fonctionnel |
| Addition | `add_shouldHandleVariousCases` (4 cas) | `0+0`, `-2+3`, `-2+(-3)`, `1.5+2.5` | Fonctionnel, paramétré |
| Soustraction | `subtract_shouldReturnDifference` | `5 - 3 = 2` | Fonctionnel |
| Soustraction | `subtract_shouldReturnNegativeResult` | `3 - 5 = -2` | Fonctionnel |
| Multiplication | `multiply_shouldReturnProduct` | `3 × 4 = 12` | Fonctionnel |
| Multiplication | `multiply_byZero_shouldReturnZero` | `7 × 0 = 0` | Valeur limite |
| Multiplication | `multiply_withNegative_shouldReturnNegative` | `-3 × 4 = -12` | Classe d'équivalence |
| Division | `divide_shouldReturnQuotient` | `5 / 2 = 2.5` | Structurel : branche `b != 0` |
| Division | `divide_negativeNumber_shouldReturnNegativeQuotient` | `-8 / 2 = -4` | Classe d'équivalence |
| Division | `divide_zeroByNonZero_shouldReturnZero` | `0 / 5 = 0` | Valeur limite |
| Division | `divide_byZero_shouldThrowArithmeticException` | Exception levée avec le bon message | Structurel : branche `b == 0`, robustesse |

### Types de tests réalisés

- **Tests unitaires** : chaque méthode de `Calculator` est testée isolément avec JUnit 5.
- **Tests fonctionnels (boîte noire)** : cas conçus à partir du comportement attendu (entrées et résultats), sans regarder le code.
- **Tests structurels (boîte blanche)** : cas conçus à partir du code. La condition `if (b == 0)` a deux branches, et chacune a son test.
- **Techniques de conception** : classes d'équivalence (positifs, négatifs, décimaux), valeurs limites (zéro), tests paramétrés (`@ParameterizedTest` avec `@CsvSource`).
- **Test de robustesse** : la division par zéro est vérifiée avec `assertThrows`, en contrôlant le type de l'exception et son message.
- **Tests de non-régression** : ces tests automatiques seront rejoués à chaque modification dans la pipeline CI/CD.
- **Test manuel** : l'application `Main` a été lancée en console (par exemple `10 / 0` affiche `Erreur : Division par zéro impossible`).

### Annotations JUnit 5 utilisées

`@Test`, `@BeforeEach`, `@DisplayName`, `@ParameterizedTest`, `@CsvSource`.

---

## 6. Couverture de code (JaCoCo)

| Indicateur | Résultat |
|---|---|
| Instructions | 28 sur 28 (**100 %**) |
| Branches | 2 sur 2 (**100 %**) |
| Lignes | 7 sur 7 |
| Méthodes | 5 sur 5 |

Les deux branches mesurées correspondent aux deux cas de la condition `if (b == 0)` dans `divide`.

### Quality gate

Le `pom.xml` impose un minimum de **80 %** de couverture de lignes et de branches. Si ce seuil n'est pas atteint, `mvn verify` échoue. C'est ce mécanisme qui bloquera la pipeline en cas de code insuffisamment testé.

Le fichier `target/site/jacoco/jacoco.xml` est aussi généré : il pourra être exploité par un outil d'analyse (par exemple SonarQube).

---

## 7. Pipeline CI/CD DevSecOps

Ce dépôt est la base de la démonstration. La pipeline s'appuiera sur les commandes Maven ci-dessus :

| Étape | Contenu | Statut |
|---|---|---|
| Build | `mvn clean compile` | Prêt |
| Tests | `mvn test` (14 tests) | Prêt |
| Couverture et quality gate | `mvn verify` (JaCoCo, seuil 80 %) | Prêt |
| Analyse statique du code (SAST) | À ajouter | À venir |
| Analyse des dépendances (SCA) | À ajouter | À venir |

---

## 8. Auteur

Projet réalisé par **KHsalma123** dans le cadre d'une démonstration de pipeline CI/CD DevSecOps.
