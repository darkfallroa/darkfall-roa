// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aso
extends asq {
    public cnw glr = null;

    public aso() {
        super(9);
    }

    @Override
    public Object bzj() {
        if (this.glr != null) {
            return this.glr.gnp();
        }
        return null;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        aso aso2 = (aso)asq2;
        if (this.glr != null) {
            aso2.glr = this.glr.gnp();
        }
    }
}

