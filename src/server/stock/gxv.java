// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gxv
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fTA = 4;
    public static final int fTB = 8;
    public static final int fTC = 16;
    private int hMR = 0;
    private int aJg;
    private SFGUID dzd = null;
    private float hMS;
    private float hMT;

    gxv() {
        this.cd(525);
    }

    public int bly() {
        return this.hMR;
    }

    public void yc(int n2) {
        this.hMR = n2;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }

    public int zS() {
        return this.aJg;
    }

    public void gP(float f2) {
        this.hMS = f2;
    }

    public float blz() {
        return this.hMS;
    }

    public void gQ(float f2) {
        this.hMT = f2;
    }

    public float blA() {
        return this.hMT;
    }
}

