# Migration de MinIO vers Stockage Local

## Changements effectués

### 1. Suppression de MinIO
- **Dépendance supprimée** : `io.minio:minio:8.5.7` commentée dans `build.gradle`
- **Raison** : Simplification de l'architecture en utilisant un stockage de fichiers local

### 2. Nouveau service de stockage local
**Fichier créé** : `src/main/java/com/nitch_corp/paiya/Shared/storage/LocalFileStorageService.java`

#### Fonctionnalités :
- Upload de fichiers uniques et multiples
- Stockage à partir de bytes (pour les QR codes)
- Téléchargement de fichiers
- Suppression de fichiers
- Extraction de métadonnées
- Gestion des URLs de fichiers

#### Structure des dossiers :
```
uploads/
  ├── images/      # Images des événements
  └── qrcodes/     # QR codes générés pour les tickets
```

### 3. Contrôleur de fichiers
**Fichier créé** : `src/main/java/com/nitch_corp/paiya/Shared/storage/FileStorageController.java`

#### Endpoints :
- `GET /api/files/qrcodes/{fileName}` - Récupérer un QR code
- `GET /api/files/images/{fileName}` - Récupérer une image

### 4. Fichiers modifiés

#### Services :
- `QrCodeServiceImpl.java` - Utilise maintenant `LocalFileStorageService`
- `EventsServiceImpl.java` - Utilise maintenant `LocalFileStorageService`

#### Contrôleurs :
- `QrCodeTestController.java` - Mis à jour pour utiliser le stockage local

#### Configuration :
- `application.yaml` - Ajout de la configuration `file.upload-dir: uploads`
- `.gitignore` - Ajout du dossier `uploads/` pour ne pas versionner les fichiers uploadés

### 5. Configuration

Dans `application.yaml` :
```yaml
file:
  upload-dir: uploads
```

### 6. Format des URLs

**Ancien format (MinIO)** :
```
http://minio-server:9000/bucket/filename.png
```

**Nouveau format (Stockage local)** :
```
http://localhost:9081/api/files/qrcodes/filename.png
http://localhost:9081/api/files/images/filename.jpg
```

## Avantages

1. **Simplicité** : Plus besoin de gérer un serveur MinIO séparé
2. **Développement** : Plus facile à mettre en place localement
3. **Déploiement** : Moins de dépendances externes
4. **Coût** : Pas de frais d'infrastructure MinIO

## Notes importantes

### Pour le développement :
- Les fichiers sont stockés dans le dossier `uploads/` à la racine du projet
- Ce dossier est exclu du contrôle de version (.gitignore)
- Les QR codes sont accessibles via l'API REST

### Pour la production :
- Considérer l'utilisation d'un volume persistant Docker pour le dossier `uploads/`
- Mettre en place une stratégie de sauvegarde pour les fichiers
- Éventuellement utiliser un CDN ou un stockage objet (S3, etc.) si nécessaire

## Migration des données existantes

Si vous aviez des fichiers dans MinIO :
1. Télécharger tous les fichiers depuis MinIO
2. Les placer dans les dossiers appropriés (`uploads/images/` ou `uploads/qrcodes/`)
3. Mettre à jour les URLs dans la base de données si nécessaire

## Tests

Les endpoints de test sont disponibles dans :
- `QrCodeTestController` : `/api/test/qrcode/*`

Exemples :
```bash
# Générer un QR code de test
POST http://localhost:9081/api/test/qrcode/generate

# Afficher un QR code
GET http://localhost:9081/api/test/qrcode/display/{fileName}

# Récupérer via le contrôleur de fichiers
GET http://localhost:9081/api/files/qrcodes/{fileName}
```

## Compatibilité

Les méthodes suivantes ont été conservées pour compatibilité :
- `uploadToMinio()` dans QrCodeServiceImpl (appelle maintenant uploadToLocalStorage)
- `generateMinioFileName()` (le nom reste inchangé pour ne pas casser l'API)
- `extractFileNameFromUrl()` (adapté pour le nouveau format d'URL)

Date de migration : 7 janvier 2026

