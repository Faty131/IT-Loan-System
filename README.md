# 🖥️ IT-Loan System

## 🎯 Système de Gestion des Prêts de Matériel Informatique

IT-Loan System est une application de gestion des prêts de matériel informatique, conçue selon une architecture microservices.
Elle permet de centraliser et d’automatiser la gestion du parc informatique, des emprunteurs et des opérations de prêt.

### Fonctionnalités principales

✅ Gestion complète du matériel (création, consultation, modification, suppression)

✅ Gestion des emprunteurs

✅ Système de prêt avec suivi des retours

✅ Détection automatique des retards

✅ Historique détaillé des prêts

✅ Architecture microservices basée sur Spring Cloud

✅ Eureka Discovery Server pour la découverte des services

✅ API Gateway pour la centralisation des requêtes

✅ Conteneurisation avec Docker


## Cloner le projet

```bash
git clone https://github.com/Chaaamah/IT-Loan-System.git
cd IT-Loan-System
```

## 🚀 Lancement

### Option 1: Avec Docker Compose (Recommandé)

```bash
# Construire et démarrer tous les services
docker-compose up --build

# En mode détaché
docker-compose up -d

# Arrêter tous les services
docker-compose down

# Arrêter et supprimer les volumes
docker-compose down -v
```

## 📚 Documentation API

### Via API Gateway (Port 8762)

Toutes les requêtes passent par l'API Gateway:

#### Matériel

```http
GET    http://localhost:8762/api/materiel           # Liste tous les matériels
GET    http://localhost:8762/api/materiel/{id}      # Détails d'un matériel
POST   http://localhost:8762/api/materiel           # Créer un matériel
PUT    http://localhost:8762/api/materiel/{id}      # Modifier un matériel
DELETE http://localhost:8762/api/materiel/{id}      # Supprimer un matériel
GET    http://localhost:8762/api/materiel/etat/{etat}  # Filtrer par état
```

#### Emprunteurs

```http
GET    http://localhost:8762/api/emprunteurs        # Liste tous les emprunteurs
GET    http://localhost:8762/api/emprunteurs/{id}   # Détails d'un emprunteur
POST   http://localhost:8762/api/emprunteurs        # Créer un emprunteur
PUT    http://localhost:8762/api/emprunteurs/{id}   # Modifier un emprunteur
DELETE http://localhost:8762/api/emprunteurs/{id}   # Supprimer un emprunteur
```

#### Prêts

```http
GET    http://localhost:8762/api/prets              # Liste tous les prêts
GET    http://localhost:8762/api/prets/{id}         # Détails d'un prêt
POST   http://localhost:8762/api/prets              # Créer un prêt
GET    http://localhost:8762/api/prets/emprunteur/{id}  # Prêts d'un emprunteur
```

## 📸 Screenshots

### Ajouter un materiel
![Creation de materiel](./screenshots/creer%20un%20materiel.png)
*Ajout d'un materiel*

### Tous les materiels
![Affichage de tous les materiels](./screenshots/Tous%20les%20materiels.png)
*Affichage de tous les materiels disponibles*

### Détails d'un emprunteur
![Détails d'un emprunteur](./screenshots/Détails%20d'un%20emprunteur.png)
*Détails d'un emprunteur*

### Supprimer un emprunteur
![Supprimer un emprunteur](./screenshots/Supprimer%20un%20emprunteur.png)
*Supprimer un emprunteur*

### Ajout des prêts
![Ajout des prêts](./screenshots/Ajout%20des%20prêts.png)
*Ajout des prêts*

### Prêts d'un emprunteur
![Prêts d'un emprunteur](./screenshots/Prêts%20d'un%20emprunteur.png)
*Prêts d'un emprunteur*
