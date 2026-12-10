# MiniCalc

Petite calculatrice Java servant de **support à un projet de démonstration d'une pipeline CI/CD DevSecOps**.

L'application est volontairement simple : l'intérêt du projet est la chaîne qui l'entoure (build automatisé, tests, couverture de code, analyse qualité, scans de sécurité, conteneurisation et déploiement continu).

---

## 1. Objectif

Fournir une application minimale, propre et testée, sur laquelle s'appuie une pipeline CI/CD pour illustrer :

- La compilation automatisée avec Maven.
- L'exécution automatique des tests avec JUnit 5.
- La mesure de la couverture de code avec JaCoCo.
- Un **quality gate** qui vérifie les seuils de couverture.
- L'analyse statique du code avec SonarQube.
- Le scan de sécurité avec Trivy.
- La construction et la publication d'une image Docker.
- Le déploiement continu avec GitOps, Argo CD et Kubernetes.

La calculatrice réalise quatre opérations : addition, soustraction, multiplication et division, avec gestion de la division par zéro.

---

## 2. Technologies

| Outil | Version | Rôle |
|---|---|---|
| Java | 17 | Langage |
| Maven | 3.8+ | Build et gestion des dépendances |
| JUnit 5 (Jupiter) | 5.10.2 | Tests automatisés |
| Maven Surefire | 3.2.5 | Exécution des tests |
| JaCoCo | 0.8.12 | Mesure de couverture et rapport HTML |
| SonarQube | — | Analyse statique et qualité du code |
| Trivy | 0.36.0 (GitHub Action) | Scan de sécurité |
| Docker | — | Conteneurisation |
| GitHub Actions | — | Automatisation CI/CD |
| GitHub Container Registry | GHCR | Stockage des images Docker |
| Kubernetes | — | Orchestration des conteneurs |
| Minikube | — | Cluster Kubernetes local |
| Argo CD | — | Déploiement continu GitOps |

---

## 3. Structure du projet

```text
minicalc/
├── .github/
│   └── workflows/
│       └── ci.yml
├── k8s/
│   └── deployment.yaml
├── src/
│   ├── main/java/com/minicalc/
│   │   ├── Calculator.java
│   │   └── Main.java
│   └── test/java/com/minicalc/
│       └── CalculatorTest.java
├── Dockerfile
├── pom.xml
├── README.md
└── .gitignore
```

La logique métier (`src/main/java`) est séparée des tests (`src/test/java`).

### Classes

- **`Calculator`** : contient les méthodes `add`, `subtract`, `multiply` et `divide`. La méthode `divide` lève une `ArithmeticException` si le diviseur vaut 0.
- **`Main`** : programme en console permettant de tester manuellement les opérations. Il est exclu de la mesure JaCoCo.

Le fichier `Dockerfile` définit la construction de l'image de l'application.

Le workflow `.github/workflows/ci.yml` décrit les étapes automatisées de la pipeline.

Le dossier `k8s/` contient le manifeste Kubernetes de déploiement.

---

## 4. Lancer le projet

**Prérequis :** JDK 17 et Maven 3.8+.

Vérifier les installations :

```bash
java -version
mvn -version
```

Depuis la racine du projet :

| Commande | Effet |
|---|---|
| `mvn clean compile` | Nettoie et compile le code source |
| `mvn test` | Exécute les tests JUnit 5 |
| `mvn verify` | Exécute les tests, vérifie les seuils JaCoCo et construit le JAR |

**Rapport de couverture HTML :** `target/site/jacoco/index.html`

### Lancer l'application

Dans Eclipse : clic droit sur `Main.java` > **Run As > Java Application**.

Exemple :

```text
Premier nombre : 10
Opérateur (+, -, *, /) : /
Deuxième nombre : 4
Résultat de MiniCalc v2 : 2.5
```

Les nombres décimaux s'écrivent avec un point.

---

## 5. Les tests

Tous les tests sont dans `com.minicalc.CalculatorTest`.

**Résultat : 14 tests exécutés, 0 échec, 0 erreur.**

