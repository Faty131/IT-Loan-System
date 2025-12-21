# 🖥️ IT-Loan System - Système de Gestion de Prêts de Matériel Informatique

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen?style=for-the-badge&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED?style=for-the-badge&logo=docker)
![Microservices](https://img.shields.io/badge/Architecture-Microservices-blueviolet?style=for-the-badge)

- [Vue d'ensemble](#-vue-densemble)
- [Architecture](#-architecture)
- [Technologies utilisées](#-technologies-utilisées)
- [Prérequis](#-prérequis)
- [Installation](#-installation)
- [Configuration](#-configuration)
- [Lancement](#-lancement)
- [Documentation API](#-documentation-api)
- [Screenshots](#-screenshots)
- [Structure du projet](#-structure-du-projet)
- [Contributeurs](#-contributeurs)

## 🎯 Vue d'ensemble

IT-Loan System est une application de gestion de prêts de matériel informatique basée sur une architecture microservices. Le système permet de gérer:

- 📦 Le parc informatique (PC, projecteurs, imprimantes, etc.)
- 👥 Les emprunteurs (employés et étudiants)
- 📋 Les prêts avec gestion des retours et pénalités

### Fonctionnalités principales

- ✅ Gestion complète du matériel (CRUD)
- ✅ Gestion des emprunteurs
- ✅ Système de prêt avec suivi des retours
- ✅ Détection automatique des retards
- ✅ Historique des prêts
- ✅ Architecture microservices avec Eureka Discovery
- ✅ API Gateway centralisée
- ✅ Conteneurisation Docker

## 🏗️ Architecture

Le système est composé de 5 microservices interconnectés:

```
┌─────────────────────────────────────────────────────────────┐
│                         Client                              │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                   API Gateway (8762)                        │
│              Route vers les microservices                   │
└────────────────────────┬────────────────────────────────────┘
                         │
         ┌───────────────┼───────────────┐
         ▼               ▼               ▼
┌────────────────┐ ┌────────────┐ ┌──────────────┐
│  msMateriel    │ │ msEmploye  │ │   msPrets    │
│   (8081)       │ │  (8082)    │ │   (8083)     │
└────────┬───────┘ └─────┬──────┘ └──────┬───────┘
         │               │                │
         └───────────────┼────────────────┘
                         ▼
                 ┌───────────────┐
                 │  MySQL (3306) │
                 │  - materieldb │
                 │  - employedb  │
                 │  - pretsdb    │
                 └───────────────┘

         ┌─────────────────────┐
         │  Eureka Server      │
         │     (8761)          │
         │  Service Discovery  │
         └─────────────────────┘
```

### Microservices

| Service | Port | Base de données | Description |
|---------|------|-----------------|-------------|
| **Eureka Server** | 8761 | - | Service de découverte et registre des microservices |
| **API Gateway** | 8762 | - | Point d'entrée unique, routage des requêtes |
| **msMateriel** | 8081 | materieldb | Gestion du parc informatique |
| **msEmploye** | 8082 | employedb | Gestion des emprunteurs |
| **msPrets** | 8083 | pretsdb | Gestion des prêts et retours |

## 🛠️ Technologies utilisées

### Backend
- **Java 17** - Langage de programmation
- **Spring Boot 3.3.5** - Framework principal
- **Spring Cloud 2023.0.3** - Microservices
  - Spring Cloud Netflix Eureka - Service Discovery
  - Spring Cloud Gateway - API Gateway
- **Spring Data JPA** - Couche de persistance
- **MySQL 8.0** - Base de données relationnelle

### Outils & Librairies
- **Lombok** - Réduction du code boilerplate
- **MapStruct 1.6.3** - Mapping objet-objet
- **Maven** - Gestion des dépendances
- **Docker & Docker Compose** - Conteneurisation

### Vérification des installations

```bash
java -version    # Devrait afficher Java 17
mvn -version     # Devrait afficher Maven 3.8+
docker --version # Devrait afficher Docker
```

## 📥 Installation

### 1. Cloner le projet

```bash
git clone https://github.com/Chaaamah/IT-Loan-System.git
cd IT-Loan-System
```

### 2. Configuration de la base de données


#### Docker

Les bases de données seront créées automatiquement avec Docker Compose.

## ⚙️ Configuration

### Configuration des microservices

Les fichiers `application.properties` sont déjà configurés. Vérifiez les paramètres si nécessaire:

#### msMateriel (8081)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/materieldb
spring.datasource.username=root
spring.datasource.password=
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

#### msEmploye (8082)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employedb
spring.datasource.username=root
spring.datasource.password=
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

#### msPrets (8083)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pretsdb
spring.datasource.username=root
spring.datasource.password=
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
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

#### 3. Microservices (en parallèle)

Terminal 1 - msMateriel:
```bash
cd msMateriel
mvn clean install
mvn spring-boot:run
```

Terminal 2 - msEmploye:
```bash
cd msEmploye
mvn clean install
mvn spring-boot:run
```

Terminal 3 - msPrets:
```bash
cd msPrets
mvn clean install
mvn spring-boot:run
```

### Vérification du démarrage

1. **Eureka Dashboard**: http://localhost:8761
   - Vous devriez voir les 3 microservices enregistrés

2. **API Gateway**: http://localhost:8762
   - Point d'entrée pour toutes les requêtes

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

### Enums

#### EtatMateriel
- `DISPONIBLE` - Matériel disponible pour le prêt
- `EMPRUNTE` - Matériel actuellement prêté
- `EN_PANNE` - Matériel en panne
- `EN_MAINTENANCE` - Matériel en maintenance

#### StatutPret
- `EN_COURS` - Prêt en cours
- `RETOURNE` - Matériel retourné
- `EN_RETARD` - Retour en retard

## 📸 Screenshots

### Eureka Dashboard
![Eureka Dashboard](./screenshots/Eureka.png)
*Tous les microservices enregistrés dans Eureka*

### API Gateway Routes
![API Gateway](./screenshots/apiGateway.png)
*Configuration des routes de l'API Gateway*

### Gestion du Matériel
![Matériel List](./screenshots/GetMaterial.png)
*Liste des matériels disponibles*

### Gestion des Prêts
![Prêts](./screenshots/AddPret.png)
*Ajout des prêts*

### Architecture Docker
![Docker Containers](./screenshots/docker-container.png)
*Containers Docker en cours d'exécution*