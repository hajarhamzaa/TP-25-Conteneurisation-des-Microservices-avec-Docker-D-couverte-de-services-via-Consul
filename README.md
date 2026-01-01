# TP 25 : Conteneurisation des Microservices avec Docker + Découverte de services via Consul

## Architecture

Ce projet implémente une architecture microservices complète avec :

- **Client Service** (Port 8088) : Gestion des clients
- **Voiture Service** (Port 8089) : Gestion des voitures  
- **Gateway Service** (Port 8888) : Passerelle API
- **MySQL** (Port 3306) : Base de données
- **Consul** (Port 8500) : Découverte de services
- **phpMyAdmin** (Port 8081) : Interface d'administration DB

## Prérequis

- Docker installé
- Docker Compose disponible
- Ports disponibles : 8500, 3306, 8081, 8888, 8088, 8089

## Démarrage

```bash
docker compose up -d --build
```

## Vérifications

### Consul UI
http://localhost:8500/ → Services

### phpMyAdmin  
http://localhost:8081/
- Host: mysql
- User: root
- Password: root

### Services
- Gateway: http://localhost:8888/
- Client: http://localhost:8088/clients
- Voiture: http://localhost:8089/voitures

## Commandes utiles

```bash
# Vérifier l'état
docker compose ps

# Logs
docker compose logs -f consul
docker compose logs -f client-service

# Redémarrer un service
docker compose restart client-service

# Arrêter tout
docker compose down
```

## API Endpoints

### Client Service
- GET `/clients` - Liste tous les clients
- GET `/clients/{id}` - Client par ID
- POST `/clients` - Créer un client
- PUT `/clients/{id}` - Modifier un client
- DELETE `/clients/{id}` - Supprimer un client

### Voiture Service  
- GET `/voitures` - Liste toutes les voitures
- GET `/voitures/{id}` - Voiture par ID
- GET `/voitures/client/{clientId}` - Voitures d'un client
- POST `/voitures` - Créer une voiture
- PUT `/voitures/{id}` - Modifier une voiture
- DELETE `/voitures/{id}` - Supprimer une voiture

### Gateway
- GET `/api/clients/**` → Client Service
- GET `/api/voitures/**` → Voiture Service
