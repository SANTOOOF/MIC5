# Démarrage du projet avec Docker

Ce dossier contient:
- Frontend Flutter Web: `opttrajflutter` (servi via Nginx)
- Backend Spring Boot: `OptTrajMS` (Java 17)
- Base de données: MySQL 8
- Un `docker-compose.yml` à la racine pour tout lancer ensemble

## Prérequis
- Docker Desktop installé (Windows)
- Docker Compose v2 (`docker compose`)

## Lancement complet (Frontend + Backend + DB)
Depuis la racine `MIC5`:

```powershell
# Construire et démarrer tous les services
docker compose up -d --build

# Voir les logs (optionnel)
docker compose logs -f

# Arrêter
docker compose down
```

- Frontend disponible sur: http://localhost:8081
- Backend API sur: http://localhost:8080
- MySQL sur: localhost:3306 (user: root, pass: rootpassword)

Le frontend proxy les appels `/api/` vers le backend (service `backend`). Dans votre code Flutter, appelez l'API avec des URLs relatives comme `/api/...`.

## Lancer uniquement un service
```powershell
# Exemple: seulement le backend et la DB
docker compose up -d --build db backend

# Exemple: seulement le frontend (nécessite le backend)
docker compose up -d --build backend frontend
```

## Détails des images
### Backend (Spring Boot)
- Dockerfile: `OptTrajMS/Dockerfile`
- Port exposé: 8080
- Variables d'environnement (déjà définies dans docker-compose):
  - `SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/opttrajms?useSSL=false&serverTimezone=UTC`
  - `SPRING_DATASOURCE_USERNAME=root`
  - `SPRING_DATASOURCE_PASSWORD=rootpassword`
  - `JAVA_OPTS=-Xms256m -Xmx512m`

### Frontend (Flutter Web)
- Dockerfile: `opttrajflutter/Dockerfile`
- Build: `flutter build web --release`
- Nginx sert le build, port 80 dans le conteneur, mappé sur `8081` en local
- Nginx config: `opttrajflutter/nginx.conf` (SPA + proxy `/api/` vers backend)

## Commandes utiles Docker
```powershell
# Lister conteneurs
docker ps

# Rebuild frontend uniquement
docker compose build frontend

# Rebuild backend uniquement
docker compose build backend

# Nettoyer (arrêt + suppression volumes)
docker compose down -v
```

## Développement local (optionnel)
- Backend seul (depuis `OptTrajMS/`):
  ```powershell
  docker compose up -d --build
  ```
  Cela lancera la DB MySQL et l'app backend (ports 3306 et 8080).

- Frontend seul (sans Docker): vous pouvez lancer `flutter run -d chrome` en local si Flutter SDK est installé. Ajustez les URLs d'API si vous n'utilisez pas le proxy Nginx.

## Notes
- Si vous changez les ports, pensez à mettre à jour `docker-compose.yml` et les appels API du frontend.
- Les données MySQL sont persistées dans le volume `db_data`.
