package packControleur;

import packModele.Promotion;

public abstract class AbstractControleur {
    protected Promotion p;

    public AbstractControleur(Promotion p) {
        this.p = p;
    }
}
