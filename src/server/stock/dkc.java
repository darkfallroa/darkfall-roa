// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dkc
extends bxy {
    private igd eta = null;

    public igd aqr() {
        return this.eta;
    }

    public void b(igd igd2) {
        this.eta = igd2;
    }

    @Override
    public String toString() {
        return "SFEnchantingModifierFunction:" + super.toString() + " " + this.eta;
    }

    @Override
    protected void a(iqn iqn2) {
        super.a(iqn2);
        dkc dkc2 = (dkc)iqn2;
        dkc2.b(this.eta.bDF());
    }
}

