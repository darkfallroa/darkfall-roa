// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ict
extends oq {
    public static final int iKE = 1;
    public static final int iKF = 2;
    public static final int iKG = 4;
    public static final int iKH = 8;
    public static final int iKI = 16;
    public static final int iKJ = 31;
    public static final int iKK = 1;
    public static final int iKL = 2;
    public static final int iKM = 3;
    public double aLe = 0.0;
    public int iKN = 0;
    public SFVector3 Position = null;
    public int aLh = 0;
    public int aLi = 0;
    public int aLj = 0;
    public int Ys = 0;
    public int Yr = 0;
    public int aLk = 0;
    public int aLl = 0;
    public boolean aLm;
    public float aLn = 1.0f;
    public int ani = -1;
    public String K = null;
    public float Ld = 0.0f;
    public float aLo = 0.0f;
    public float aLp = 0.0f;
    public float aLq = 0.0f;
    public float aLr = 0.0f;
    public float aLs = 0.0f;
    public boolean aLt;
    public double aLu;
    public cwz[] iKO;
    public dbb[] iKP;
    public int aLy = -1;
    public int aLx = -1;

    ict() {
        super(26631);
    }

    public ict bBx() {
        ict ict2 = new ict();
        ict2.l(this.cC());
        ict2.hD(this.alC());
        ict2.mP(this.bMX());
        ict2.bu = this.bu;
        ict2.aLe = this.aLe;
        ict2.iKN = this.iKN;
        ict2.Position = this.Position;
        ict2.aLh = this.aLh;
        ict2.aLi = this.aLi;
        ict2.aLj = this.aLj;
        ict2.Ys = this.Ys;
        ict2.Yr = this.Yr;
        ict2.aLk = this.aLk;
        ict2.aLl = this.aLl;
        ict2.aLm = this.aLm;
        ict2.aLn = this.aLn;
        ict2.ani = this.ani;
        ict2.K = this.K;
        ict2.Ld = this.Ld;
        ict2.aLo = this.aLo;
        ict2.aLp = this.aLp;
        ict2.aLq = this.aLq;
        ict2.aLr = this.aLr;
        ict2.aLs = this.aLs;
        ict2.aLt = this.aLt;
        ict2.aLu = this.aLu;
        if (this.iKO != null) {
            ict2.iKO = (cwz[])this.iKO.clone();
        }
        if (this.iKP != null) {
            ict2.iKP = (dbb[])this.iKP.clone();
        }
        ict2.aLy = this.aLy;
        ict2.aLx = this.aLx;
        return ict2;
    }
}

