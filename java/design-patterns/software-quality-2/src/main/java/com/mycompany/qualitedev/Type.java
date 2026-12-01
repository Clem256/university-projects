package com.mycompany.qualitedev.type;

import com.mycompany.qualitedev.PokemonType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe représentant un type de Pokémon et ses affinités (forces, faiblesses,
 * immunités).
 */
public final class Type {

    private PokemonType type;
    private List<PokemonType> fortcontre;
    private List<PokemonType> faibleContre;
    private List<PokemonType> ImmuniséeContre;
    private PokemonType t1;
    private PokemonType t2;
    private PokemonType t3;
    private PokemonType t4;

    /**
     * Constructeur de la classe Type prenant un type de Pokémon ainsi que ses
     * listes de forces, faiblesses et immunités.
     *
     * @param type Le type de Pokémon.
     * @param fortcontre Les types contre lesquels ce type est fort.
     * @param faibleContre Les types contre lesquels ce type est faible.
     * @param ImmuniséeContre Les types contre lesquels ce type est immunisé.
     */
    public Type(PokemonType type, List<PokemonType> fortcontre, List<PokemonType> faibleContre, List<PokemonType> ImmuniséeContre) {
        this.type = type;
        this.fortcontre = fortcontre;
        this.faibleContre = faibleContre;
        this.ImmuniséeContre = ImmuniséeContre;
    }

    /**
     * Constructeur de la classe Type prenant quatre types de Pokémon.
     *
     * @param t1 Premier type de Pokémon.
     * @param t2 Deuxième type de Pokémon.
     * @param t3 Troisième type de Pokémon.
     * @param t4 Quatrième type de Pokémon.
     */
    public Type(PokemonType t1, PokemonType t2, PokemonType t3, PokemonType t4) {
        this.t1 = t1;
        this.t2 = t2;
        this.t3 = t3;
        this.t4 = t4;
        comparePokemonTypes();
    }

    /**
     * Compare les types de Pokémon passés au constructeur et affiche leurs
     * affinités.
     */
    public void comparePokemonTypes() {
        List<Type> affinities = getAffinities();

        System.out.println("Comparaison de type: " + t1 + ", " + t2 + ", " + t3 + ", " + t4);

        for (Type affinity : affinities) {
            if (affinity.getType() == t1 || affinity.getType() == t2 || affinity.getType() == t3 || affinity.getType() == t4) {
                System.out.println("Type: " + affinity.getType());
                System.out.println("Fort contre: " + affinity.getFortcontre());
                System.out.println("Faible contre: " + affinity.getFaibleContre());
                System.out.println("Immunisée à: " + affinity.getImmuniséeContre());
            }
        }
    }

    @Override
    public String toString() {
        return "Type: " + type + ", Strong Against: " + fortcontre + ", Weak Against: " + faibleContre + ", Immune Against: " + ImmuniséeContre;
    }

