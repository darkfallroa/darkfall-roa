// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cuy
extends lqt {
    public final ezj dQS;
    public final int dG;

    public cuy(bu bu2, ezj ezj2, int n2) {
        super(bu2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public cuy(cuy cuy2) {
        this(cuy2.ajM(), cuy2.dQS, cuy2.dG);
    }

    public final bu ajM() {
        return (bu)this.bLE();
    }

    @Override
    protected final boolean ajN() {
        return this.dQS.getBoolean(this.dG);
    }

    @Override
    protected final void eT(boolean bl2) {
        this.dQS.setBoolean(this.dG, bl2);
    }
}

