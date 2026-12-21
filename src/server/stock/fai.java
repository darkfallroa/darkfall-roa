// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fai
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fTA = 4;
    public static final int fTB = 8;
    public static final int fTC = 16;
    private int fTD = 0;
    private SFGUID dzd = null;
    private int aJg;
    private float elM;

    fai() {
        this.cd(523);
    }

    public int aLD() {
        return this.fTD;
    }

    public void sm(int n2) {
        this.fTD = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public int zS() {
        return this.aJg;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }

    public float aLE() {
        return this.elM;
    }

    public void fV(float f2) {
        this.elM = f2;
    }
}

