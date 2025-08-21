
# Blacktheque REST

Blacktheque est un système de gestion de bibliothèque basé sur Java et Spring Boot, exposant une API REST pour la gestion des livres, utilisateurs et prêts. L'application utilise MySQL comme base de données (installée localement, sans Docker) et suit les meilleures pratiques Java modernes (DTO, entités, services, gestion d'exceptions, etc.).

## Structure du projet

```text
blacktheque-rest/
├── src/
│   ├── main/
│   │   ├── java/dev/black/blackthequerest/   # Code source principal (contrôleurs, services, entités, DTO, exceptions, mappers, repositories)
│   │   └── resources/                        # Fichiers de configuration (application.properties)
│   └── test/                                 # Tests unitaires
├── pom.xml                                   # Dépendances Maven
├── compose.yaml                              # (optionnel) Docker Compose, non utilisé ici
└── README.md
```

## Technologies utilisées

- Java 17
- Spring Boot 3
- Maven
- Hibernate (JPA)
- MySQL (installé localement, sans Docker)
- Lombok
- SLF4J/Logback
- Swagger/OpenAPI (documentation API)

## Fonctionnalités principales

- Gestion des livres, utilisateurs et prêts (CRUD, recherche, pagination)
- API RESTful pour toutes les opérations métier
- Mapping DTO/entité pour une séparation claire
- Gestion des exceptions et réponses d’erreur personnalisées (format JSON)
- Documentation interactive via Swagger UI (`/swagger-ui.html`)
- Scripts SQL pour le schéma et les données d’exemple (voir guides/ ou scripts/)

## Comment exécuter

1. Installez MySQL localement (ex : `brew install mysql` sur macOS) et démarrez le service (`brew services start mysql`).
2. Créez la base de données et l'utilisateur :

    ```sql
    CREATE DATABASE blacktheque_db;
    CREATE USER 'blackuser'@'localhost' IDENTIFIED BY 'votre_mot_de_passe';
    GRANT ALL PRIVILEGES ON blacktheque_db.* TO 'blackuser'@'localhost';
    FLUSH PRIVILEGES;
    ```

3. Modifiez `src/main/resources/application.properties` pour correspondre à vos identifiants MySQL.
4. Compilez et lancez l'application :

    ```sh
    mvn clean spring-boot:run
    ```

5. L'API REST sera disponible sur `http://localhost:8081`.
6. Accédez à la documentation interactive : `http://localhost:8081/swagger-ui.html`

## Exemple de flux d'utilisation de l'API REST

### 1. Créer un livre
On commence par créer un livre avec ses informations (auteur, titre, ISBN, etc.). Le service retourne les détails du livre créé, y compris son identifiant (id).

![Créer un livre](readme_assets/CreateBook.png)

### 2. Rechercher un livre par ISBN
On peut ensuite rechercher ce livre en utilisant son ISBN. Le service retourne les informations du livre correspondant.

![Rechercher un livre par ISBN](readme_assets/GetBookByIsbn.png)

### 3. Vérifier la disponibilité d'un livre
Avant d’emprunter un livre, on vérifie s’il est disponible. Le service retourne true ou false.

![Vérifier la disponibilité d'un livre](readme_assets/BookAvailability.png)

### 4. Créer un utilisateur
On crée un utilisateur avec ses informations (email, prénom, nom). Le service retourne les détails de l’utilisateur créé, y compris son identifiant (id).

![Créer un utilisateur](readme_assets/CreateUser.png)

### 5. Rechercher un utilisateur par email
On peut retrouver un utilisateur à partir de son email. Le service retourne les informations de l’utilisateur.

![Rechercher un utilisateur par email](readme_assets/GetUserByEmail.png)

### 6. Emprunter un livre
Un utilisateur peut emprunter un livre disponible en fournissant l’ISBN du livre et son identifiant utilisateur. Le service retourne les détails du prêt (statut, dates, etc.).

![Emprunter un livre](readme_assets/CreateLoan.png)

### 7. Vérifier la disponibilité après emprunt
Après la création du prêt, la disponibilité du livre passe à false.

![Disponibilité après emprunt](readme_assets/BookAvailabilityAafterLoanCreation.png)

### 8. Retourner un livre
Enfin, l’utilisateur peut retourner le livre emprunté en fournissant l’identifiant du prêt (loanId). Le service retourne les informations mises à jour du prêt (statut RETURNED).

![Retourner un livre](readme_assets/ReturnABook.png)

### 9. Vérifier la disponibilité après retour

Le livre est à nouveau disponible
![Disponibilité après retour](readme_assets/BookAvailabilityAfterReturn.png)
