// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class md {
    public final int tC;
    public final int SpecialEffectType;

    public md(int n2, int n3) {
        this.tC = n2;
        this.SpecialEffectType = n3;
    }

    public String io() {
        return iuh.DT(this.tC);
    }

    public String getSpecialEffectName() {
        return lut.N(this.SpecialEffectType);
    }

    public md ip() {
        return new md(this.tC, this.SpecialEffectType);
    }

    public String toString() {
        return "SFMissileSpecialEffect: MissileState='" + this.io() + "' SpecialEffect='" + this.getSpecialEffectName() + "'";
    }
}

