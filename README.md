# Intégration de Slack dans Jenkins

**Karim El Ouahabi** · `SlackPipeLine-ElOuahabiKarim` · 20 décembre 2026

Le build Jenkins **n° 3** a réussi en **41 secondes**. Les deux tests JUnit ont réussi et Jenkins a archivé `calculator-1.0.0.jar`. L’application **Jenkins TP** a publié les messages `STARTED` et `SUCCESS` dans **Karim DevOps → #new-channel**.

[Rapport](rapport.md) · [Jenkinsfile](Jenkinsfile) · [Script de notification](ci/notify.py)

## Reproduire le build

1. Préparer un agent avec Git, un JDK 21, Maven 3 et Python 3 (`python` sous Windows, `python3` sous Linux). Déclarer Maven sous le nom `Maven3` dans Jenkins.
2. Installer les extensions Pipeline déclaratif, Git, JUnit et Credentials Binding.
3. Créer un job **Pipeline** et choisir **Pipeline script from SCM** avec Git. Utiliser le dépôt `https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim.git`, la branche `*/SlackPipeLine-ElOuahabiKarim` et le chemin `Jenkinsfile`.
4. Lancer le job avec `SLACK_LIVE` désactivé pour le test local. Pour vérifier uniquement le projet Java hors Jenkins, exécuter `mvn clean verify`.

## Activer l’envoi dans Slack

Dans l’application Slack du groupe, activer **Incoming Webhooks** et associer un webhook au canal destinataire. Enregistrer son URL dans Jenkins sous forme de **Secret text** avec l’identifiant `slack-webhook`. Limiter ce secret au job de confiance et ne jamais le déposer dans Git.

Relancer avec **Build with Parameters** et cocher `SLACK_LIVE`. Vérifier dans le canal que les deux messages portent le même numéro de build et que le lien ouvre la bonne exécution.

## Captures du build n° 3

### 1. Réception dans Slack

Les deux messages de Jenkins TP indiquent le même job et le même numéro de build. Le lien vers Jenkins utilise l’adresse locale de la machine de démonstration et fonctionne lorsque le serveur y est démarré.

![Messages STARTED et SUCCESS dans new-channel](captures/slack-live.jpg)

### 2. Tests et archivage

La page de résultat identifie la branche, la révision `a3891a7`, le JAR et le bilan des tests.

![Build Jenkins numéro 3 réussi](captures/slack-build3.jpg)

### 3. Confirmation HTTP

Le script s’exécute avec `--live`. Slack répond `HTTP 200 ok` et Jenkins termine avec le statut `SUCCESS`.

![Confirmation de Slack dans la console Jenkins](captures/slack-console3.jpg)
