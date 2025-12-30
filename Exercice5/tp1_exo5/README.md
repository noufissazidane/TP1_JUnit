# 📂 Exercice 5 : Gestion de Fichiers (FileManager)

## 📝 Réponses aux questions (Travail Demandé)

### 3. Pourquoi est-il important de gérer les exceptions dans une interaction fichier ?
[cite_start]Interagir avec le système de fichiers est une opération risquée (fichier déplacé, supprimé, disque plein, droits d'accès refusés)[cite: 156].
Gérer les exceptions permet :
* D'éviter que l'application ne plante brutalement (crash).
* D'informer l'utilisateur avec un message clair (ex: "Fichier introuvable" au lieu d'une erreur système).
* De libérer les ressources proprement (fermer le flux de lecture).

### 4. Différence Exception Vérifiée vs Non Vérifiée & IOException
* **Exception Vérifiée (Checked) :** Ce sont les exceptions que le compilateur oblige à traiter (via `try-catch` ou `throws`). Elles correspondent à des erreurs externes prévisibles.
* **Exception Non Vérifiée (Unchecked) :** Ce sont les erreurs de logique de programmation (comme `NullPointerException`) qui ne sont pas vérifiées à la compilation.
* [cite_start]**IOException** est **vérifiée** car les erreurs d'entrée/sortie (disque, réseau) sont des événements externes courants et prévisibles qu'une application robuste doit obligatoirement anticiper[cite: 157, 158].

### 5. Avantages de l'intégration des tests avec Maven
* **Automatisation :** Une seule commande (`mvn test`) compile et lance tous les tests.
* **Portabilité :** Les tests s'exécutent de la même manière sur n'importe quelle machine ou serveur CI (Jenkins).
* [cite_start]**Sécurité :** Maven empêche la construction du projet (`mvn package`) si un seul test échoue, garantissant que le code livré est fonctionnel[cite: 159].

### 6. Comment tester des fichiers volumineux ou corrompus ?
* **Fichiers volumineux :** Il est déconseillé de créer un vrai fichier de 10 Go. On utilise plutôt des **Mocks** (objets simulés) pour faire croire à la méthode `readFile` qu'elle reçoit un flux de données infini, afin de vérifier si la mémoire (RAM) sature.
* [cite_start]**Fichiers corrompus :** On peut créer un fichier binaire (non-texte) contenant des octets aléatoires et vérifier comment la méthode `readString` réagit (si elle lance une `MalformedInputException` par exemple)[cite: 160].