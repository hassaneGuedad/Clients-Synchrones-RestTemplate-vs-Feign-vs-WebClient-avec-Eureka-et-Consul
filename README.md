# Microservices Performance & Discovery Lab: RestTemplate vs Feign vs WebClient

Ce projet implémente une architecture microservices pour comparer trois techniques de communication synchrone en Java Spring Boot, en utilisant Eureka et Consul pour la découverte de services.

## Architecture
- **Eureka Server** : Serveur de découverte (Port 8761).
- **Service Voiture** : Fournit une API pour les voitures (Port 8082).
- **Service Client** : Consomme l'API Voiture via :
  - **RestTemplate**
  - **OpenFeign**
  - **WebClient** (en mode synchrone)

## Objectifs
1.  Implémenter la découverte de services.
2.  Comparer la latence et le débit des 3 clients HTTP.
3.  Migrer de Eureka vers Consul.
4.  Tester la résilience du système.

## Installation
1.  Cloner le dépôt.
2.  Lancer `eureka-server` via `mvn spring-boot:run`.
3.  Lancer `service-voiture` via `mvn spring-boot:run`.
4.  Lancer `service-client` via `mvn spring-boot:run`.

## Validation
Accéder aux points d'arrêt suivants :
- RestTemplate : `http://localhost:8081/api/clients/1/car/rest`
- Feign : `http://localhost:8081/api/clients/1/car/feign`
- WebClient : `http://localhost:8081/api/clients/1/car/webclient`

  <img width="960" height="514" alt="11" src="https://github.com/user-attachments/assets/eaf4c916-97da-4b12-98fd-e6dc7add5ae7" />

<img width="960" height="492" alt="22" src="https://github.com/user-attachments/assets/9d83838d-f8b5-4409-a917-ad49459b1888" />

<img width="960" height="509" alt="33" src="https://github.com/user-attachments/assets/1d893622-1279-470d-b36e-9e242fc3117e" />

<img width="957" height="379" alt="44" src="https://github.com/user-attachments/assets/0befcfd3-25e8-4952-8bf4-0eac02dbd838" />
