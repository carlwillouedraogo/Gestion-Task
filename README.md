# 📌 Gestion‑Task

Une application backend simple de **gestion de tâches (Task Management)** développée en **Java avec Spring Boot**.  
Elle expose une **REST API** pour créer, lire, modifier et supprimer des tâches.

---

## 🧱 Description

Ce projet est un backend Java/Spring permettant de gérer des tâches avec des opérations CRUD (Create/Read/Update/Delete).  
Chaque tâche possède des attributs tels que la description, la date de création, le statut, etc.

---

## 🚀 Fonctionnalités

✔️ Récupérer toutes les tâches  
✔️ Obtenir une tâche par son identifiant  
✔️ Créer une nouvelle tâche  
✔️ Mettre à jour une tâche  
✔️ Supprimer une tâche  
✔️ Filtrer les tâches par statut (`Statut`)  

---

## 📦 Technologies

✔ Java  
✔ Spring Boot  
✔ Spring Web (REST API)  
✔ Spring Data JPA  
✔ MySQL / autre base SQL  
✔ Maven  

---

## 🔧 Installation

### Prérequis

✔ Java 17 ou supérieur  
✔ Maven  
✔ MySQL (ou une autre base SQL)  

---

### Étapes

## ⚠️ Configuration de la base de données

Avant de lancer l'application, vous devez configurer votre connexion à MySQL.

📍 Ouvrez le fichier :

```bash
src/main/resources/application.properties
```

✏️ Modifiez les propriétés suivantes avec vos identifiants :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/audittrail
spring.datasource.username=VOTRE_USERNAME
spring.datasource.password=VOTRE_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
