// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kef
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fTA = 4;
    public static final int fTB = 8;
    public static final int fTC = 16;
    public static final int kmG = 32;
    public static final int kmH = 64;
    public static final int kmI = 128;
    public static final int kmJ = 256;
    public static final int kmK = 1;
    public static final int kmL = 2;
    public static final int glM = 1;
    public static final int glO = 2;
    public static final int kmM = 4;
    public static final int kmN = 1;
    public static final int kmO = 2;
    public static final int kmP = 4;
    protected int kmQ = 0;
    protected int kmR = 0;
    protected int kmS = 0;
    protected int kmT = 0;
    protected SFGUID dzd = null;
    protected float hBu = 0.0f;
    protected float hBv = 0.0f;
    protected float kmU = 0.0f;
    protected int aJg = -1;

    kef() {
        this.cd(517);
    }

    public int bYn() {
        return this.kmQ;
    }

    public void GS(int n2) {
        this.kmQ = n2;
    }

    public int bYo() {
        return this.kmR;
    }

    public void GT(int n2) {
        this.kmR = n2;
    }

    public int bYp() {
        return this.kmS;
    }

    public void GU(int n2) {
        this.kmS = n2;
    }

    public int bYq() {
        return this.kmT;
    }

    public void GV(int n2) {
        this.kmT = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public float bYr() {
        return this.hBu;
    }

    public void iA(float f2) {
        this.hBu = f2;
    }

    public float bYs() {
        return this.hBv;
    }

    public void iB(float f2) {
        this.hBv = f2;
    }

    public float bYt() {
        return this.kmU;
    }

    public void iZ(float f2) {
        this.kmU = f2;
    }

    public int zS() {
        return this.aJg;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }
}

