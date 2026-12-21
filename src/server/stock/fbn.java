// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fbn
extends fcz {
    public final ezj fUp;
    public final int dG;

    public fbn(cea cea2, ezj ezj2, int n2) {
        super(cea2);
        this.fUp = ezj2;
        this.dG = n2;
    }

    public fbn(fbn fbn2) {
        this(fbn2.aMf(), fbn2.fUp, fbn2.dG);
    }

    public final cea aMf() {
        return (cea)this.bLE();
    }

    @Override
    protected final String any() {
        return (String)this.fUp.getObject(this.dG);
    }

    @Override
    protected final void gn(String string) {
        this.fUp.setObject(this.dG, string);
    }
}

