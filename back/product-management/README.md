# Product Management API

API REST pour la gestion de produits avec authentification JWT, panier d'achat et liste d'envie.

## Technologies utilisées

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security**
- **Spring Data JPA**
- **H2 Database** (base de données en mémoire)
- **JWT** pour l'authentification
- **Maven** pour la gestion des dépendances

## Fonctionnalités

### Authentification
- Création de compte utilisateur
- Connexion avec JWT
- Protection des endpoints avec token
- Gestion des permissions administrateur

### Gestion des produits
- CRUD complet des produits (admin uniquement pour CUD)
- Consultation des produits (tous les utilisateurs)
- Validation des données

### Panier d'achat
- Ajout/suppression de produits
- Modification des quantités
- Vidage du panier

### Liste d'envie
- Ajout/suppression de produits
- Consultation de la liste
- Vidage de la liste

## Installation et démarrage

### Prérequis
- Java 17 ou supérieur
- Maven 3.6 ou supérieur

### Étapes d'installation

1. **Cloner ou extraire le projet**
```bash
cd product-management
```

2. **Compiler le projet**
```bash
mvn clean compile
```

3. **Lancer l'application**
```bash
mvn spring-boot:run
```

L'application sera disponible sur `http://localhost:8080`

## Configuration

### Base de données H2
- **URL**: `jdbc:h2:mem:testdb`
- **Console H2**: `http://localhost:8080/h2-console`
- **Username**: `sa`
- **Password**: `password`

### JWT
- **Secret**: Configuré dans `application.properties`
- **Expiration**: 24 heures

## API Endpoints

### Authentification
- `POST /api/auth/account` - Créer un compte
- `POST /api/auth/token` - Se connecter

### Produits
- `GET /api/products` - Lister tous les produits
- `GET /api/products/{id}` - Obtenir un produit par ID
- `POST /api/products` - Créer un produit (admin uniquement)
- `PUT /api/products/{id}` - Modifier un produit (admin uniquement)
- `DELETE /api/products/{id}` - Supprimer un produit (admin uniquement)

### Panier
- `GET /api/cart` - Obtenir les articles du panier
- `POST /api/cart` - Ajouter un article au panier
- `PUT /api/cart/{productId}` - Modifier la quantité d'un article
- `DELETE /api/cart/{productId}` - Supprimer un article du panier
- `DELETE /api/cart` - Vider le panier

### Liste d'envie
- `GET /api/wishlist` - Obtenir les articles de la liste d'envie
- `POST /api/wishlist` - Ajouter un article à la liste d'envie
- `DELETE /api/wishlist/{productId}` - Supprimer un article de la liste d'envie
- `DELETE /api/wishlist` - Vider la liste d'envie

## Modèle de données

### Product
```typescript
{
  id: number;
  code: string;
  name: string;
  description: string;
  image: string;
  category: string;
  price: number;
  quantity: number;
  internalReference: string;
  shellId: number;
  inventoryStatus: "INSTOCK" | "LOWSTOCK" | "OUTOFSTOCK";
  rating: number;
  createdAt: number;
  updatedAt: number;
}
```

### User
```typescript
{
  id: number;
  username: string;
  firstname: string;
  email: string;
  password: string; // encodé
}
```

## Utilisation

### 1. Créer un compte administrateur
```bash
POST /api/auth/account
{
  "username": "admin",
  "firstname": "Admin",
  "email": "admin@admin.com",
  "password": "admin123"
}
```

### 2. Se connecter
```bash
POST /api/auth/token
{
  "email": "admin@admin.com",
  "password": "admin123"
}
```

### 3. Utiliser le token JWT
Ajouter le header à toutes les requêtes protégées :
```
Authorization: Bearer <votre_token_jwt>
```

### 4. Créer un produit (admin uniquement)
```bash
POST /api/products
{
  "code": "PROD001",
  "name": "Mon Produit",
  "description": "Description du produit",
  "image": "product.jpg",
  "category": "Electronics",
  "price": 99.99,
  "quantity": 50,
  "internalReference": "REF001",
  "shellId": 1,
  "inventoryStatus": "INSTOCK",
  "rating": 4.5
}
```

## Tests avec Postman

Une collection Postman est fournie dans le fichier `postman_collection.json` avec tous les endpoints de test.

### Variables de collection Postman :
- `base_url`: `http://localhost:8080/api`
- `jwt_token`: Sera automatiquement défini après connexion

## Permissions

- **Utilisateurs normaux** : Consultation des produits, gestion du panier et de la liste d'envie
- **Administrateur** (`admin@admin.com`) : Toutes les permissions + CRUD des produits

## Structure du projet

```
src/
├── main/
│   ├── java/com/example/productmanagement/
│   │   ├── config/          # Configuration Spring Security
│   │   ├── controller/      # Contrôleurs REST
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # Entités JPA
│   │   ├── repository/     # Repositories Spring Data
│   │   ├── security/       # Filtres de sécurité
│   │   ├── service/        # Services métier
│   │   └── util/           # Utilitaires (JWT)
│   └── resources/
│       └── application.properties
```

## Dépannage

### Problèmes fréquents

1. **Port 8080 déjà utilisé**
   - Modifier le port dans `application.properties` : `server.port=8081`

2. **Erreur JWT**
   - Vérifier que le token est valide et non expiré
   - Vérifier le format du header Authorization

3. **Accès refusé pour les opérations admin**
   - Vérifier que l'utilisateur connecté a l'email `admin@admin.com`

4. **Base de données**
   - La base H2 est en mémoire, les données sont perdues au redémarrage
   - Consulter la console H2 pour vérifier les données

## Développement futur

Améliorations possibles :
- Base de données persistante (PostgreSQL, MySQL)
- Gestion des rôles plus avancée
- Upload d'images pour les produits
- Pagination des résultats
- Validation plus poussée
- Tests unitaires et d'intégration
- Documentation Swagger/OpenAPI