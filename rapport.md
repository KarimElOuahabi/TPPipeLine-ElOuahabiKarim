# Rapport — Jenkins Pipeline

**Étudiant :** Nom Prénom (à remplacer)

## Objectif
Mettre en œuvre une chaîne d'intégration continue avec Jenkins, Docker, GitHub et Maven.

## Réalisation prévue
L'application Java propose deux opérations arithmétiques validées par des tests JUnit. Le Jenkinsfile récupère le code source, compile le projet, exécute les tests et génère un fichier JAR archivé par Jenkins. Le job Pipeline cible la branche main. Un webhook GitHub transmis par ngrok permet de notifier Jenkins lors d'un push.

## Résultats à compléter après exécution
- Statut du build : [à compléter]
- Nombre de tests réussis : [à compléter]
- Livraison webhook : [à compléter]
- Captures : voir README.md.

## Conclusion
Ce TP illustre l'automatisation de la compilation et des tests avec une configuration versionnée. La validation finale dépend des résultats observés dans Jenkins.
