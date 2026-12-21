// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dkf
extends lxm
implements hbm {
    public static final int etb = 0;
    public static final int etc = 1;
    public static final int etd = 2;
    public static final int ete = 3;
    public static final int etf = 4;
    public static final int etg = 5;
    public static final int eth = 6;
    public static final int eti = 7;
    public static final int etj = 8;
    public static final int etk = 9;
    public static final int etl = 10;
    public static final int etm = 11;
    public static final int etn = 12;
    public static final int eto = 13;
    private int bu = -1;
    private int cW = -1;
    private float etp = 0.0f;
    public log[] etq = null;
    public log etr = null;

    dkf() {
        super(18695);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int getResult() {
        return this.cW;
    }

    public void aM(int n2) {
        this.cW = n2;
    }

    public float aqs() {
        return this.etp;
    }

    public void eU(float f2) {
        this.etp = f2;
    }

    public log[] aqt() {
        return this.etq;
    }

    public void a(log[] logArray) {
        this.etq = logArray;
    }

    public log aqu() {
        return this.etr;
    }

    public void a(log log2) {
        this.etr = log2;
    }
}

