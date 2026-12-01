import { Voiture } from "./voiture";

export class Course {
    #nom: string;
    #tabVoiture: Voiture[] = [];

    constructor(nom: string, tabVoiture: Voiture[]) {
        this.#nom = nom;
        this.#tabVoiture = tabVoiture;
    }

    ajouterVoiture(voiture: Voiture) {
        this.#tabVoiture.push(voiture);
    }

    toString() {
        console.log(
            `La course ${this.#nom} a pour voitures : ${this.#tabVoiture.map(v => v.toString()).join(", ")}`
        );
    }
}