// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class bxz
extends igd {
    private int AttributeType = 0;

    public final int DY() {
        return this.AttributeType;
    }

    public final void fU(int n2) {
        this.AttributeType = n2;
    }

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        bxz bxz2 = (bxz)igd2;
        bxz2.fU(this.AttributeType);
    }
}

