# TP 2 API REST avec Express.js

## 1. Initialisation du projet avec npm

Assurez-vous d'être dans le dossier `./tp2-nodejs` avant de continuer.

Pour initialiser un nouveau projet npm, tapez la commande suivante :

```bash
*npm init*
```

Répondez aux questions qui s'affichent pour configurer votre `package.json`. Pour `entry point:` vous pouvez spécifier **app.js**, pour le reste vous pouvez laisser les valeurs par défaut.

Vous devriez avoir un nouveau fichier **package.json** à la racine du projet.

```json
{
  "name": "starter",
  "version": "1.0.0",
  "description": "",
  "type": "module", // <-- AJOUTER CETTE LIGNE
  "main": "app.js",
  "scripts": {
    "test": "echo \"Error: no test specified\" && exit 1"
  },
  "author": "",
  "license": "ISC"
}

```


## 2. Installation des dépendances

Installez les modules suivants à l'aide de npm :

- [express](https://www.npmjs.com/package/express) :
- [nodemon](https://www.npmjs.com/package/nodemon) : un utilitaire d'interface de ligne de commande (CLI) qui enveloppe votre application Node, surveille le système de fichiers et redémarre automatiquement le processus.

Utilisez la commande suivante pour les installer :

```bash
npm install express
npm install --save-dev nodemon
```
Nodemon étant une dépendence exclusivement reservé au développement, vous pouvez spécifier l'option `--save-dev`au moment de son installation, cela dira à npm de n'installer cette dépendence que dans une phase de developpement, l'ors d'un build de production, cette dépendence sera ignoré.

Ou alors l'installer globalement avec l'option `-g` ce qui la rendra accessible partout sur votre system, sans l'embarquer dans votre application directement.

Vous pouvez aussi installer une version spécifique d’un module avec la commande `npm install nom-module@version`

```bash
npm install express@4.16.4
```

Pour aller plus loin sur l’installation des dépendances dans un projet Node.js, consultez ce [lien](https://www.digitalocean.com/community/tutorials/how-to-use-node-js-modules-with-npm-and-package-json-fr).

## 3. Votre première API avec Express

Mettez à jour le fichier `app.js` et ajoutez le code suivant. Avec le module `express`, il est facile de créer une API HTTP qui écoute sur un port désigné toutes les requêtes HTTP entrantes.

```bash
import express from 'espress'
const app = express()
```

Le code ci-dessous utilise `app.get` pour mettre en place un gestionnaire pour une requête HTTP GET. Le premier argument du gestionnaire est le chemin pour lequel le gestionnaire doit être configuré. Le second argument est la fonction callback à exécuter lorsque ce chemin est visité. L'appel à `res.send` dans le gestionnaire de route vous permet de renvoyer une réponse. Ce message sera affiché dans le navigateur.

```jsx
app.get('/', (req, res) => {
    res.send("Hello from the server")
})
```

La dernière chose à faire est de démarrer le serveur. Cela se fait en appelant `app.listen` avec le port sur lequel vous voulez écouter.

```jsx
const port = 3000
app.listen(port, () => {
  console.log(`App is running on port ${port}`)
})
```

Dans l’extrait de code suivant, `'/'` est le chemin où le serveur répondra aux requêtes GET. L'objet `req` représente la requête HTTP et possède des propriétés pour la chaîne de requête, les paramètres, le corps, les en-têtes HTTP, etc. L'objet `res` est utilisé pour envoyer des réponses HTTP.

```jsx
app.get('/route', function(req, res) {
  res.send('Réponse à la requête GET à /route');
});

```

Enfin, lancez votre application avec la commande (si vous avez installer nodemon globalement, pas besoin de mettre npx devant)

```bash
npx nodemon app.js
```

ou mieux que ça, mettez à jour le fichier "package.json" en définissant la commande `start` au niveau de la section `scripts`.

```json
{
  "name": "starter",
  "version": "1.0.0",
  "description": "",
  "main": "app.js",
  "scripts": {
    "start": "npx nodemon app.js",
    "test": "echo \"Error: no test specified\" && exit 1"
  },
  "author": "",
  "license": "ISC",
  "dependencies": {
    "express": "^4.18.3",
    "nodemon": "^3.1.0"
  }
}
```

et puis lancez votre application avec la commande

```bash
npm run start
```

## 3. Conception des routes d’une API REST

Il est possible d’utiliser l’outil Swagger pour documenter une API REST et définir ses différentes routes.

> Une API, ou *interface de programme d'application*, est un ensemble de règles pour la communication entre applications ou appareils. Une API REST suit les principes REST, ou le *style architectural de transfert d'état de représentation*. On les appelle donc parfois API RESTful*.* …. REST fournit un niveau relativement élevé de flexibilité et de liberté pour les développeurs. Cette flexibilité n'est qu'une des raisons pour lesquelles les API REST ont émergé en tant que méthode commune de connexion de composants et d'applications dans une architecture de [microservices](https://www.ibm.com/topics/microservices).
>

<https://www.ibm.com/fr-fr/topics/rest-apis>

Dans ce TP, l’API Natours va permettre la manipulation de données décrivant des excursions (*tours in english*). Voici les différentes routes de l’API pour la manipulation et les opérations CRUD  de l’entité `tour`.

![natour-api](assets/natour-api.png)

## 4. Implémentation de routes de l’API

Pour la première version de l’API, nous allons utiliser des données JSON disponibles sur le chemin `starter/dev-data/data/tours-simple.json`. Ce sont des données qui concernent uniquement des descriptions d’excursions.

Pour l’implémentation de la première route `GET /api/v1/tours` qui permet de récupérer toutes les excursions disponibles, nous avons défini le code suivant:

1. Lire le fichier JSON (`tours-simple.json`). J’utilise `readFileSync` parce que je le fais cette I/O une seule fois.
2. La réponse retournée comprend un objet JSON avec un statut de 200 (indiquant le succès). Cet objet comprend une clé de statut avec la valeur "success", une clé de résultats avec la valeur étant la longueur du tableau 'tours' (c'est-à-dire le nombre de tours), et une clé de données, qui contient un objet avec le tableau 'tours'.

```jsx
app.use(express.json())

const tours = JSON.parse(fs.readFileSync(`${__dirname}/dev-data/data/tours-simple.json`))

app.get('/api/v1/tours', (req, res) => {
    res.status(200).json({
        status: "success",
        results: tours.length,
        data: { tours }
    })
})
```

### 4.1. Travail à faire (1/2)

- [ ]  Implémentez la route `POST /api/v1/tours` permettant de créer une nouvelle excursion. Pour réussir cette tâche, il faut comprendre que le schéma de données décrivant les excursions illustré par ce schéma. On a uniquement listé les champs obligatoires (required), vous remarquerez que d’autres champs existent dans le fichier JSON.

> La méthode HTTP POST envoie des données au serveur. Le type du corps de la requête est indiqué par l'en-tête Content-Type . La différence entre PUT et POST tient au fait que **PUT est une méthode idempotente**.
>
- [Indication sur ce lien pour manipuler l’objet "request" dans Express.js](https://www.digitalocean.com/community/tutorials/nodejs-req-object-in-expressjs)

    > L'objet "request" dans Express.js est un objet qui représente la requête HTTP entrante. Il contient des propriétés pour le corps de la requête, les paramètres de l'URL, les en-têtes HTTP et plus encore.
    >

![alt text](assets/tours-body.png)

- [ ]  Utilisez POSTMAN pour tester l’implémentation de la route.

![alt text](assets/tours-post-endpoint.png)

- [ ]  Implémentez la route `GET /api/v1/tours/{id}` permettant de récupérer l’excursion dont l’id est passé en paramètre.

![alt text](assets/tours-get-endpoint.png)

- [ ]  Implémentez la route  `PUT /api/v1/tours/{id}` permettant de mettre à jour les informations d’une excursion dont l’id est passé en paramètre. On mettra à jour à chaque qu’un sous-ensemble des informations d’une excursion. Vous remarquerez que le statut de la réponse HTTP est 200; il aurait possible de retourner le statut 204 (No content) si la MAJ s’est bien passée sans que l’on retourne des données.

Plus d’infos : <https://developer.mozilla.org/fr/docs/Web/HTTP/Methods/PUT>

![alt text](assets/tours-put-endpoint.png)

- [ ]  Implémentez la route  `DELETE /api/v1/tours/{id}` permettant de supprimer l’excursion dont l’id est passé en paramètre.
- [ ]  Refactorez votre code. Le refactoring vise à simplifier l’écriture du code; ce qui facilitera sa compréhension et son évolutions futures. Voici une première alternative de simplifier le code :

```jsx
app.get('/api/v1/tours', getAllTours)
app.get('/api/v1/tours/:id', getTourById) 
app.post('/api/v1/tours', createTour)
app.put('/api/v1/tours/:id', updateTour)
```

Comme vous voyez, toutes les fonctions callbacks ont été remplacées par des noms de constantes.

Une deuxième alternative:

```jsx
app
    .route('/api/v1/tours')
    .get(getAllTours)
    .post(createTour)

app
    .route('/api/v1/tours/:id')
    .get(getTourById)
    .put(updateTour)
```

### 4.2. Travail à faire (2/2)

Créez les routes suivante pour l’entité user.

![user-enpoint](assets/user-endpoint.png)
