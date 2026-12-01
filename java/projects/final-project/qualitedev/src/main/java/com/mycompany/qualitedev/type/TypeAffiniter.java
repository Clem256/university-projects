package com.mycompany.qualitedev.type;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TypeAffiniter {
    public enum PokemonType {
        FEU, EAU, PLANTE, ELECTRIQUE, GLACE, ROCHE, SOL, COMBAT, PSY, SPECTRE, DRAGON, TENEBRES, ACIER, FEE, INSECTE, POISON, VOL, NORMAL
    }

    private PokemonType type;
    private List<PokemonType> strongAgainst;
    private List<PokemonType> weakAgainst;
    private List<PokemonType> immuneAgainst;
    private PokemonType t1;
    private PokemonType t2;
    private PokemonType t3;
    private PokemonType t4;

    public TypeAffiniter(PokemonType type, List<PokemonType> strongAgainst, List<PokemonType> weakAgainst, List<PokemonType> immuneAgainst) {
        this.type = type;
        this.strongAgainst = strongAgainst;
        this.weakAgainst = weakAgainst;
        this.immuneAgainst = immuneAgainst;
    }

    public TypeAffiniter(PokemonType t1, PokemonType t2, PokemonType t3, PokemonType t4) {
        this.t1 = t1;
        this.t2 = t2;
        this.t3 = t3;
        this.t4 = t4;
        comparePokemonTypes();
    }

    public void comparePokemonTypes() {
        List<TypeAffiniter> affinities = getAffinities();

        System.out.println("Comparing types: " + t1 + ", " + t2 + ", " + t3 + ", " + t4);

        for (TypeAffiniter affinity : affinities) {
            if (affinity.getType() == t1 || affinity.getType() == t2 || affinity.getType() == t3 || affinity.getType() == t4) {
                System.out.println("Type: " + affinity.getType());
                System.out.println("Strong Against: " + affinity.getStrongAgainst());
                System.out.println("Weak Against: " + affinity.getWeakAgainst());
                System.out.println("Immune Against: " + affinity.getImmuneAgainst());
            }
        }
    }

    public PokemonType getType() {
        return type;
    }

    public List<PokemonType> getStrongAgainst() {
        return strongAgainst;
    }

    public List<PokemonType> getWeakAgainst() {
        return weakAgainst;
    }

    public List<PokemonType> getImmuneAgainst() {
        return immuneAgainst;
    }

    @Override
    public String toString() {
        return "Type: " + type + ", Strong Against: " + strongAgainst + ", Weak Against: " + weakAgainst + ", Immune Against: " + immuneAgainst;
    }

    /**
     * fonction qui permet de déterminer les forces , faiblesses et immunités en fonction des types du pokemon
     * @return
     */
    public ArrayList<TypeAffiniter> getAffinities() {
        ArrayList<TypeAffiniter> affinities = new ArrayList<>();

        affinities.add(new TypeAffiniter(PokemonType.FEU, Arrays.asList(PokemonType.PLANTE, PokemonType.INSECTE, PokemonType.GLACE, PokemonType.ACIER), Arrays.asList(PokemonType.EAU, PokemonType.ROCHE, PokemonType.DRAGON), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.EAU, Arrays.asList(PokemonType.FEU, PokemonType.ROCHE, PokemonType.SOL), Arrays.asList(PokemonType.PLANTE, PokemonType.ELECTRIQUE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.PLANTE, Arrays.asList(PokemonType.EAU, PokemonType.SOL, PokemonType.ROCHE), Arrays.asList(PokemonType.FEU, PokemonType.GLACE, PokemonType.POISON, PokemonType.VOL, PokemonType.INSECTE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.ELECTRIQUE, Arrays.asList(PokemonType.EAU, PokemonType.VOL), Arrays.asList(PokemonType.PLANTE, PokemonType.SOL, PokemonType.DRAGON), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.GLACE, Arrays.asList(PokemonType.PLANTE, PokemonType.SOL, PokemonType.DRAGON, PokemonType.VOL), Arrays.asList(PokemonType.FEU, PokemonType.ACIER, PokemonType.COMBAT, PokemonType.ROCHE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.ROCHE, Arrays.asList(PokemonType.FEU, PokemonType.GLACE, PokemonType.VOL, PokemonType.INSECTE), Arrays.asList(PokemonType.EAU, PokemonType.PLANTE, PokemonType.COMBAT, PokemonType.SOL, PokemonType.ACIER), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.SOL, Arrays.asList(PokemonType.FEU, PokemonType.ELECTRIQUE, PokemonType.POISON, PokemonType.ROCHE, PokemonType.ACIER), Arrays.asList(PokemonType.EAU, PokemonType.PLANTE, PokemonType.GLACE), Arrays.asList(PokemonType.ELECTRIQUE)));
        affinities.add(new TypeAffiniter(PokemonType.COMBAT, Arrays.asList(PokemonType.NORMAL, PokemonType.GLACE, PokemonType.ROCHE, PokemonType.TENEBRES, PokemonType.ACIER), Arrays.asList(PokemonType.PSY, PokemonType.VOL, PokemonType.FEE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.PSY, Arrays.asList(PokemonType.COMBAT, PokemonType.POISON), Arrays.asList(PokemonType.INSECTE, PokemonType.SPECTRE, PokemonType.TENEBRES), Arrays.asList(PokemonType.SPECTRE, PokemonType.TENEBRES)));
        affinities.add(new TypeAffiniter(PokemonType.SPECTRE, Arrays.asList(PokemonType.PSY, PokemonType.SPECTRE), Arrays.asList(PokemonType.TENEBRES), Arrays.asList(PokemonType.NORMAL, PokemonType.COMBAT)));
        affinities.add(new TypeAffiniter(PokemonType.DRAGON, Arrays.asList(PokemonType.DRAGON), Arrays.asList(PokemonType.ACIER, PokemonType.FEE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.TENEBRES, Arrays.asList(PokemonType.PSY, PokemonType.SPECTRE), Arrays.asList(PokemonType.COMBAT, PokemonType.INSECTE, PokemonType.FEE), Arrays.asList(PokemonType.PSY)));
        affinities.add(new TypeAffiniter(PokemonType.ACIER, Arrays.asList(PokemonType.GLACE, PokemonType.ROCHE, PokemonType.FEE), Arrays.asList(PokemonType.FEU, PokemonType.COMBAT, PokemonType.SOL), Arrays.asList(PokemonType.POISON)));
        affinities.add(new TypeAffiniter(PokemonType.FEE, Arrays.asList(PokemonType.COMBAT, PokemonType.DRAGON, PokemonType.TENEBRES), Arrays.asList(PokemonType.POISON, PokemonType.ACIER, PokemonType.FEU), Arrays.asList(PokemonType.DRAGON)));
        affinities.add(new TypeAffiniter(PokemonType.INSECTE, Arrays.asList(PokemonType.PLANTE, PokemonType.PSY, PokemonType.TENEBRES), Arrays.asList(PokemonType.FEU, PokemonType.VOL, PokemonType.ROCHE), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.POISON, Arrays.asList(PokemonType.PLANTE, PokemonType.FEE), Arrays.asList(PokemonType.SOL, PokemonType.PSY), Arrays.asList()));
        affinities.add(new TypeAffiniter(PokemonType.VOL, Arrays.asList(PokemonType.PLANTE, PokemonType.COMBAT, PokemonType.INSECTE), Arrays.asList(PokemonType.ELECTRIQUE, PokemonType.GLACE, PokemonType.ROCHE), Arrays.asList(PokemonType.SOL)));
        affinities.add(new TypeAffiniter(PokemonType.NORMAL, Arrays.asList(), Arrays.asList(PokemonType.COMBAT), Arrays.asList(PokemonType.SPECTRE)));

        return affinities;
    }


}
