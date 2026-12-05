# TP : Jenkins Pipeline

**Étudiant :** Karim El Ouahabi  
**Date :** 5 décembre 2026

Application Java de calcul avec Maven et tests JUnit. Jenkins est exécuté dans Docker et accessible localement sur le port 8083.

## Exécution locale

```bash
mvn clean verify
```

## Configuration

Maven : `Maven3`. Le fichier `Jenkinsfile` se trouve à la racine du dépôt. Le job Pipeline utilise Git comme SCM et cible `*/main`.
Le webhook GitHub utilise le chemin `/github-webhook/` via ngrok.

## Captures d’exécution

### Conteneur Jenkins existant dans Docker Desktop (avant démarrage).

![docker](captures/docker.png)

### Plugins GitHub installés et activés.

![plugins](captures/plugins.png)

### Deux requêtes POST reçues avec une réponse HTTP 200 ; l’écran ne distingue pas les dépôts.

![ngrok](captures/ngrok.png)

### Premier build réussi : toutes les étapes sont vertes.

![pipeline-initial](captures/pipeline-initial.png)

### Console du build #1 : Finished: SUCCESS.

![console](captures/console.png)

### Build #2 en cours de compilation.

![build-2](captures/build-2.png)

### Deux builds réussis, résultats des tests et fichier JAR archivé.

![pipeline](captures/pipeline.png)

### Livraison initiale de type ping réussie sur GitHub.

![webhook](captures/webhook.png)

[Consulter le rapport](rapport.md).
