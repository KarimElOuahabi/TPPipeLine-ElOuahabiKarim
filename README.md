# Analyse SAST avec Jenkins et SonarQube

**Karim El Ouahabi** · `SonarQubePipeLine-ElOuahabiKarim`

[Rapport](rapport.md) · [Pipeline Jenkins](Jenkinsfile) · [Docker Compose](compose.yaml) · [Cas pédagogiques](src/main/java/ma/tp/AtelierSast.java)

Le projet reprend la calculatrice Java et ajoute un atelier de revue de code. Les méthodes fragiles servent uniquement à l’analyse statique. Aucune application web ni base de données métier ne démarre pendant les tests.

## Résultats et captures du build n° 1

**Jenkins a terminé en 1 min 29 s.** SonarQube a signalé une vulnérabilité SQL et deux bugs. La Quality Gate est passée avec une liste de conditions vide pour cette analyse. Le [rapport](rapport.md) explique les trois alertes et distingue le risque XSS relevé manuellement.

[Consulter les résultats extraits de l’API SonarQube](resultats-sonarqube.json) · [Révision analysée](https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim/commit/00f82c68667a4d0193810796113cb1d7231ec694)

### Analyse statique

La console montre la révision Git, l’envoi du rapport et la réponse de SonarQube. L’adresse en `127.0.0.1` correspond à la machine de démonstration.

![SonarScanner et Quality Gate dans Jenkins](captures/sonarqube.jpg)

### Compilation et archivage

Jenkins identifie la branche et conserve le fichier `calculator-1.0.0.jar`.

![Synthèse du build Jenkins et JAR archivé](captures/jenkins.jpg)

### Tests unitaires

Les quatre tests du paquet `ma.tp` ont réussi. Aucun test n’a été ignoré.

![Bilan JUnit des quatre tests](captures/tests.jpg)

## Exécution locale

Pour cette exécution, Docker Desktop a lancé l’image officielle `sonarqube:community` avec le port hôte 19000 relié au port 9000 du conteneur. Le fichier Compose fourni permet de reproduire cette configuration en limitant l’accès à la machine locale. Utiliser une seule instance à la fois sur ce port.

Prérequis sur la même machine que l’agent Jenkins : Docker, Git, JDK 21 et Maven 3.

```sh
docker compose up -d
docker compose ps
mvn -B clean verify
```

Ouvrir [SonarQube](http://127.0.0.1:19000), terminer la première connexion et créer le projet local `SonarQubePipeLine-ElOuahabiKarim`. Générer un jeton d’analyse limité à ce projet.

## Configuration Jenkins

1. Installer les extensions Pipeline, Git, JUnit et Credentials Binding. Déclarer Maven sous le nom `Maven3`.
2. Enregistrer le jeton comme **Secret text** sous l’identifiant `sonar-tp-token` dans le magasin d’identifiants du job de confiance.
3. Créer un job **Pipeline script from SCM** avec Git et le dépôt `https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim.git`. Choisir `*/SonarQubePipeLine-ElOuahabiKarim` et le chemin `Jenkinsfile`.
4. Lancer le build. L’agent doit pouvoir joindre le port 19000 de la machine hôte. Pour un agent distant ou conteneurisé, adapter `SONAR_HOST_URL`.
5. Consulter les résultats JUnit et le JAR dans Jenkins, puis **Issues** et **Security Hotspots** dans SonarQube. Le scanner attend la décision de la Quality Gate pendant cinq minutes au maximum. Une décision négative fait échouer le pipeline.

Après le TP, `docker compose down` arrête les services lancés avec Compose en conservant les volumes.
