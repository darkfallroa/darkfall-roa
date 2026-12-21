// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class iga
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fww = 1;
    public static final int fwx = 2;
    public static final int fwy = 4;
    public static final int iOJ = 8;
    public static final int iOK = 16;
    public static final int iOL = 32;
    public static final int iOM = 64;
    public static final int iON = 128;
    public static final int iOO = 256;
    public static final int iOP = 512;
    private int iOQ = -1;
    private int iOR = -1;
    private SFGUID dzd = null;
    private int[] iOS = null;
    private int[] iOT = null;
    private SFGUID[] aCu = null;

    iga() {
        this.cd(516);
    }

    public int bDt() {
        return this.iOQ;
    }

    public void BZ(int n2) {
        this.iOQ = n2;
    }

    public int bDu() {
        return this.iOR;
    }

    public void Ca(int n2) {
        this.iOR = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public int[] bDv() {
        return this.iOS;
    }

    public void U(int[] nArray) {
        this.iOS = nArray;
    }

    public int[] bDw() {
        return this.iOT;
    }

    public void V(int[] nArray) {
        this.iOT = nArray;
    }

    public SFGUID[] Mo() {
        return this.aCu;
    }

    public void c(SFGUID[] sFGUIDArray) {
        this.aCu = sFGUIDArray;
    }
}

