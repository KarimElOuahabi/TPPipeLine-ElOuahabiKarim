# TP : Jenkins Pipeline

Étudiant : Nom Prénom (à remplacer)

Application Java de calcul avec Maven et deux tests JUnit. Jenkins exécute Checkout, Compile, Test et Package. Le job Pipeline utilise la branche main.

## Exécution locale

```bash
mvn clean verify
```

## Configuration Jenkins

Configurer Maven sous le nom `Maven3` dans Manage Jenkins > Tools. Le Jenkinsfile est à la racine. Créer un Pipeline script from SCM avec Git et */main.

## Captures réelles à ajouter après exécution

<!-- Décommenter les liens après ajout des images. -->
<!-- ![Pipeline](captures/pipeline.png) -->
<!-- ![Console](captures/console.png) -->
<!-- ![Webhook](captures/webhook.png) -->

Le rapport est disponible dans `rapport.md`.
