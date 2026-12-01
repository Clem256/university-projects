# TP 1 : Introduction aux Modules de Base Node.js

Ce projet regroupe les exercices du premier TP portant sur la manipulation des modules natifs de **Node.js** (v18+). L'objectif est de comprendre le fonctionnement asynchrone de Node.js, la gestion du système de fichiers, les flux de données (streams) et la création d'un serveur HTTP sans framework.

## Installation & Configuration

1. **Prérequis** : Assurez-vous d'avoir [Node.js](https://nodejs.org/) installé sur votre machine.
2. **Initialisation** :

```bash
   npm install
```

## Structure du projet

Voici la structure du répertoire:

* **`index.js`** : Point d'entrée principal de l'application.
* **`txt/`** : Dossier contenant les fichiers texte d'entrée et de sortie.
* **`dev-data/`** : Répertoire contenant les données JSON brutes.
* **`templates/`** : Contient les fichiers HTML utilisés par le serveur web.

---

## 1. File System (`fs` & `fs/promises`)

* **Asynchronisme** : Passage de la lecture synchrone (bloquante) à la lecture asynchrone (non-bloquante).
* **Modernisation** : Utilisation de `async/await` avec le module `node:fs/promises`.
* **Métadonnées** : Analyse des propriétés des fichiers (récupération de la taille et distinction Fichier/Répertoire).

### 1.1 - Lecture et écriture synchrone

* En utilisant la méthode `fs.readFileSync()`, écrire un code pour lire le contenu du fichier `./txt/input.txt` et l’afficher sur la console.
* En utilisant la méthode `fs.writeFileSync()` [2], écrire dans le fichier `./txt/output.txt` le contenu de la variable `textOut` définie comme suit :

```javascript
const textOut = `This is what we know about ${textIn}. Created on ${new Date().toLocaleDateString()} \n`;
```

### 1.2 - Utilisation d'appels asynchrones

