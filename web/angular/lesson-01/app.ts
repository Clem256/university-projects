import { Voiture } from "./voiture";
import { Course } from "./course";

const v1 = new Voiture("verte");
const v2 = new Voiture("rouge");

const course1 = new Course("Lyon", []);

course1.ajouterVoiture(v1);
course1.ajouterVoiture(v2);
course1.toString();