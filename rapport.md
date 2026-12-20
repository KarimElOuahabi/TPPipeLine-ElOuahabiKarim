# Rapport de TP — Intégration Slack

**Karim El Ouahabi** · 20 décembre 2026  
Branche `SlackPipeLine-ElOuahabiKarim` · Révision testée `93a02b2`

## Objectif

Informer l’équipe du démarrage et du résultat de chaque build de la calculatrice Java. Le message contient le nom du job, son numéro, son état et le lien vers Jenkins pour consulter les journaux.

## Réalisation

Après la récupération du code Git, Jenkins appelle le script Python avec l’état `STARTED`. Maven compile les sources, vérifie l’addition et la soustraction avec JUnit, puis produit le JAR. Jenkins publie les résultats XML et conserve le JAR avec son empreinte. Le bloc `post` transmet l’état final, y compris en cas d’échec des tests.

Le script envoie une requête HTTP POST avec un objet JSON contenant le champ `text`. En mode réel, Jenkins fournit temporairement l’URL du webhook via Credentials Binding. Le script limite la destination à `https://hooks.slack.com/services/`, refuse les redirections et attend au maximum dix secondes pour la connexion. Une erreur de notification fait échouer l’étape.

## Résultats observés

Le premier essai s’est arrêté avant la compilation à cause d’une variable de configuration Git vide. Après correction dans l’environnement du processus Jenkins, le build n° 2 a récupéré la branche GitHub et s’est terminé en 45 secondes.

| Contrôle | Résultat du build n° 2 |
| --- | --- |
| Notification initiale | `STARTED` · HTTP 200, réponse `ok` en local |
| Compilation | Réussie, cible Java 11 |
| Tests JUnit | 2 exécutés, 0 échec, 0 erreur, 0 ignoré |
| Archivage | `calculator-1.0.0.jar` |
| Notification finale | `SUCCESS` · HTTP 200, réponse `ok` en local |

## Portée de la validation

Le récepteur temporaire écoute uniquement sur `127.0.0.1`. Il vérifie le chemin, le type de contenu et le JSON reçu avant de répondre. Cet essai valide les appels HTTP du pipeline. En l’absence de canal et de webhook Slack, l’authentification et la réception des messages dans Slack restent à tester.

[Consulter les captures et la procédure d’activation](README.md)
