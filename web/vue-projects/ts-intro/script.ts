//const a = 2;
//const b = a.toLowerCase();
let nombre : number[] = [];
nombre.push(42);
// nombre.push('toto'); marche pas car on met un string dans un tableau de number
const person :{
    firstname ?: string,
    lastname : string,
} = {
    lastname : "Dupont",
}
person.firstname = "Jean";
// person.prenom = "Hervé"; marche pas vu que prénon n'existe pas

// type any existe mais ne pas l'utilisé , cela marche
//let v: any = 2;
//v = 'hello';
//const n : number = v;
//mais il vaut mieux utiliser unknown
let v: unknown = 2;
let n : number = 0;
v = ('hello'); //compile
// n = v; //erreur de compilation
if (typeof v === "number") n = v; // compile

//function doit donner le type des params / fonction
function sayHello(name : String , surname : String): void{
    console.log(`hello ${name}!`);
}

// interface

interface Personne {
    readonly id : string;
    nom : string;
    prenom : string;
}

function nom_complet(p:Personne){
    //p.id = '0'; //erreur de compilation vu que id est en readonly
    return `${p.nom} ${p.prenom}`;
}

console.log(nom_complet({ id : '0' , prenom : 'Tom' , nom : 'Pouce'}))