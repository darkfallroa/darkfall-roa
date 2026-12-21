// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class hoz
extends aty {
    public static final double itQ = 3.14496E7;
    public final double anS;
    public final double mM;

    public hoz(int n2, double d2, double d3) {
        super(n2);
        this.anS = d2;
        this.mM = d3;
    }

    public abstract boolean kU(int var1);

    public final boolean btN() {
        return this.mM == 3.14496E7;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" TimeStart=");
        stringBuilder.append(this.anS);
        stringBuilder.append(" Timeout=");
        stringBuilder.append(this.mM);
        return stringBuilder.toString();
    }
}

