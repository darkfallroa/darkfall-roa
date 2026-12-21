// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qdf {
    public final String cdvf;
    public final int cdvg;
    public final int cdvh;
    public final float cdvi;
    public final float cdvj;
    public final byte cees;
    public final int ceet;

    qdf(String string, int n, int n2, float f, float f2) {
        this(string, n, n2, f, f2, 0, 0);
    }

    qdf(String string, int n, int n2, float f, float f2, byte by, int n3) {
        this.cdvf = string;
        this.cdvg = n;
        this.cdvh = n2;
        this.cdvi = f;
        this.cdvj = f2;
        this.cees = by;
        this.ceet = n3;
    }

    public String uta() {
        return this.ehe(0);
    }

    public String ehe(int n) {
        return this.cdvf;
    }

    public boolean utb() {
        return false;
    }

    public String toString() {
        return this.uta() + " @ (" + this.cdvi + "," + this.cdvj + ") x" + this.cdvh;
    }
}

