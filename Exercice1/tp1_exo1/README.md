# 💱 Exercice 1 : Convertisseur de Devises

Ce projet implémente un convertisseur de devises (MAD <-> EUR) avec gestion des taux de change.

## 🧪 Tests Réalisés
Les tests unitaires (JUnit 5) couvrent :
* Conversions standards et inverses.
* Cas limites (0, montants négatifs).
* Validation des taux de change (pas de taux négatifs).
* Simulation d'entrées utilisateur via la console (`MainTest`).

## 📚 Réponses aux Questions Théoriques

### 1. Pourquoi tester les valeurs limites (0, négatif, taux extrêmes) ?
[cite_start]Il est crucial de tester ces valeurs car c'est là que surviennent la majorité des bugs (effets de bord)[cite: 44].
* **0 :** Vérifie la neutralité du calcul.
* **Négatif :** Vérifie la robustesse et la sécurité (on ne doit pas convertir de l'argent inexistant).
* **Extrêmes :** Prévient les erreurs de dépassement de mémoire (overflow) ou de précision.

### 2. Tests automatiques pour la performance et la compatibilité ?
* [cite_start]**Performance :** On peut utiliser des outils comme **JMeter** pour simuler des milliers de conversions à la seconde et vérifier que le temps de réponse reste acceptable[cite: 45].
* **Compatibilité :** On peut configurer un pipeline CI (Jenkins) pour exécuter les tests JUnit sur différentes versions de Java (JDK 8, 11, 17) et différents OS.

### 3. Avantages de Maven
[cite_start]Maven permet de[cite: 47]:
* Gérer automatiquement les dépendances (comme JUnit) sans télécharger de JAR manuellement.
* Standardiser le cycle de vie du projet (compilation, tests, packaging) avec des commandes simples comme `mvn test`.

### 4. Ajouter un rapport détaillé
Pour obtenir un rapport HTML lisible, on ajoute le plugin `maven-surefire-report-plugin` dans le `pom.xml`. [cite_start]La commande `mvn site` génère ensuite un site web avec les résultats des tests[cite: 48].