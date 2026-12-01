Ce projet est une application web (uniquement avec la partie backend), réalisée en Java avec le framework Spring Boot et qui utilise le langage PostgreSQL pour la partie de sauvegarde des données. L'application expose les différents éléments via une API REST, qui permet la gestion de diverses entités liées aux bandes dessinées **:** les bandes dessinés (comics), les contributeurs (contributor), les genres des bandes dessinées, des utilisateurs, des anecdotes (Trivia) ainsi que des commentaires.

---

### Objectif Principal du Projet

L'application a pour but de gérer une base de données de bandes dessinées et de toutes leurs entités associées. Elle fournit des endpoints pour les opérations CRUD (Création, Lecture, Mise à jour, Suppression) et gère des relations entre les entités. Le projet permet également de prendre en charge différentes interactions, avec par exemple la gestion du statut de lecture par utilisateur, l'association de contributeurs avec des rôles spécifiques.

---

### Fonctionnalités principales

#### Gestion des Bandes Dessinées (Comics)

- Opérations CRUD sur les bandes dessinées.
- Endpoint pour gérer les relations entre les bandes dessinées et les genres ou les contributeurs.

#### Gestion des Contributeurs

- Gestion des contributeurs (informations + rôles).  
- Association des contributeurs aux bandes dessinées avec l'assignation de rôles spécifiques.
#### Gestion des Genres

- Opérations CRUD pour les genres.
- Liaison des genres aux BD.
#### Gestion des Anecdotes (Trivia)

- Gestion des anecdotes liées aux bandes dessinées.
- Récupération des anecdotes par identifiant pour les bandes dessinées (avec l'EAN).
#### Gestion des Utilisateurs

- Opérations CRUD pour les utilisateurs.
- Gestion des données spécifiques aux utilisateurs, avec par exemple leurs statuts de lecture.
#### Gestion de l'authentification

- Opération pour la connexion et l'enregistrement d'un utilisateur via JWT.
#### Statut de Lecture

- Possibilité de créer un statut pour la lecture **d'une bande dessinée**.
- Gestion des trois états possibles : **non lu** (par défaut/null), lu(**true**), ou en cours de lecture (false).

---

### Architecture

L'architecture est décomposée en **dossiers** :

- Contrôleurs (Controllers) : Gèrent les requêtes HTTP entrantes et les réponses pour chaque entité.
- Services (Services) : Contiennent la logique métier et incluent les appels liés au **repository** pour **manipuler** la base de données.
- Repositories : Fait la liaison avec la base de données, avec Spring Data JPA.
- Entités : Représentent le modèle de données ) pour les bandes dessinées, les contributeurs, les genres, les utilisateurs, les anecdotes et les commentaires.

Les différents endpoints sont disponibles via Swagger.

---

### Exemples de Cas d'Utilisation

- Un utilisateur peut récupérer la liste de toutes les bandes dessinées, appliquer un filtre par genre, ou consulter les contributeurs d'une bande dessinée spécifique.

- Les utilisateurs peuvent marquer une bande dessinée comme lue ou consulter les anecdotes qui y sont associées.

Des tests unitaires ont été mis en place pour vérifier le fonctionnement des différents éléments.