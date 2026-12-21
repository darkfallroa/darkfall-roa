// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kge
extends hrv {
    public static final int kqI = 1;
    private int kqJ = 0;
    private boolean Active = true;
    private float fTi = 0.0f;
    private float fTj = 1.0f;
    private float fTk = 1.0f;
    private SFVector3 fTl = null;
    private SFVector3 fTm = null;
    private SFVector3 Position = null;
    private SFVector3 Vt = null;
    private float fTp = 1.0f;
    private float fTo = 200.0f;
    private int fTn = 128;

    kge() {
        this.cd(1285);
    }

    public int can() {
        return this.kqJ;
    }

    public void Hg(int n2) {
        this.kqJ = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public float aLq() {
        return this.fTi;
    }

    public void fS(float f2) {
        this.fTi = f2;
    }

    public float aLr() {
        return this.fTj;
    }

    public void fT(float f2) {
        this.fTj = f2;
    }

    public float aLs() {
        return this.fTk;
    }

    public void fU(float f2) {
        this.fTk = f2;
    }

    public SFVector3 aLt() {
        return this.fTl;
    }

    public void aX(SFVector3 sFVector3) {
        this.fTl = sFVector3;
    }

    public SFVector3 aLu() {
        return this.fTm;
    }

    public void aY(SFVector3 sFVector3) {
        this.fTm = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    public int bLy() {
        return this.fTn;
    }

    public void Er(int n2) {
        this.fTn = n2;
    }

    public float bLz() {
        return this.fTo;
    }

    public void it(float f2) {
        this.fTo = f2;
    }

    public float bLx() {
        return this.fTp;
    }

    public void is(float f2) {
        this.fTp = f2;
    }
}

