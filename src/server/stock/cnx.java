// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cnx
extends bwk {
    private final ezj dQS;
    private final int dG;

    public cnx(jmc jmc2, ezj ezj2, int n2) {
        super(jmc2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public cnx(cnx cnx2) {
        this(cnx2.aig(), cnx2.dQS, cnx2.dG);
    }

    public jmc aig() {
        return (jmc)this.bLE();
    }

    @Override
    protected final long HN() {
        return this.dQS.getLong(this.dG);
    }

    @Override
    protected final void f(long l2) {
        this.dQS.setLong(this.dG, l2);
    }
}

