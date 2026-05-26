# 🚀 Woop Backend - Food Delivery SOA

Backend **Java Spring Boot** pour l'application de livraison **Woop**.  
Architecture SOA avec **4 services SOAP** + **REST API**.

---

## ▶️ Comment lancer dans IntelliJ

### Étape 1 — Ouvrir le projet
1. Ouvre **IntelliJ IDEA**
2. `File` → `Open` → sélectionne ce dossier `woop-backend`
3. IntelliJ détecte automatiquement Maven → clique **"Load Maven Project"** si demandé
4. Attends que les dépendances se téléchargent (barre en bas)

### Étape 2 — Lancer
- Ouvre `src/main/java/com/woop/backend/WoopBackendApplication.java`
- Clique le bouton ▶️ vert à côté de `main`  
  **OU** `Run` → `Run 'WoopBackendApplication'`

### Étape 3 — Vérifier
Ouvre ton navigateur : **http://localhost:8080/**  
Tu verras tous les endpoints disponibles.

---

## 🌐 Endpoints disponibles

### REST API (pour le frontend React)
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/api/restaurants` | Liste des restaurants |
| GET | `/api/restaurants?categorie=Italienne` | Filtre par catégorie |
| GET | `/api/restaurants/{id}` | Détail restaurant |
| GET | `/api/restaurants/{id}/menu` | Menu du restaurant |
| POST | `/api/orders` | Passer une commande (complet) |
| GET | `/api/orders/{id}` | Détail commande |
| GET | `/api/orders?telephone=XXX` | Commandes d'un client |
| GET | `/api/orders/{id}/livraison` | Suivi livraison |
| PATCH | `/api/orders/{id}/cancel` | Annuler commande |
| GET | `/api/livreurs/disponibles` | Livreurs disponibles |
| PATCH | `/api/livraisons/{id}/position` | Mise à jour position livreur |
| PATCH | `/api/livraisons/{id}/confirmer` | Confirmer livraison |

### SOAP Web Services (WSDL)
| Service | URL |
|---------|-----|
| RestaurantService | http://localhost:8080/soap/restaurant?wsdl |
| CommandeService | http://localhost:8080/soap/commande?wsdl |
| PaiementService | http://localhost:8080/soap/paiement?wsdl |
| LivraisonService | http://localhost:8080/soap/livraison?wsdl |

### Console H2 (base de données)
- URL : **http://localhost:8080/h2-console**
- JDBC URL : `jdbc:h2:mem:woopdb`
- Username : `sa` | Password : *(vide)*

---

## 📦 Exemple POST /api/orders

```json
{
  "clientNom": "Nourhene Ouertani",
  "clientTelephone": "+216 55 000 000",
  "adresseLivraison": "15 Rue de la Paix, Tunis",
  "latitudeLivraison": 36.8200,
  "longitudeLivraison": 10.1700,
  "restaurantId": 1,
  "menuItemIds": [1, 3],
  "methodePaiement": "CARTE"
}
```

**Réponse :**
```json
{
  "commandeId": 1,
  "statut": "EN_LIVRAISON",
  "montantTotal": 42.0,
  "transactionId": "TXN-1716720000000",
  "livreurNom": "Ahmed Ben Salem",
  "livreurTelephone": "+216 25 123 456",
  "tempsEstimeMinutes": 30,
  "message": "Commande passée avec succès ! Votre livreur est en route."
}
```

---

## 🏗️ Architecture

```
Frontend (React/Vite)          Backend (Spring Boot)
      |                               |
      |-- GET /api/restaurants -----> RestaurantRestController
      |                               |-- RestaurantSoapService (SOAP)
      |                               |-- RestaurantRepository (JPA)
      |                               
      |-- POST /api/orders --------> CommandeRestController
                                      |-- CommandeSoapService  (SOAP)
                                      |-- PaiementSoapService  (SOAP)
                                      |-- LivraisonSoapService (SOAP)
                                      |-- H2 Database
```

---

## 🔗 Connexion avec le frontend

Dans ton frontend React, utilise `http://localhost:8080` comme base URL.  
Le CORS est activé pour toutes les origines.

Exemple avec fetch :
```javascript
const restaurants = await fetch('http://localhost:8080/api/restaurants')
  .then(r => r.json());
```

---

## 📋 Technologies
- **Java 17** + **Spring Boot 3.2.5**
- **Apache CXF 4.0** — Services SOAP/JAX-WS
- **Spring Data JPA** — Persistance
- **H2** — Base de données embarquée (aucune installation)
- **Lombok** — Réduction du boilerplate
- **Maven** — Gestion des dépendances
