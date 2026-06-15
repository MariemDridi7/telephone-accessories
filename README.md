# Telephone Accessories Management System

## Description

Telephone Accessories Management System est une application web conçue pour faciliter la gestion des accessoires de téléphone tels que les coques, les chargeurs et les écouteurs. L'objectif du projet est de permettre aux utilisateurs de consulter les produits disponibles, d'ajouter de nouveaux accessoires, de modifier les informations existantes et de supprimer les éléments qui ne sont plus nécessaires.

L'application repose sur une architecture moderne composée d'un backend développé avec Spring Boot et d'un frontend réalisé avec Next.js. Les données sont stockées dans PostgreSQL et Redis est utilisé pour améliorer les performances grâce à la mise en cache.

## Architecture du projet

Le système est composé de plusieurs parties qui communiquent entre elles :

* Un backend Spring Boot qui expose une API REST pour gérer les accessoires, les catégories et les marques.
* Un frontend Next.js qui offre une interface moderne, intuitive et responsive.
* Une base de données PostgreSQL qui assure le stockage permanent des informations.
* Un serveur Redis utilisé pour mettre en cache les données les plus consultées afin d'améliorer les performances.
* Une suite de tests permettant de vérifier le bon fonctionnement de l'application à différents niveaux.

L'ensemble des services peut être lancé facilement grâce à Docker Compose.

## Technologies utilisées

Pour le développement du projet, plusieurs technologies ont été utilisées :

* Java 17 comme langage principal du backend.
* Spring Boot 3.1.5 pour la création de l'API REST.
* PostgreSQL 15 pour le stockage des données.
* Redis 7 pour la gestion du cache.
* Next.js 14 pour le développement du frontend.
* Tailwind CSS pour la mise en forme de l'interface utilisateur.
* JUnit et Mockito pour les tests unitaires.
* Cypress pour les tests end-to-end.
* Docker pour la conteneurisation et le déploiement des différents services.

## Fonctionnalités principales

L'application permet :

* D'afficher la liste complète des accessoires disponibles.
* De consulter les détails d'un accessoire spécifique.
* D'ajouter un nouvel accessoire.
* De modifier les informations d'un accessoire existant.
* De supprimer un accessoire.
* D'effectuer des recherches à l'aide de mots-clés.
* De filtrer les accessoires selon leur catégorie.
* De filtrer les accessoires selon leur marque.
* De rechercher des produits dans une plage de prix définie.
* De gérer les catégories et les marques à travers des opérations CRUD complètes.

## API REST

L'API REST met à disposition plusieurs endpoints permettant la gestion des données.

Pour les accessoires, il est possible de récupérer la liste complète, consulter un accessoire à partir de son identifiant, ajouter un nouvel accessoire, modifier ses informations ou le supprimer. L'API permet également d'effectuer des recherches par mot-clé, par marque, par catégorie ou selon une fourchette de prix.

Pour les catégories et les marques, les mêmes opérations sont disponibles : création, consultation, modification et suppression.

## Installation avec Docker

L'installation recommandée se fait avec Docker.

Après avoir cloné le projet, il suffit d'exécuter la commande suivante :

docker-compose up -d postgres redis backend frontend

Une fois les conteneurs démarrés :

* Le backend est accessible sur le port 8888.
* Le frontend est accessible sur le port 3000.
* Redis utilise le port 6379.
* PostgreSQL utilise le port 5432.

La base de données utilisée est "accessories_db" avec l'utilisateur "postgres" et le mot de passe "password".

## Exécution en mode développement

### Backend

Pour démarrer le backend sous Windows :

.\mvnw.cmd spring-boot:run

Sous Linux ou Mac :

./mvnw spring-boot:run

Le serveur démarre sur le port 8888 et les tables sont créées automatiquement lors du premier lancement.

### Frontend

Pour lancer l'interface utilisateur :

cd frontend

npm install

npm run dev

L'application sera alors accessible sur le port 3000.

## Tests

Plusieurs niveaux de tests ont été mis en place afin de garantir la qualité du projet.

Les tests unitaires permettent de vérifier individuellement les services et les composants du backend à l'aide de JUnit et Mockito.

Les tests d'intégration permettent de valider les interactions entre les différentes couches de l'application ainsi que l'accès à la base de données.

Les tests end-to-end réalisés avec Cypress simulent le comportement réel d'un utilisateur afin de vérifier le fonctionnement global de l'application.

Une collection Postman est également fournie pour faciliter les tests manuels des différents endpoints de l'API.

## Déploiement

Avant le déploiement en production, il est nécessaire de compiler le backend et le frontend.

Pour le backend :

.\mvnw.cmd clean package

Pour le frontend :

cd frontend

npm run build

Ensuite, tous les services peuvent être démarrés avec :

docker-compose up --build -d

## Gestion de projet

Le projet a été réalisé en suivant la méthodologie Scrum et a été organisé à l'aide de Jira.

Le premier sprint a été consacré au développement du backend, incluant la création des entités JPA, des repositories, des services, des contrôleurs REST ainsi que des tests.

Le deuxième sprint a porté sur le développement du frontend, la création des interfaces utilisateur, l'intégration avec l'API REST et l'ajout des tests end-to-end.

Parmi les principales user stories réalisées figurent la consultation des accessoires, l'ajout, la modification et la suppression des produits, la recherche avancée ainsi que la création d'une interface utilisateur moderne et responsive.

## Dépannage

En cas de problème lors de l'exécution du projet :

* Vérifier que Docker Desktop est bien démarré.
* Utiliser le wrapper Maven fourni si Maven n'est pas installé sur la machine.
* Consulter les logs PostgreSQL avec la commande docker-compose logs postgres en cas de problème de connexion.
* Vérifier la présence des images dans le dossier frontend/public/images si elles ne s'affichent pas.
* Contrôler l'état du conteneur Redis à l'aide de la commande docker ps.

## Conclusion

Ce projet met en œuvre une architecture moderne basée sur Spring Boot, Next.js, PostgreSQL et Redis. Il offre une solution complète de gestion des accessoires de téléphone avec des fonctionnalités CRUD, des mécanismes de recherche et de filtrage, ainsi qu'une interface utilisateur performante et responsive. Grâce à l'utilisation de Docker, des tests automatisés et d'une organisation Scrum, le projet respecte les bonnes pratiques de développement logiciel.

