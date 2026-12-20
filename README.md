# Analyse SAST avec Jenkins et SonarQube

**Karim El Ouahabi** · `SonarQubePipeLine-ElOuahabiKarim`

[Rapport](rapport.md) · [Pipeline Jenkins](Jenkinsfile) · [Docker Compose](compose.yaml) · [Cas pédagogiques](src/main/java/ma/tp/AtelierSast.java)

Le projet reprend la calculatrice Java et ajoute un atelier de revue de code. Les méthodes fragiles servent uniquement à l’analyse statique. Aucune application web ni base de données métier ne démarre pendant les tests.

## Exécution locale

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
