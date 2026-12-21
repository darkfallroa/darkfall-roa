// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gej
extends gcc {
    public static final int exS = 1;
    public static final int exT = 2;
    public static final int hgm = 4;
    public static final int hgn = 8;
    public static final int Gs = 16;
    public static final int buR = 32;
    public static final int hgo = 1;
    public static final int hgp = 2;
    public static final int hgq = 4;
    protected int hgr = -1;
    protected int hgs = -1;
    protected int erQ = 0;
    protected int erR = 0;
    protected SFVector3 GS = null;
    protected SFVector3 Direction = null;
    protected SFGUID bT = null;

    gej() {
        this.cd(2817);
    }

    public int bcp() {
        return this.hgr;
    }

    public void vJ(int n2) {
        this.hgr = n2;
    }

    public int bcq() {
        return this.hgs;
    }

    public void vK(int n2) {
        this.hgs = n2;
    }

    public int getScreenX() {
        return this.erQ;
    }

    public void nT(int n2) {
        this.erQ = n2;
    }

    public int getScreenY() {
        return this.erR;
    }

    public void nU(int n2) {
        this.erR = n2;
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }
}

