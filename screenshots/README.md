# 📸 Guide pour les Screenshots

Ce dossier contient les captures d'écran du projet IT-Loan System.

## Screenshots à ajouter

### 1. Eureka Dashboard (`eureka-dashboard.png`)
- **URL**: http://localhost:8761
- **Capture**: La page principale d'Eureka montrant tous les services enregistrés
- **Services visibles**:
  - MSMATERIEL
  - MSEMPLOYE
  - MSPRETS
  - API-GATEWAY

### 2. API Gateway Routes (`api-gateway.png`)
- **Type**: Capture du fichier application.properties de l'API Gateway
- **Ou**: Capture des logs montrant les routes configurées

### 3. Gestion du Matériel (`materiel-list.png`)
**Option 1 - Postman/Thunder Client:**
- Request: `GET http://localhost:8762/api/materiel`
- Response: Liste JSON des matériels

**Option 2 - Swagger/OpenAPI (si configuré):**
- Documentation Swagger UI

**Contenu suggéré:**
```json
[
  {
    "id": 1,
    "typeMateriel": "ORDINATEUR",
    "marque": "Dell",
    "modele": "Latitude 5420",
    "numeroSerie": "DL2024001",
    "etatMateriel": "DISPONIBLE",
    "localisation": "Salle 101"
  },
  {
    "id": 2,
    "typeMateriel": "PROJECTEUR",
    "marque": "Epson",
    "modele": "EB-2250U",
    "numeroSerie": "EP2024002",
    "etatMateriel": "EMPRUNTE",
    "localisation": "Salle 205"
  }
]
```

### 4. Gestion des Emprunteurs (`emprunteurs-list.png`)
- Request: `GET http://localhost:8762/api/emprunteurs`
- Response: Liste JSON des emprunteurs

### 5. Gestion des Prêts (`prets-management.png`)
**Créer un prêt:**
- Request: `POST http://localhost:8762/api/prets`
- Body:
```json
{
  "emprunteurId": 1,
  "materielId": 1,
  "dateRetourPrevue": "2025-01-15"
}
```

**Liste des prêts:**
- Request: `GET http://localhost:8762/api/prets`

### 6. Docker Containers (`docker-containers.png`)
**Commandes pour la capture:**

```bash
# Liste des containers en cours d'exécution
docker ps

# Ou avec docker-compose
docker-compose ps
```

**Capture attendue:**
- mysql-itloan (port 3306)
- eureka-server (port 8761)
- api-gateway (port 8762)
- ms-materiel (port 8081)
- ms-employe (port 8082)
- ms-prets (port 8083)

### 7. Logs des Services (`service-logs.png`) - Optionnel
```bash
# Voir les logs d'un service
docker-compose logs ms-materiel
```

### 8. Base de données MySQL (`mysql-databases.png`) - Optionnel
**Via MySQL Workbench ou ligne de commande:**
```bash
docker exec -it mysql-itloan mysql -u root -proot123

mysql> SHOW DATABASES;
mysql> USE materieldb;
mysql> SHOW TABLES;
mysql> SELECT * FROM material;
```

## Comment prendre les screenshots

### Outils recommandés:

#### Windows:
- **Outil Capture d'écran** (Win + Shift + S)
- **Snipping Tool**
- **ShareX** (gratuit, open source)
- **Lightshot**

#### macOS:
- **Cmd + Shift + 4** (sélection)
- **Cmd + Shift + 3** (écran complet)

#### Linux:
- **Flameshot** (recommandé)
- **Shutter**
- **GNOME Screenshot**

### Pour les requêtes API:

1. **Postman**
   - Télécharger: https://www.postman.com/downloads/
   - Faire les requêtes
   - Capturer l'écran avec la requête et la réponse

2. **Thunder Client** (VS Code Extension)
   - Installer l'extension dans VS Code
   - Faire les requêtes directement dans l'éditeur
   - Capturer l'écran

3. **curl + Navigateur**
   - Utiliser curl pour faire des requêtes
   - Formatter le JSON avec un outil en ligne
   - Capturer le résultat

## Bonnes pratiques pour les screenshots

1. ✅ Résolution claire (minimum 1280x720)
2. ✅ Cacher les informations sensibles (mots de passe, tokens)
3. ✅ Inclure l'URL/endpoint dans la capture
4. ✅ Montrer à la fois la requête et la réponse
5. ✅ Format PNG (meilleure qualité que JPG pour les captures d'écran)
6. ✅ Nommage cohérent des fichiers

## Exemple de workflow pour capturer toutes les images:

```bash
# 1. Démarrer tous les services
docker-compose up -d

# 2. Attendre que tous les services soient prêts (environ 2 minutes)
sleep 120

# 3. Vérifier Eureka
# Ouvrir http://localhost:8761 et capturer

# 4. Tester les endpoints avec Postman
# Importer la collection et faire les requêtes

# 5. Capturer les containers Docker
docker ps

# 6. Arrêter les services
docker-compose down
```

## Checklist des screenshots

- [ ] eureka-dashboard.png
- [ ] api-gateway.png
- [ ] materiel-list.png
- [ ] emprunteurs-list.png
- [ ] prets-management.png
- [ ] docker-containers.png
- [ ] service-logs.png (optionnel)
- [ ] mysql-databases.png (optionnel)

Une fois toutes les captures faites, mettez-les dans ce dossier et le README principal les affichera automatiquement!
