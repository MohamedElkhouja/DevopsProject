# DevopsProject

Pipeline CI/CD Jenkins d'une application Spring Boot conteneurisée.

## Pipeline
Git → Build & Test Maven → Docker Build → Docker Push → Déploiement MySQL → Déploiement backend-app → Vérification

## Prérequis
- Jenkins sous Linux avec accès à Docker
- Outils Jenkins : `M2_HOME` et `JAVA_HOME`
- Registre Docker privé sur `localhost:5000`
- Credentials Jenkins : `docker-registry-credentials` et `mysql-root-password`

## Vérification
- `docker ps`
- `docker logs backend-app`
- Application : http://localhost:8081
- Test MySQL : http://localhost:8081/db
