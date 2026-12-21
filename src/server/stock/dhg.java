// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhg
extends iqv {
    private final ezj dQS;
    private final int dG;

    public dhg(jjc jjc2, ezj ezj2, int n2) {
        super(jjc2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public dhg(dhg dhg2) {
        this(dhg2.apK(), dhg2.dQS, dhg2.dG);
    }

    public jjc apK() {
        return (jjc)this.bLE();
    }

    @Override
    protected final float apL() {
        return this.dQS.getFloat(this.dG);
    }

    @Override
    protected final void eP(float f2) {
        this.dQS.setFloat(this.dG, f2);
    }
}

