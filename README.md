# Workout API

API REST en Java 17 et Spring Boot pour gérer des entraînements.
Le module Equipment permet de créer, consulter, modifier et supprimer
des équipements. Il utilise une base H2 en mémoire pour les essais locaux.

## Lancer l’API

Depuis le dossier qui contient `pom.xml`, avec PowerShell :

```powershell
.\mvnw.cmd spring-boot:run
```

## Essayer la liste des équipements

```powershell
Invoke-RestMethod http://localhost:8080/api/equipments
```

## Exécuter les tests

```powershell
.\mvnw.cmd clean test
```

La suite comprend six tests du contrôleur Equipment avec MockMvc
et un test de démarrage du contexte Spring.