# spring-boot-devops — Backend AppGestionDesProjets

Projet Spring Boot (Java 17+, Spring Boot 4.1) de gestion des entreprises, équipes et projets.
Oussema Mhamdi — 2SDE1 — ESPRIT, module DevOps.

## Contenu
| Fichier | Rôle |
|---|---|
| `src/` | Code source et tests (les tests utilisent H2 en mémoire) |
| `pom.xml` | Build Maven |
| `Dockerfile` | Image `backend-app` (JRE 21 Alpine, port 8089) |
| `Jenkinsfile` | Pipeline CD (Atelier 4) |

## Pipeline CD (Jenkinsfile)
Git → Jenkins → Build & Test Maven → Docker Build (`backend-app:latest`) → Docker Push (registre privé `localhost:5001` (registry:2 + htpasswd), identifiants Jenkins `registry-prive`) → Déploiement MySQL (conteneur `mysql`) → Déploiement `backend-app` → Vérification (`docker ps`, `docker logs backend-app`).

## Lancement manuel
```bash
mvn clean package
docker build -t backend-app:latest .
docker network create devops-net
docker run -d --name mysql --network devops-net -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=gestion_projets_db mysql:8.0
docker run -d --name backend-app --network devops-net -p 8089:8089 \
  -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/gestion_projets_db?createDatabaseIfNotExist=true" \
  -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD=root backend-app:latest
curl http://localhost:8089/entreprise/all
```