Les tests couvrent les quatre opérations, les valeurs positives et négatives, les valeurs nulles, les nombres décimaux et la division par zéro.

### Types de tests réalisés

- Tests unitaires avec JUnit 5.
- Tests fonctionnels en boîte noire.
- Tests structurels en boîte blanche.
- Classes d'équivalence.
- Valeurs limites.
- Tests paramétrés avec `@ParameterizedTest` et `@CsvSource`.
- Tests de robustesse avec `assertThrows`.
- Tests de non-régression exécutés automatiquement dans la pipeline.

### Annotations JUnit 5 utilisées

`@Test`, `@BeforeEach`, `@DisplayName`, `@ParameterizedTest`, `@CsvSource`.

---

## 6. Couverture de code (JaCoCo)

| Indicateur | Résultat |
|---|---|
| Instructions | 28 sur 28 (100 %) |
| Branches | 2 sur 2 (100 %) |
| Lignes | 7 sur 7 (100 %) |
| Méthodes | 5 sur 5 (100 %) |

Les deux branches mesurées correspondent aux deux cas de la condition de division par zéro.

### Quality gate

Le `pom.xml` impose un minimum de 80 % de couverture de lignes et de branches.

Si ces seuils ne sont pas atteints, `mvn verify` échoue.

Le rapport XML est généré dans `target/site/jacoco/jacoco.xml` et utilisé notamment pour l'analyse SonarQube.

---

## 7. Pipeline CI/CD DevSecOps

La pipeline est définie dans `.github/workflows/ci.yml` et automatisée avec GitHub Actions.

Elle est déclenchée lors d'un push sur `main` ou d'une pull request ciblant `main`.

| Étape | Outil | Rôle |
|---|---|---|
| Build | Maven | Compilation du projet |
| Tests | JUnit 5 | Exécution des 14 tests |
| Couverture | JaCoCo | Mesure et vérification des seuils |
| Analyse qualité | SonarQube | Analyse statique et Quality Gate |
| Scan de sécurité | Trivy | Scan du système de fichiers et de l'image Docker |
| Build Docker | Docker | Construction de l'image |
| Publication | GHCR | Publication de l'image |
| Mise à jour GitOps | GitHub Actions | Mise à jour du tag de l'image dans le dépôt GitOps |
| Synchronisation | Argo CD | Synchronisation de l'état souhaité |
| Déploiement | Kubernetes | Exécution de l'application |

### Déroulement

1. Un développeur pousse une modification sur GitHub.
2. GitHub Actions lance la compilation et les tests.
3. JaCoCo mesure la couverture et vérifie les seuils.
4. SonarQube analyse la qualité du code.
5. Trivy effectue les scans de sécurité.
6. Docker construit l'image de l'application.
7. L'image est publiée dans GHCR.
8. Le dépôt GitOps est automatiquement mis à jour avec le nouveau tag.
9. Argo CD détecte le changement et synchronise Kubernetes.
10. Kubernetes déploie la nouvelle version de l'application.

### Résultats de la démonstration

- 14 tests automatisés réussis.
- Couverture JaCoCo de 100 % sur le code mesuré.
- Quality Gate SonarQube validé.
- Aucun résultat HIGH ou CRITICAL détecté lors du dernier scan Trivy.
- Image Docker publiée dans GHCR.
- Dépôt GitOps mis à jour automatiquement.
- Application Argo CD : Healthy / Synced.
- Déploiement Kubernetes : 2/2 réplicas prêts.
- Nouvelle version de MiniCalc exécutée dans un Pod.

---

## 8. Réalisation

Projet réalisé en binôme dans le cadre d'une démonstration de pipeline CI/CD DevSecOps.

Ce projet met en pratique les concepts d'intégration continue, de tests automatisés, de sécurité, de conteneurisation et de déploiement continu.
Projet réalisé par **KHsalma123** dans le cadre d'une démonstration de pipeline CI/CD DevSecOps.

GitHub : [KHsalma123](https://github.com/KHsalma123)
