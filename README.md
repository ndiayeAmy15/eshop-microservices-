## Le projet consiste en une application e-commerce basée sur une architecture microservices, développée avec Spring Boot. Le projet est composé des microservices suivants :

ProductService : Gestion des produits (CRUD, détails produits).

OrderService : Gestion des commandes.

UserService (optionnel) : Gestion des utilisateurs.

Eureka Server : Service de découverte des microservices.

API Gateway : Point d’entrée unique pour toutes les requêtes externes.

Cette architecture permet la scalabilité, la résilience et la maintenance indépendante des services.

## Architecture du projet
<img src="s.jpg" alt="Capture Classes" width="600"/>
  ## Eureka Server (Service de découverte)
  Sert de registre central pour tous les microservices.
  Chaque microservice (Category, Product, Order) s’enregistre automatiquement auprès de Eureka au démarrage.
  Permet à un service de découvrir dynamiquement l’adresse d’un autre service, sans avoir besoin de connaître son URL exacte.
  ## Microservices
  Chaque microservice s’enregistre avec Eureka pour être visible par les autres services et l’API Gateway.
  Ils exposent des API REST pour effectuer leurs opérations.
  ## API Gateway
  Sert de point d’entrée unique pour toutes les requêtes externes.
  Route les requêtes vers le microservice approprié en utilisant Eureka pour résoudre le service.

## Description :

Le client (front-end ou Postman) fait ses requêtes sur l’API Gateway.

L’API Gateway redirige les requêtes vers le service correspondant.

Chaque microservice est enregistré auprès de Eureka, ce qui permet au Gateway ou à d’autres services de le découvrir dynamiquement.

## Eureka Server permet à tous les microservices de se découvrir automatiquement. Chaque service s’y enregistre au démarrage et peut trouver les autres services sans connaître leurs URL fixes. Cela facilite la communication entre microservices

## API Gateway
Sert de point d’entrée unique pour tous les microservices.
Permet de gérer les routes dynamiques, authentification, logging, etc.
## Communication entre microservices
## Via API Gateway

Le client peut appeler une ressource d’un microservice via le Gateway :
```
GET http://localhost:8080/products/3
```
API Gateway redirige automatiquement vers ProductService.

## Service-to-Service (via Feign Client)

Exemple : OrderService a besoin des détails des produits pour créer ou afficher une commande.

OrderService utilise Feign pour communiquer directement avec ProductService

## Flux typique d’une requête
L’utilisateur fait une requête sur l’API Gateway, par exemple :

```
GET http://localhost:8080/orders/1
```

L’API Gateway consulte Eureka pour savoir sur quel port le Order-Service est actif.

L’API Gateway redirige la requête vers le Order-Service.

Le Order-Service récupère les informations de la commande depuis sa base de données.

Pour récupérer les détails des produits associés, le Order-Service appelle le Product-Service via Feign (service-to-service) et Eureka.

Le Order-Service combine les informations de la commande et des produits, et renvoie le résultat à l’utilisateur via l’API Gateway.

<img src="Capture d’écran 2025-08-20 011338.jpg" alt="Capture Classes" width="600"/>
<img src="Capture d’écran 2025-08-20 014304.jpg" alt="Capture Classes" width="600"/>
<img src="Capture d’écran 2025-08-20 014459.jpg" alt="Capture Classes" width="600"/>
<img src="Capture d’écran 2025-08-20 035030.jpg" alt="Capture Classes" width="600"/>
<img src="Capture d’écran 2025-08-20 035125.jpg" alt="Capture Classes" width="600"/>
<img src="Capture d’écran 2025-08-20 040328.jpg" alt="Capture Classes" width="600"/>
