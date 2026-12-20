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

## Résultats du build Jenkins n° 1

Le 20 décembre 2026, Jenkins a analysé la révision [00f82c6](https://github.com/KarimElOuahabi/TPPipeLine-ElOuahabiKarim/commit/00f82c68667a4d0193810796113cb1d7231ec694) en **1 min 29 s**. Les quatre tests JUnit sont passés sans erreur ni test ignoré. Jenkins a archivé `calculator-1.0.0.jar`.

SonarQube Community Build 26.12.0.136340 a compté 51 lignes de code et signalé **une vulnérabilité et deux bugs** dans [AtelierSast.java](src/main/java/ma/tp/AtelierSast.java).

| Ligne | Règle | Type et gravité | Observation du scanner |
| --- | --- | --- | --- |
| 17 | `java:S2077` | Vulnérabilité majeure | La requête SQL dépend directement du nom fourni. La version paramétrée sépare la valeur de la requête. |
| 38 | `java:S2119` | Bug critique | Le générateur `Random` est recréé à chaque appel. La règle recommande de réutiliser une instance. |
| 42 | `java:S4973` | Bug majeur | L’opérateur `==` compare les références au lieu du contenu des chaînes. |

## Interprétation et conclusion

La console Jenkins affiche **QUALITY GATE STATUS: PASSED**. Pour cette première analyse, l’API renvoie le statut `OK` et une liste de conditions vide. Le résultat valide l’exécution du pipeline, mais les trois problèmes restent ouverts. Aucun point sensible de sécurité (*Security Hotspot*) n’a été recensé.

Le rendu HTML de la ligne 29 reste un risque identifié par revue manuelle. Le scanner ne l’a pas signalé. Le projet ne relie cette méthode à aucune réponse HTTP. Les tests vérifient l’encodage du texte et la comparaison correcte des chaînes, sans démontrer la sécurité de toutes les méthodes.

Avant une livraison réelle, la priorité serait de supprimer la requête concaténée, de corriger les deux bugs et de relancer l’analyse. Les exemples fragiles sont conservés ici pour permettre de reproduire le TP.

[Captures Jenkins et procédure](README.md) · [Extrait JSON de l’API SonarQube](resultats-sonarqube.json)
