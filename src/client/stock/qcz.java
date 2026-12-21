// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qcz {
    public final String cdug;
    public final int cduh;
    public final int cdui;
    public final int cvmu;
    public final byte cduj;
    public final int cduk;
    public final float cdul;
    public final float cdum;
    public final int cdun;

    qcz(String string, int n, int n2, int n3, byte by, int n4, float f, float f2, int n5) {
        this.cdug = string;
        this.cduh = n;
        this.cdui = n2;
        this.cvmu = n3;
        this.cduj = by;
        this.cduk = n4;
        this.cdul = f;
        this.cdum = f2;
        this.cdun = n5;
    }

    public String uta() {
        return this.ehe(0);
    }

    public String ehe(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cdug).append(" - +").append(this.cvmu).append("% XP / +").append(this.cdui).append('%');
        return stringBuilder.toString();
    }

    public boolean utb() {
        return this.cdun > 0 && qcx.aab(this.cduj) != null;
    }

    public String toString() {
        return this.uta() + " @ (" + this.cdul + "," + this.cdum + ") x" + this.cduk;
    }
}

