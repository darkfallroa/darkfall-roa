// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qjr {
    public final int cfin;
    public final String cfio;
    public final String cfip;
    public final nkh cfiq;
    public final double cfir;
    public final String cfis;
    public final String buev;
    public final boolean cfit;
    public final qjq[] cfiu;
    public final boolean csvb;
    public final boolean csvc;

    public qjr(int n, String string, String string2, nkh nkh2, double d, String string3, String string4, boolean bl, qjq[] qjqArray) {
        this(n, string, string2, nkh2, d, string3, string4, bl, qjqArray, false, true);
    }

    public qjr(int n, String string, String string2, nkh nkh2, double d, String string3, String string4, boolean bl, qjq[] qjqArray, boolean bl2, boolean bl3) {
        this.csvb = bl2;
        this.csvc = bl3;
        this.cfin = n;
        this.cfio = string;
        this.cfip = string2;
        this.cfiq = nkh2;
        this.cfir = d;
        this.cfis = string3;
        this.buev = string4;
        this.cfit = bl;
        this.cfiu = qjqArray;
    }
}

