// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gje
extends bnf {
    private ezj dQS;
    private final int dG;

    public gje(bxf bxf2, ezj ezj2, int n2) {
        super(bxf2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public gje(gje gje2) {
        this(gje2.beQ(), gje2.dQS, gje2.dG);
    }

    public bxf beQ() {
        return (bxf)this.bLE();
    }

    @Override
    protected final double dW() {
        return this.dQS.getDouble(this.dG);
    }

    @Override
    protected final void h(double d2) {
        this.dQS.setDouble(this.dG, d2);
    }
}

