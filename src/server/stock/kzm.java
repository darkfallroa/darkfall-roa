// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kzm
extends jt {
    private final ezj dQS;
    private final int dG;

    public kzm(gcj gcj2, ezj ezj2, int n2) {
        super(gcj2);
        this.dQS = ezj2;
        this.dG = n2;
    }

    public kzm(kzm kzm2) {
        this(kzm2.ciO(), kzm2.dQS, kzm2.dG);
    }

    public gcj ciO() {
        return (gcj)this.bLE();
    }

    @Override
    protected final Enum gN() {
        return (Enum)this.dQS.getObject(this.dG);
    }

    @Override
    protected final void b(Enum enum_) {
        this.dQS.setObject(this.dG, enum_);
    }
}

