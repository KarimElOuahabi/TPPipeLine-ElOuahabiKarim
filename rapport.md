[![Ouvrir la branche sur GitHub](captures/branche.svg)](https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim/tree/SonarQubePipeLine-ElOuahabiKarim)

# Rapport de TP — Intégration SonarQube

**Karim El Ouahabi** · 20 décembre 2026

## Objectif et périmètre

Intégrer une analyse statique de sécurité (SAST) au build Maven afin de repérer les pratiques à corriger avant livraison. Le projet contient des exemples isolés dans `AtelierSast.java`. Ils ne sont reliés à aucun service en production.

## Cas introduits volontairement

| Cas étudié | Risque | Correction proposée |
| --- | --- | --- |
| Requête SQL construite par concaténation | Une entrée non maîtrisée peut modifier la requête. | Séparer les données du SQL avec `PreparedStatement` et `setString`. |
| Nom inséré directement dans un paragraphe HTML | Le navigateur pourrait interpréter la saisie comme du balisage, avec un risque de XSS. | Encoder le texte pour le contexte HTML avant affichage. |
| Code produit avec `Random` | Un code prévisible serait inadapté à une fonction de sécurité. | Employer `SecureRandom` pour un code de sécurité. |
| Comparaison de chaînes avec `==` | Deux chaînes de contenu égal peuvent être jugées différentes. | Employer `Objects.equals`. |

## Méthode

Jenkins récupère la branche, lance `mvn clean verify`, publie les rapports JUnit et archive le JAR. Le scanner Maven transmet ensuite l’analyse à SonarQube dans Docker. Jenkins injecte le jeton via la variable `SONAR_TOKEN` uniquement pendant cette étape. La Quality Gate décide du résultat de l’étape selon les critères configurés.

## Vérification locale

La compilation Maven a produit `calculator-1.0.0.jar`. Les deux tests de calcul et les deux tests de l’atelier sont passés, sans erreur ni test ignoré. Ces résultats vérifient les fonctions testées. Les cas du tableau sont des observations manuelles à confronter aux résultats du scanner.

[Voir la procédure de reproduction](README.md)
