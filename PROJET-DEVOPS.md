# Projet DevOps — Oussema Mhamdi — 2SDE1 (ESPRIT)

Branche `projet` du dépôt `2SDE1-mhamdi` : elle part du code d'origine de l'enseignante (commit `840c2ff`).
Les ateliers 3, 4 et 6 se trouvent sur la branche `main`.

## Corrections techniques minimales (indispensables au fonctionnement)
1. Suppression du dossier en double `backend/backend` (contenu identique à `backend/`).
2. Backend sur le port **8089**, car le port 8080 est déjà pris par Jenkins. Les URLs du frontend (`services/*.ts`) sont adaptées.
3. Tests sur une base **H2 en mémoire** (`src/test/resources/application.properties` et dépendance `h2` en scope test). Sans cela, le test `contextLoads` échoue dans Jenkins faute de MySQL.

Aucune correction issue de SonarQube n'est appliquée : l'analyse reflète le code d'origine.

## Chaîne CI/CD (Jenkinsfile)
Checkout Git → `mvn clean compile` → `mvn test` → analyse SonarQube → Quality Gate (informatif) → `mvn install` →
`docker build` → `docker push` (registre privé `localhost:5001`) → `docker compose up -d` → vérification.

Images (le nom est en minuscules, car Docker l'impose) :
- `oussemamhamdi-2sde1-gestionprojets` (backend Spring Boot)
- `oussemamhamdi-2sde1-gestionprojets-frontend` (Angular servi par Nginx)

## Supervision (dossier `monitoring/`)
```bash
cd monitoring && docker compose up -d
```

| Outil | URL |
|---|---|
| Grafana | http://localhost:3000 |
| Prometheus | http://localhost:9090 |
| cAdvisor | http://localhost:8085 |

Prometheus collecte les métriques de Jenkins (plugin Prometheus), de la VM (node-exporter) et des conteneurs (cAdvisor).
Grafana charge automatiquement la source de données et 3 tableaux de bord : Jenkins, Node Exporter Full et cAdvisor.