a. Tester la méthode asynchrone [`fs.readFile()`](https://nodejs.org/api/fs.html#fsreadfilepath-options-callback) pour lire le fichier `./txt/start.txt` et afficher son contenu sur la console.

b. Réécrire le code synchrone ci-dessous en utilisant une gestion asynchrone des entrées/sorties (I/O).

```javascript
import fs from 'node:fs'

const fileName = fs.readFileSync('txt/start.txt', 'utf-8');

const textIn = fs.readFileSync(`./txt/${fileName}.txt`, { encoding: 'utf-8' })

const textOut = `This is what we know about ${textIn}. Created on ${new Date().toLocaleDateString()} \n`

fs.writeFileSync('./txt/output.txt', textOut)
```

### 1.3 - Utilisation de Promesses

Réécrivez votre code en utilisant les méthodes du module [`fs/promises`](https://nodejs.org/api/fs.html#fspromisesreadfilepath-options) proposé récemment par Node.js et basé sur la notion de promesses.

## 2. Path & URL

* **Contextualisation** : Gestion robuste des chemins de fichiers en utilisant `import.meta.url`.
* **Portabilité** : Utilisation de `path.join()` pour garantir la compatibilité entre les différents systèmes d'exploitation (Windows, Linux, macOS).

Ecrire une fonction pour lister l’ensemble des fichiers et répertoires se trouvant dans votre dossier de travail. Pour chaque élément, on indiquera s’il s’agit d’un fichier ou d’un répertoire (F/D) puis on affichera son nom puis sa taille (en octets et uniquement pour les fichiers).

`//Exemple d’affichage`

`F - correction-tp1.js - 2325 octets
    D - dev-data
    F - index-1.js - 6051 octets
    F - index.js - 5257 octets
    F - [moby.md](http://moby.md/) - 1256532 octets
    D - node_modules
    F - package-lock.json - 28608 octets
    F - package.json - 293 octets
    D - templates
    D - txt`

Vous pouvez commencez par tester l’utilité de ces instructions pour comprendre comment construire les paths. Vous avez besoin de deux nouvelles librairies Node [`url`](https://nodejs.org/api/url.html) et [`path`](https://nodejs.org/api/path.html)

```javascript
import { fileURLToPath } from 'node:url'
import { dirname, join } from 'node:path'

console.log(import.meta.url)
console.log(fileURLToPath(import.meta.url))
console.log(dirname(fileURLToPath(import.meta.url)))

const directory = dirname(fileURLToPath(import.meta.url))
const content = await fs.readFile(join(directory, './txt/input.txt'))
console.log(content)
```

## 3. Streams & Pipelines

* **Optimisation** : Lecture et écriture de fichiers volumineux par morceaux (**chunks**) pour préserver la mémoire vive.
* **Transformation** : Utilisation de `zlib` pour la compression de fichiers en temps réel.
* **Fiabilité** : Implémentation de `stream/promises` pour une gestion sécurisée et propre des flux de données.

En Node.js, un **stream** est un objet qui permet de lire ou d'écrire des données de manière continue et efficace. Plutôt que de charger un fichier ou une réponse HTTP en mémoire, les streams permettent de traiter les données par petits morceaux (« chunks »), réduisant ainsi l'utilisation de la mémoire et améliorant les performances.

Il existe quatre types de streams en Node.js :

1. **Readable Streams** (*flux de lecture*) : Permettent de lire des données.
2. **Writable Streams** (*flux d'écriture*) : Permettent d'écrire des données.
3. **Duplex Streams** (*flux duplex*) : Permettent à la fois la lecture et l'écriture.
4. **Transform Streams** (*flux de transformation*) : Permettent de modifier les données en transit.

💡

Les streams en nodejs sont des instances de la classe `EventEmitter`.  Pour chaque type de stream, on a une liste d’événements et de méthodes comme indiqué dans ce tableau:

| Type de Stream | Description | Événements principaux | Méthodes principales | Exemples |
| --- | --- | --- | --- | --- |
| **Readable Stream** | Permet de lire des données | `data`, `end`, `error` | `read()`, `pipe()` | Lecture d'un fichier avec `fs.createReadStream()` |
| **Writable Stream** | Permet d'écrire des données | `drain`, `finish` | `write()`, `end()` | Écriture dans un fichier avec `fs.createWriteStream()` |
| **Duplex Stream** | Combine lecture et écriture | `data`, `end`, `error`, `drain`, `finish` | `read()`, `write()`, `pipe()` | Socket réseau avec `net.Socket` |
| **Transform Stream** | Modifie les données en transit | `data`, `end`, `error` | `read()`, `write()`, `pipe()` | Compression avec `zlib.createGzip()` |

### 3.1 - Lire un fichier en contrôlant la taille des chunks

Il est possible de contrôler la taille des morceaux de données (chunks) lors de la lecture d'un fichier en utilisant l'option `highWaterMark`.

```javascript
import fs from 'fs';

const filePath = '...';
const chunkSize = 1024; // 1 Ko

const readStream = fs.createReadStream(filePath, { encoding: 'utf8', highWaterMark: chunkSize });

readStream.on('data', chunk => {
    console.log(`Chunk reçu (${chunk.length} caractères) :`, chunk);
});

readStream.on('end', () => {
    console.log('Lecture terminée.');
});

readStream.on('error', err => {
    console.error('Erreur de lecture :', err);
});
```

### 3.2 - Écriture dans un fichier avec un Writable Stream

Voici un exemple d'écriture dans un fichier en utilisant un Writable Stream :

```javascript
const writeStream = fs.createWriteStream('output.txt');

writeStream.write('Première ligne de texte.\n');
writeStream.write('Deuxième ligne de texte.\n');
writeStream.end();

writeStream.on('finish', () => {
    console.log('Ecriture terminée.');
});

writeStream.on('error', err => {
    console.error('Erreur:', err);
});
```

### 3.3 - Utilisation des Pipes

Les **pipes** permettent de transmettre facilement les données d'un `Readable Stream` vers un `Writable Stream` comme le montre l’exemple suivant:

```javascript
import { createReadStream, createWriteStream } from 'fs';

const readStream = createReadStream('source.txt');
const writeStream = createWriteStream('destination.txt');

readStream.pipe(writeStream);
```

### 3.4 - Les Transform Streams

Un **Transform Stream** est un type spécial de **Duplex Stream** qui **transforme les données qui passent à travers le flux avant de les transmettre à la sortie**.

#### Exemple

```javascript
import { createReadStream, createWriteStream } from 'node:fs';
import { createGzip } from 'node:zlib';
import path from 'node:path';

const pathFile = path.join(process.cwd(), './dev-data/data.json');
const pathFile2 = path.join(process.cwd(), './dev-data/data.json.gz');
const readStream = createReadStream(pathFile);
const writeStream = createWriteStream(pathFile2);
const gzip = createGzip(); 
// createGzip() crée un Transform Stream qui compresse les données avec l’algorithme gzip.

readStream.pipe(gzip).pipe(writeStream); 
//On peut écrire 
// await pipeline(readStream, gzip, writeStream);
```

### 3.5 - Utilisation de `pipeline` de `stream/promises`

La fonction `pipeline` de `stream/promises` permet de gérer les flux de données de manière plus propre et plus sûre. Elle assure automatiquement la gestion des erreurs et la fermeture des streams tel que le montre l’exemple suivant:

```javascript
import fs from 'fs';
import { pipeline } from 'stream/promises';
import { Transform } from 'stream';

// Création d'un Transform Stream pour mettre en majuscules
const upperCaseTransform = new Transform({
   transform(chunk, encoding, callback) {
   this.push(chunk.toString().toUpperCase()); // Transformation en majuscules
   callback(); // Signal que la transformation est terminée
   }
});

async function processFile(inputPath, outputPath) {
try {

const readStream = fs.createReadStream(inputPath, { encoding: 'utf8' });
const writeStream = fs.createWriteStream(outputPath);
    
    await pipeline(readStream, upperCaseTransform, writeStream);

    console.log(`Fichier transformé avec succès : ${outputPath}`);
} catch (error) {
    console.error(` Erreur lors du traitement du fichier : ${error.message}`);
}
}

processFile('input.txt', 'output.txt');
```

## 3.6 - Exercice : Télécharger et lire un fichier avec gestion des chunks

Ecrire un code permettant de télécharger un fichier texte volumineux depuis Internet, le stocke dans un fichier local et affiche son contenu chunk par chunk.

1. **Téléchargement du fichier** :
    * Vous pouvez utiliser `fetch()` pour récupèrer le fichier depuis l'URL suivante <https://github.com/brannondorsey/naive-hashcat/releases/download/data/rockyou.txt>
    * `pipeline(response.body, fileStream)` écrit les données en continu sans tout charger en mémoire.
2. **Lecture et affichage des chunks** :
    * `highWaterMark: 1024` définit une taille de chunk de **1 Ko**.
    * Chaque chunk est affiché avec sa taille pour observer le découpage des données.

## 4. Serveur HTTP

Objectifs pédagogiques:

* **Architecture Native** : Création d'un serveur web sans framework externe.
* **Routage** : Gestion de routes simples comme `/`, `/api`, et `/product`.
* **Templating Dynamique** : Mise en place d'un système d'injection de données JSON dans le HTML via des placeholders personnalisés (ex: `{%PLACEHOLDER%}`).

Nous souhaitons créer une première application Web en NodeJS (*from scratch* avec les modules de base et **sans l’utilisation d’un framework tel qu’Express**). Node.js permet de créer des serveurs web grâce à son module natif `http`. Ce module nous donne la possibilité de gérer les requêtes et les réponses HTTP sans avoir besoin d'un serveur externe comme Apache ou Nginx.

4.1. Vous disposez d’un fichier de données JSON `./dev-data/data.json` comprenant 4 objets. Commencez par récupérer ces objets avec la méthode`readFile()` (utilisez la version avec les promesses). Afficher ces données sur la console.
4.2. Mettre en place un serveur web capable d’écouter les requêtes sur un port précis, de traiter ces requêtes et de renvoyer des réponses adaptées (e.g., texte, HTML, JSON, etc.).

```javascript
import http from 'node:http';

const server = http.createServer()
server.on('request', (req, res) => {
    res.writeHead(200, { 'Content-Type': 'text / plain' });
    res.end('Hello from the server')
})
server.listen(8000, '127.0.0.1', () => {
    console.log('Listening to requests on port 8000')
})

/* 2ème méthode d'écriture du code
const server = http.createServer((req, res) => {
    res.writeHead(200, { 'Content-Type': 'text / plain' });
    res.end('Hello from the server')
})
*/
/*La méthode createServer()reçoit une fonction callback qui a deux paramètres 
(req, res). Sachez que req représente l’objet requête (request) et 
res représente l’objet réponse (response). */
```

4.3. Modifiez votre code en définissant quelques routes (pour la navigation); par exemple la route ‘`/api`’ qui permet d’afficher les données JSON (récupérées du fichier) sur le navigateur.

```javascript
const server = http.createServer((req, res) => {
    const pathname = req.url
    console.log(pathname)
    if (pathname === '/') {
        res.writeHead(200, { 'Content-Type': 'text/html' });
        res.end('<h1>Nothing to display</h1>');
    }
    if (pathname === '/api') {
        res.writeHead(200, { 'Content-Type': 'application / json' });
        res.end(content);
    }
})
```

4.4. Dans le répertoire ‘`./templates`’, deux fichiers HTML : le premier permet d’afficher tous les produits et le second un produit.

* Il faudra rendre ces *templates* dynamique en utilisant des *placeholders* au lieu de marquer les caractéristiques (nom, prix, quantité, etc.) des produits en dur. Par exemple, `{%PRODUCTNAME%}`
* Pour vous guider, utilisez cette fonction qui vous permettra de substituer les *placeholders* par les informations du produit :

```jsx
export function replaceTemplate(temp, product) {
  let output = temp.replace(/{%PRODUCTNAME%}/g, product.productName);
  output = output.replace(/{%IMAGE%}/g, product.image);
  output = output.replace(/{%PRICE%}/g, product.price);
  output = output.replace(/{%FROM%}/g, product.from);
  output = output.replace(/{%NUTRIENTS%}/g, product.nutrients);
  output = output.replace(/{%QUANTITY%}/g, product.quantity);
  output = output.replace(/{%DESCRIPTION%}/g, product.description);
  output = output.replace(/{%ID%}/g, product.id);

  if (!product.organic) output = output.replace(/{%NOT_ORGANIC%}/g, 'not-organic');
  return output;
}
```
