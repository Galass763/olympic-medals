# Olympic Medals API

API REST développée avec Spring Boot pour la gestion des médailles olympiques.

---

## Description

Cette application permet de gérer :

* Les pays
* Les athlètes
* Les compétitions
* Les médailles
* Le classement des pays

L’API est conçue selon les bonnes pratiques REST et peut être testée via Postman ou Swagger.

---

## Architecture

Le projet suit une architecture en couches :

* Controller : gestion des requêtes HTTP
* Service : logique métier
* Repository : accès à la base de données
* Entity : représentation des tables

---

## Collection Postman

Le fichier `olympic-medals-collection.json` contient tous les endpoints de l'API :

* 1. Pays : CRUD complet
* 2. Athlètes : CRUD complet + recherche par pays
* 3. Compétitions : CRUD complet
* 4. Médailles : Création et consultation
* 5. Classement : Classements et statistiques

### Utilisation

1. Importer le fichier dans Postman ou Insomnia
2. Démarrer l'application Spring Boot
3. Exécuter les requêtes dans un ordre logique :
   Pays → Athlètes → Compétitions → Médailles → Classement

---

## Documentation API (Swagger)

Accédez à la documentation interactive :

http://localhost:8080/swagger-ui.html

Fonctionnalités :

* Tester les endpoints
* Visualiser les requêtes/réponses
* Comprendre les modèles

---

## Configuration de la base de données (MySQL via CMD)

### 1. Connexion à MySQL

```bash
mysql -u root -p
```

### 2. Création de la base

```sql
CREATE DATABASE olympic_medals;
```

Vérification :

```sql
SHOW DATABASES;
```

### 3. Utilisation de la base

```sql
USE olympic_medals;
```

### 4. Configuration application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/olympic_medals
spring.datasource.username=root
spring.datasource.password=your_password

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 5. Vérification des tables

```sql
SHOW TABLES;
```

---

## Lancer le projet

### Prérequis

* Java 17+
* Maven
* MySQL

### Commandes

Nettoyer et compiler :

```bash
./mvnw clean
./mvnw compile
```

Lancer l'application :

```bash
./mvnw spring-boot:run
```

---

## Tests

Exécuter tous les tests :

```bash
./mvnw test
```

Test spécifique :

```bash
./mvnw test -Dtest=PaysServiceTest
```

Tests des services :

```bash
./mvnw test -Dtest=*ServiceTest
```

Tests des controllers :

```bash
./mvnw test -Dtest=*ControllerTest
```

---

## Couverture de code

Générer le rapport JaCoCo :

```bash
./mvnw clean test jacoco:report
```

Rapport disponible :

```
target/site/jacoco/index.html
```

---

## Packaging

Créer le JAR :

```bash
./mvnw clean package
```

Exécuter :

```bash
java -jar target/nom-du-projet.jar
```

---

## Sécurité

* Validation des entrées avec @Valid, @NotBlank
* Utilisation de Spring Data JPA pour éviter les injections SQL
* Gestion des erreurs avec des messages contrôlés
* Bonnes pratiques de sécurisation des API REST

---

## Performance

* Optimisation des requêtes via JPA
* Utilisation de JOIN FETCH pour éviter le problème N+1
* Temps de réponse optimisé pour les opérations principales
* Logs applicatifs pour le suivi et le debug

---



MySQL non reconnu :
Ajouter MySQL dans le PATH

Erreur de connexion MySQL :

* Vérifier username/password
* Vérifier que MySQL est démarré

Port 3306 non actif :



---

## Outils utilisés

* Spring Boot
* Spring Data JPA
* Hibernate
* Maven
* MySQL
* Postman / Insomnia
* Swagger
* JaCoCo

---

## Fonctionnalités principales

* CRUD Pays
* CRUD Athlètes
* CRUD Compétitions
* Gestion des Médailles
* Classement et statistiques

---
### 1. Cloner le projet
```bash
git clone https://github.com/Galass763/olympic-medals.git
cd olympic-medals
---

