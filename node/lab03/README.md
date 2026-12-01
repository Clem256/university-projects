# TP 3. Gérer la persistance avec MongoDB

Pour ce TP, il est possible de télécharger et d'exécuter MongoDB sur votre propre machine (en local) ou d’utiliser la couche gratuite de MongoDB Atlas, la « database as a service » (base de données en tant que service).

Ou encore d'utiliser un docker-compose pour démarrer un service mongo en local.

Quelques soit l’option, installez le package Mongoose en exécutant la commande suivante :

```bash
npm install mongoose --save
```

**Mongoose** est un package qui facilite les interactions avec une base de données MongoDB. Il nous permettra de :

- **valider** le format des données ;
- gérer les **relations** entre les documents ;
- **communiquer** directement avec la base de données pour la lecture et l'écriture des documents.

Ceci nous permettra de dépasser plusieurs des obstacles que l'on peut rencontrer avec des bases de données NoSQL.

Une fois l'installation terminée, importez `mongoose` dans votre fichier `app.js` en ajoutant la constante suivante :

```jsx

import mongoose from 'mongoose'; 
```

Pour la deuxième option (MongoDB Atlas), voici les étapes :

Accédez au [site web de MongoDB](https://www.mongodb.com/cloud/atlas) et inscrivez-vous pour obtenir un compte gratuit. Une fois que vous avez accès à votre tableau de bord, créez un *cluster* puis configurez-le avec l'**option AWS** et **uniquement les options gratuites** afin de pouvoir développer gratuitement.

Cliquez sur le bouton **Connect** et choisissez **Connect your application**. Sélectionnez bien la version la plus récente du driver Node.js, puis **Connection String Only**, et faites une copie de la chaîne de caractères retournée.

![alt text](assets/image.png)

Juste en dessous de votre déclaration de constante `app`, ajoutez la ligne suivante. Veillez à remplacer l'adresse SRV par votre chaîne de connexion, et la chaîne `<PASSWORD>` par votre mot de passe utilisateur MongoDB :

```jsx
const connectString ="mongodb+srv://<USERNAME>:<PASSWORD>@<CLUSTER_URL>/natours?retryWrites=true&w=majority&appName=Cluster0"

.....
mongoose.connect(connectString)
    .then(() => {
        console.log("Connection to MongoDB has succeeded !!")
    })
    .catch(() => {
        console.log("Connection to MongoDB has failed")
    })
```

Après enregistrement, voire redémarrage de votre serveur Node si nécessaire, vous devriez voir le message « Connection to MongoDB has succeeded ! » dans la console. Votre API est à présent connectée à votre base de données, et nous pouvons commencer à créer des routes serveur afin d'en bénéficier.

Si vous travaillez en local, il suffit de mettre à jour la chaîne de connexion. Remarquez que j’ai créé une BD qui s’appelle `natours`.

```jsx
const connectString="mongodb://localhost:27017/natours"
```

- Créez fichier `.env` pour gérer vos paramètres de connexion, mots de passe, etc..

```jsx
LOCAL_DATABASE=mongodb://localhost:27017/natours
PASSWORD=############ // remplacez par votre mot de passe
DATABASE=mongodb+srv://<USERNAME>:<PASSWORD>@<CLUSTER_URL>/natours?retryWrites=true&w=majority&appName=Cluster0
PORT=3000
```

- Mettez à jour le code du fragment 3.1 en fonction du fichier `.env`.
- Testez les deux options de connexion à la base.

[npm: dotenv](https://www.npmjs.com/package/dotenv)

## Notion de modèle dans Mongoose

Un modèle (`Model`) est une classe qui constitue votre principal outil d'interaction avec MongoDB. Une instance d'un modèle est appelée `document`.

[Mongoose v8.2.2: Model](https://mongoosejs.com/docs/api/model.html#Model.create())

Dans Mongoose, le terme `Model` fait référence aux sous-classes de la classe `mongoose.Model`.  Les fonctions `mongoose.model()` et `connection.model()` créent des sous-classes de `mongoose.Model` comme le montre  l’exemple suivant.

```jsx
import mongoose from 'mongoose';

// `UserModel` is a "Model", a subclass of `mongoose.Model`.
const UserModel = mongoose.model('User', new Schema({ name: String }));

// You can use a Model to create new documents using `new`:
const userDoc = new UserModel({ name: 'Foo' });
await userDoc.save();

// You also use a model to create queries:
const userFromDb = await UserModel.findOne({ name: 'Foo' });
```

L'un des avantages  à utiliser Mongoose pour gérer une base de données MongoDB est que nous pouvons implémenter des schémas de données stricts, qui permettent de rendre notre application plus robuste.

## Définition du schéma de données dans notre API

Dans votre dossier `starter` , créez un dossier appelé `models` et, dans ce nouveau dossier, un fichier appelé `tour.model.js` :

```jsx
import mongoose from 'mongoose';

const tourSchema = new mongoose.Schema({
    name: { type: String, required: [true, 'A tour must have a name'], unique: true, trim: true },
    duration: { type: Number, required: [true, 'A tour must have a duration'] },
    maxGroupSize: { type: Number, required: [true, 'A tour must have a maxGroup size'] },
    difficulty: { type: String, required: [true, 'A tour must have a maxGroup size'] },
    ratingsAverage: { type: Number, default: 4.5 },
    ratingsAverage: { type: Number, default: 0 },
    price: { type: Number, required: [true, 'A tour must have a price'] },
    priceDiscount: Number,
    summary: { type: String, trim: true, required: [true, 'A tour must have a description'] },
    description: { type: String, trim: true },
    imageCover: {
        type: String,
        required: [true, 'A tour must have a ']
    },
    images: [String],
    createAt: {
        type: Date,
        default: Date.now()
    },
    startDates: [Date]
})

const Tour = mongoose.model('Tour', tourSchema)

export { Tour }
```

Dans le code du snippet 3.2:

- nous créons un schéma de données qui contient les champs souhaités pour chaque tour. Pour chaque champ, on indique le type ainsi que leur caractère (obligatoire ou non) et d’autres types d’informations. Pour cela, on utilise la classe [`Schema`](https://mongoosejs.com/docs/guide.html) mise à disposition par Mongoose.
- ensuite, nous exportons ce schéma en tant que modèle Mongoose appelé « Tour », le rendant par là même disponible pour notre application Express.

Ce modèle vous permettra non seulement d'appliquer cette structure de données, mais aussi de simplifier les opérations de lecture et d'écriture dans la base de données.

A titre d’exemple, voici une nouvelle implémentation de la méthode `createTour` de notre contrôleur

```jsx
import { Tour } from './models/tour.model.js'
.....

const createTour = (req, res) => {
    const tour = new Tour({
        ...req.body
    });
    tour.save()
        .then(() => res.status(201).json({ message: 'Tour enregistré !' }))
        .catch(error => res.status(400).json({ error }));
});
```

Ici, vous créez une instance de votre modèle `Tour` en lui passant un objet JavaScript contenant toutes les informations incluses dans le corps de la requête.

La méthode `save()` renvoie une promesse. Ainsi, dans le bloc `then()` , nous renverrons une réponse de réussite avec un code 201 de réussite. Dans le bloc `catch()`, nous renverrons une réponse avec l'erreur générée par Mongoose ainsi qu'un code d'erreur 400.

Documentation:

[Mongoose v8.2.3: Document](https://mongoosejs.com/docs/api/document.html#Document.prototype.save())

Une autre  implémentation de la méthode `createTour` est la suivante:

```jsx
const createTour = async (req, res) => {
    try {
        const newTour = await Tour.create(req.body)

        res.status(201).json({
            status: 'success',
            data: {
                tour: newTour
            }
        })
    }
    catch (err) {
        res.status(400).json({
            status: 'fail',
            message: err

        })
    }
}
```

Cette fois, on n’instancie pas le modèle mais on l’utilise directement avec la méthode [create()](https://mongoosejs.com/docs/api/model.html#Model.create()). Il s’agit d’un raccourci  permettant d'enregistrer un ou plusieurs documents dans la base de données. `MyModel.create(docs)` est équivalent à l’écriture `new MyModel(doc).save()` pour chaque doc dans docs.

[Mongoose v8.2.2: Model](https://mongoosejs.com/docs/api/model.html#Model.create())

## Travail à faire

1. Peupler la base MongoDB avec les données du fichier `/dev/dev-data/tours-simple.json`. Ecrire un script `import-dev-data.js` qui permettra d’importer le contenu du fichier JSON dans notre BD `natours`. Ce script sera exécuté en fonction de deux arguments:
    - `node path/import-dev-data.js --import`
    - `node path/import-dev-data.js --delete`

L’idée est d’utiliser la propriété `process.argv` qui  renvoie un tableau contenant les arguments de ligne de commande passés lors du lancement du processus Node.js.

[Process | Node.js v21.7.1 Documentation](https://nodejs.org/docs/latest/api/process.html#processargv)

1. Continuer l’implémentation de  toutes les opérations CRUD en reprenant ce qu’on a déja implémenté  dans le tp2.
    1. **Récupérer des tours**:  
    - `find()` – retourne tous les tours ;
    - `findOne()` – retourne un seul tour basé sur la fonction de comparaison qu'on lui passe.

    b. **Mettre à jour** et **supprimer** un tour en se basant sur son Id.

2. **Filtrage avancée** :  nous ne nous contentons pas de récupérer tous les tours mais nous souhaitons les filter/trier selon différents critères de recherche (par duration/ratingsAverage/etc.):

Exemples :

Nous souhaitons pouvoir filltrer les tours dont la durée est égale à 5 avec un niveau de difficulté facile, les résultats devront être triés par prix et moyenne des notes.

[**http://localhost:3000/api/v1/tours?duration=5&difficulty=easy&sort=price,ratingsAverage**](http://localhost:3000/api/v1/tours?duration=5&difficulty=easy&sort=price,ratingsAverage)

ou encore ceux dont la difficulté est supérieure ou égale à 5

[http://localhost:3000/api/v1/tours?duration[gte]=5&difficulty=easy&sort=price,ratingsAverage](http://localhost:3000/api/v1/tours?duration%5Bgte%5D=5&difficulty=easy&sort=price,ratingsAverage)

[http://localhost:3000/api/v1/tours~~?duration[gte]=5&difficulty=easy&sort=price,ratingsAvera~~ge&fields=name,duration,price](http://localhost:3000/api/v1/tours?duration%5Bgte%5D=5&difficulty=easy&sort=price,ratingsAverage&fields=name,duration,price)

il faut aussi prendre en compte la pagination :

<http://localhost:3000/api/v1/tours?page=1&limit=3>

d. Créer un alias d’une recherche fréquente en implémentant une nouvelle route  `‘/top-5-cheap’`.

```jsx
tourRouter.route('/top-5-cheap')
    .get(aliasTopTours, getAllToursController)
```

Référez-vous à cette documentation pour ré-implémenter le contrôleur de l’API:

[Mongoose v8.2.2: Queries](https://mongoosejs.com/docs/queries.html)

Pour utiliser les fonctionnalités de filtrage pour différentes entités, l’idée de créer une classe `APIFeatures` qui va permettre de construire progressivement la requête.

Voici la squelette de la classe que vous allez complétez et la réutiliser dans votre contrôleur:

```jsx
class APIfeatures {
    constructor(query, queryString) {
        this.query = query;
        this.queryString = queryString;
    }

    filter() {
        const queryObj = { ...this.queryString };
        console.log(queryObj)
        const excludedFields = ['page', 'sort', 'limit', 'fields'];
        excludedFields.forEach(el => delete queryObj[el]);
        console.log(queryObj)
        // 1B) Advanced filtering for gte/gt/lte/lt
        .............................

        this.query = this.query.find(JSON.parse(queryStr));

        return this;
    }
    sort() {
        if (this.queryString.sort) {
          //sort('price rating')
           ..........
            
        }
        // sort by default
        else {
            this.query = this.query.sort('-createdAt')
        }
        return this
    }

    limitFields() {
        if (this.queryString.fields) {
            ................................
        }
        else {
            this.query.select('-__v');
        }
        return this
    }

    paginate() {
        const page = this.queryString.page * 1 || 1;
        const limit = this.queryString.limit * 1 || 100;
        const skip = (page - 1) * limit
        this.query = this.query.skip(skip).limit(limit)
        return this
    }
}

...................
```

1. Implémentez une nouvelle route `GET /tour-stats` qui retourne des statistiques permettant d'avoir une vision analytique des données des tours stockées dans la base de données.

    L'idée est d'agréger ou de transformer les données selon plusieurs critères en utilisant différentes opérations d’agrégation de MongoDB. En d'autres termes, vous devez définir une série d'opérations - un **pipeline d'agrégation** - que la collection va traverser.

    ![alt text](assets/image2.png)

    [Aggregation Pipeline](https://www.mongodb.com/docs/manual/core/aggregation-pipeline/)

    Par exemple, cette nouvelle route devra retourner tous les tours dont la note moyenne est supérieure à 4.5, groupés par niveau de difficulté. Vous calculerez pour chaque groupe de niveau : la note moyenne, le nombre de notes, le prix minimum, maximum et moyen.

    ```jsx
    const getToursStats = async (req, res) => {
        try {
            const stats = await Tour.aggregate([
                .................................................
                .................................................
                .................................................
                .................................................
            ])
            res.status(200).json({
                status: "success",
                data: stats
            });
        }
        catch (err) {
            res.status(404).json({
                status: "fail",
                message: err
            });
        }
    
    }
    ```

1. Mettez en place une nouvelle route `GET /monthly-plan/:year`. Elle permet de récupérer et d'agréger les départs de tournée pour chaque mois de l'année spécifiée, puis renvoie les résultats triés par le nombre de départs de tournée par mois. En retour, nous aurons le résultat suivant:
