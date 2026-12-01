## Démarrage de l'Application

Pour lancer l'application, utilisez la commande Docker Compose :

```bash
docker compose up --build
```

Cette commande permet de construire et de démarrer tous les services du fichier `docker-compose.yml`. 

## Authentification

Une fois l'application lancée, les étapes d'authentification sont :

1. **Création de Compte (Inscription) :** Utilisez le endpoint suivant pour vous enregistrer : `/api/register`

2. **Connexion :** Utilisez le endpoint suivant pour vous connecter: `/api/login`

