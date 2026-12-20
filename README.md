# Intégration de Slack dans Jenkins

**Karim El Ouahabi** · `SlackPipeLine-ElOuahabiKarim` · 20 décembre 2026

Le build Jenkins **n° 2** a compilé la calculatrice Java, exécuté les deux tests JUnit et archivé `calculator-1.0.0.jar`. Les notifications de début et de fin ont reçu une réponse HTTP 200 **sur un récepteur local**. La livraison dans un canal Slack reste à vérifier.

[Rapport](rapport.md) · [Jenkinsfile](Jenkinsfile) · [Script de notification](ci/notify.py)

## Reproduire le build

1. Préparer un agent avec Git, un JDK 21, Maven 3 et Python 3 (`python` sous Windows, `python3` sous Linux). Déclarer Maven sous le nom `Maven3` dans Jenkins.
2. Installer les extensions Pipeline déclaratif, Git, JUnit et Credentials Binding.
3. Créer un job **Pipeline** et choisir **Pipeline script from SCM** avec Git. Utiliser le dépôt `https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim.git`, la branche `*/SlackPipeLine-ElOuahabiKarim` et le chemin `Jenkinsfile`.
4. Lancer le job avec `SLACK_LIVE` désactivé pour le test local. Pour vérifier uniquement le projet Java hors Jenkins, exécuter `mvn clean verify`.

## Activer l’envoi dans Slack

Dans l’application Slack du groupe, activer **Incoming Webhooks** et associer un webhook au canal destinataire. Enregistrer son URL dans Jenkins sous forme de **Secret text** avec l’identifiant `slack-webhook`. Limiter ce secret au job de confiance et ne jamais le déposer dans Git.

Relancer avec **Build with Parameters** et cocher `SLACK_LIVE`. Vérifier dans le canal que les deux messages portent le même numéro de build et que le lien ouvre la bonne exécution.

## Captures du build n° 2

La page de résultat indique la branche, la révision testée, le fichier JAR et le bilan des tests.

![Résultat Jenkins du build 2](captures/slack-build.png)

La console indique le mode local, la réponse du récepteur et le statut final de Jenkins.

![Réponse HTTP 200 du récepteur local et succès de Jenkins](captures/slack-console.png)
