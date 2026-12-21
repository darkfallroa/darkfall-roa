// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fpt
extends kgr {
    public static final int gmn = 1;
    public static final int gmo = 2;
    public static final int gmp = 4;
    public static final int gmq = 8;
    public static final int gmr = 16;
    public static final int gms = 1024;
    public static final int gmt = 2048;
    public static final int gmu = 4096;
    public static final int gmv = 8192;
    public static final int gmw = 16384;
    public static final int gmx = 32768;
    protected int gmy = -1;
    protected boolean gmz = false;
    protected float gmA = -1.0f;
    protected float gmB = -1.0f;
    protected SFGUID bT = null;
    protected SFVector3 gmC = null;
    protected SFVector3 gmD = null;
    protected SFVector3 gmE = null;
    protected SFVector3 gmF = null;

    fpt() {
        this.cd(2307);
    }

    public int aSJ() {
        return this.gmy;
    }

    public void ud(int n2) {
        this.gmy = n2;
    }

    public boolean aSK() {
        return this.gmz;
    }

    public void iV(boolean bl2) {
        this.gmz = bl2;
    }

    public float aSL() {
        return this.gmA;
    }

    public void gk(float f2) {
        this.gmA = f2;
    }

    public float aSM() {
        return this.gmB;
    }

    public void gl(float f2) {
        this.gmB = f2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFVector3 aSN() {
        return this.gmC;
    }

    public void bl(SFVector3 sFVector3) {
        this.gmC = sFVector3;
    }

    public SFVector3 aSO() {
        return this.gmD;
    }

    public void bm(SFVector3 sFVector3) {
        this.gmD = sFVector3;
    }

    public SFVector3 aSP() {
        return this.gmE;
    }

    public void bn(SFVector3 sFVector3) {
        this.gmE = sFVector3;
    }

    public SFVector3 aSQ() {
        return this.gmF;
    }

    public void bo(SFVector3 sFVector3) {
        this.gmF = sFVector3;
    }
}

