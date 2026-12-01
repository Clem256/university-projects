export class Voiture {
    #couleur = "rouge";

    constructor(couleur: string) {
        this.#couleur = couleur;
    }

    toString(){
        console.log(`La couleur de la voiture est ${this.#couleur}`);
    }
}