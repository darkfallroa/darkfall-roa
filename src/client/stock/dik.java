// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class dik
extends dih {
    public static final double xat = 3.14496E7;
    public final double xau;
    public final double xav;

    public dik(int n, double d, double d2) {
        super(n);
        this.xau = d;
        this.xav = d2;
    }

    public abstract boolean bzg(int var1);

    public final boolean isl() {
        return this.xav == 3.14496E7;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" TimeStart=");
        stringBuilder.append(this.xau);
        stringBuilder.append(" Timeout=");
        stringBuilder.append(this.xav);
        return stringBuilder.toString();
    }
}

