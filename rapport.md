[![Ouvrir la branche sur GitHub](captures/branche.svg)](https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim/tree/SlackPipeLine-ElOuahabiKarim)

# Rapport de TP — Intégration Slack

**Karim El Ouahabi** · 20 décembre 2026

Branche `SlackPipeLine-ElOuahabiKarim` · Révision testée `a3891a7`

## Objectif

Informer l’équipe du démarrage et du résultat de chaque build de la calculatrice Java. Le message contient le nom du job, son numéro, son état et le lien vers Jenkins pour consulter les journaux.

## Réalisation

Après la récupération du code Git, Jenkins appelle le script Python avec l’état `STARTED`. Maven compile les sources, vérifie l’addition et la soustraction avec JUnit, puis produit le JAR. Jenkins publie les résultats XML et conserve le JAR avec son empreinte. Le bloc `post` transmet l’état final, y compris en cas d’échec des tests.

Le script envoie une requête HTTP POST avec un objet JSON contenant le champ `text`. En mode réel, Jenkins fournit temporairement l’URL du webhook via Credentials Binding. Le script limite la destination à `https://hooks.slack.com/services/`, refuse les redirections et attend au maximum dix secondes pour la connexion. Une erreur de notification fait échouer l’étape.

## Résultats observés

Le build n° 2 a validé le format JSON avec un récepteur local. Pour le build n° 3, l’application **Jenkins TP** a été installée dans **Karim DevOps** avec la seule autorisation `incoming-webhook`. Le webhook associé à **#new-channel** a été enregistré dans Jenkins sous l’identifiant `slack-webhook`. Le paramètre `SLACK_LIVE` a été activé pour cette exécution.

| Contrôle | Résultat du build n° 3 |
| --- | --- |
| Notification de début | `STARTED` reçu dans Slack, HTTP 200 |
| Compilation | Réussie, cible Java 11 |
| Tests JUnit | 2 exécutés, 0 échec, 0 erreur, 0 ignoré |
| Archivage | `calculator-1.0.0.jar` |
| Notification finale | `SUCCESS` reçu dans Slack, HTTP 200 |
| Durée totale | 41 secondes |

## Conclusion

Les deux messages visibles dans le canal correspondent au build n° 3 de la branche demandée. La console confirme que Slack a accepté la notification finale. Le lien intégré aux messages pointe vers l’instance Jenkins locale. Pour le rendre accessible à une équipe distante, il faudrait configurer une adresse Jenkins accessible à cette équipe.

[Consulter les trois captures et la procédure de reproduction](README.md)