    /**
     * Génère et retourne une liste des affinités entre les types de Pokémon.
     *
     * @return Une liste de types de Pokémon avec leurs affinités.
     */
    public ArrayList<Type> getAffinities() {
        ArrayList<Type> affinité = new ArrayList<>();

        affinité.add(new Type(PokemonType.FEU, Arrays.asList(PokemonType.PLANTE, PokemonType.INSECTE, PokemonType.GLACE, PokemonType.ACIER), Arrays.asList(PokemonType.EAU, PokemonType.ROCHE, PokemonType.DRAGON), Arrays.asList()));
        affinité.add(new Type(PokemonType.EAU, Arrays.asList(PokemonType.FEU, PokemonType.ROCHE, PokemonType.SOL), Arrays.asList(PokemonType.PLANTE, PokemonType.ELECTRIQUE), Arrays.asList()));
        affinité.add(new Type(PokemonType.PLANTE, Arrays.asList(PokemonType.EAU, PokemonType.SOL, PokemonType.ROCHE), Arrays.asList(PokemonType.FEU, PokemonType.GLACE, PokemonType.POISON, PokemonType.VOL, PokemonType.INSECTE), Arrays.asList()));
        affinité.add(new Type(PokemonType.ELECTRIQUE, Arrays.asList(PokemonType.EAU, PokemonType.VOL), Arrays.asList(PokemonType.PLANTE, PokemonType.SOL, PokemonType.DRAGON), Arrays.asList()));
        affinité.add(new Type(PokemonType.GLACE, Arrays.asList(PokemonType.PLANTE, PokemonType.SOL, PokemonType.DRAGON, PokemonType.VOL), Arrays.asList(PokemonType.FEU, PokemonType.ACIER, PokemonType.COMBAT, PokemonType.ROCHE), Arrays.asList()));
        affinité.add(new Type(PokemonType.ROCHE, Arrays.asList(PokemonType.FEU, PokemonType.GLACE, PokemonType.VOL, PokemonType.INSECTE), Arrays.asList(PokemonType.EAU, PokemonType.PLANTE, PokemonType.COMBAT, PokemonType.SOL, PokemonType.ACIER), Arrays.asList()));
        affinité.add(new Type(PokemonType.SOL, Arrays.asList(PokemonType.FEU, PokemonType.ELECTRIQUE, PokemonType.POISON, PokemonType.ROCHE, PokemonType.ACIER), Arrays.asList(PokemonType.EAU, PokemonType.PLANTE, PokemonType.GLACE), Arrays.asList(PokemonType.ELECTRIQUE)));
        affinité.add(new Type(PokemonType.COMBAT, Arrays.asList(PokemonType.NORMAL, PokemonType.GLACE, PokemonType.ROCHE, PokemonType.TENEBRES, PokemonType.ACIER), Arrays.asList(PokemonType.PSY, PokemonType.VOL, PokemonType.FEE), Arrays.asList()));
        affinité.add(new Type(PokemonType.PSY, Arrays.asList(PokemonType.COMBAT, PokemonType.POISON), Arrays.asList(PokemonType.INSECTE, PokemonType.SPECTRE, PokemonType.TENEBRES), Arrays.asList(PokemonType.SPECTRE, PokemonType.TENEBRES)));
        affinité.add(new Type(PokemonType.SPECTRE, Arrays.asList(PokemonType.PSY, PokemonType.SPECTRE), Arrays.asList(PokemonType.TENEBRES), Arrays.asList(PokemonType.NORMAL, PokemonType.COMBAT)));
        affinité.add(new Type(PokemonType.DRAGON, Arrays.asList(PokemonType.DRAGON), Arrays.asList(PokemonType.ACIER, PokemonType.FEE), Arrays.asList()));
        affinité.add(new Type(PokemonType.TENEBRES, Arrays.asList(PokemonType.PSY, PokemonType.SPECTRE), Arrays.asList(PokemonType.COMBAT, PokemonType.INSECTE, PokemonType.FEE), Arrays.asList(PokemonType.PSY)));
        affinité.add(new Type(PokemonType.ACIER, Arrays.asList(PokemonType.GLACE, PokemonType.ROCHE, PokemonType.FEE), Arrays.asList(PokemonType.FEU, PokemonType.COMBAT, PokemonType.SOL), Arrays.asList(PokemonType.POISON)));
        affinité.add(new Type(PokemonType.FEE, Arrays.asList(PokemonType.COMBAT, PokemonType.DRAGON, PokemonType.TENEBRES), Arrays.asList(PokemonType.POISON, PokemonType.ACIER, PokemonType.FEU), Arrays.asList(PokemonType.DRAGON)));
        affinité.add(new Type(PokemonType.INSECTE, Arrays.asList(PokemonType.PLANTE, PokemonType.PSY, PokemonType.TENEBRES), Arrays.asList(PokemonType.FEU, PokemonType.VOL, PokemonType.ROCHE), Arrays.asList()));
        affinité.add(new Type(PokemonType.POISON, Arrays.asList(PokemonType.PLANTE, PokemonType.FEE), Arrays.asList(PokemonType.SOL, PokemonType.PSY), Arrays.asList()));
        affinité.add(new Type(PokemonType.VOL, Arrays.asList(PokemonType.PLANTE, PokemonType.COMBAT, PokemonType.INSECTE), Arrays.asList(PokemonType.ELECTRIQUE, PokemonType.GLACE, PokemonType.ROCHE), Arrays.asList(PokemonType.SOL)));
        affinité.add(new Type(PokemonType.NORMAL, Arrays.asList(), Arrays.asList(PokemonType.COMBAT), Arrays.asList(PokemonType.SPECTRE)));

        return affinité;
    }

    /**
     * Liste getter/setter
     *
     * @return
     */
    public PokemonType getType() {
        return type;
    }

    public List<PokemonType> getFortcontre() {
        return fortcontre;
    }

    public List<PokemonType> getFaibleContre() {
        return faibleContre;
    }

    public List<PokemonType> getImmuniséeContre() {
        return ImmuniséeContre;
    }

    public PokemonType getT1() {
        return t1;
    }

    public PokemonType getT2() {
        return t2;
    }

    public PokemonType getT3() {
        return t3;
    }

    public PokemonType getT4() {
        return t4;
    }

}
