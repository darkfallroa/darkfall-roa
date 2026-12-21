// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhd
extends bk {
    private final ezj dQS;
    private final int dG;

    public dhd(hvn hvn2, ezj ezj2, int n2) {
        super(hvn2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public dhd(dhd dhd2) {
        this(dhd2.apJ(), dhd2.dQS, dhd2.dG);
    }

    public hvn apJ() {
        return (hvn)this.bLE();
    }

    @Override
    protected final int aw() {
        return this.dQS.getInteger(this.dG);
    }

    @Override
    protected final void n(int n2) {
        this.dQS.aR(this.dG, n2);
    }
}

