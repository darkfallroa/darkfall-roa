// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mgy
extends mhc {
    public static final int bklo = 1;
    protected int bklp = 0;
    protected float ypo = 0.0f;
    protected float ypp = 0.0f;
    protected int ypq = 0;
    protected int ypr = 0;
    protected float yps = 0.0f;
    protected float ypt = 0.0f;
    protected float ypu = 0.0f;
    protected float ypv = 0.0f;
    protected boolean Active = false;

    mgy() {
        this.clt(2051);
    }

    public int rcd() {
        return this.bklp;
    }

    public void dpe(int n) {
        this.bklp = n;
    }

    public float jhf() {
        return this.ypo;
    }

    public void aod(float f) {
        this.ypo = f;
    }

    public float jhg() {
        return this.ypp;
    }

    public void aoe(float f) {
        this.ypp = f;
    }

    public int jhh() {
        return this.ypq;
    }

    public void ccr(int n) {
        this.ypq = n;
    }

    public int jhi() {
        return this.ypr;
    }

    public void ccs(int n) {
        this.ypr = n;
    }

    public float jhj() {
        return this.yps;
    }

    public void aof(float f) {
        this.yps = f;
    }

    public float jhk() {
        return this.ypt;
    }

    public void aog(float f) {
        this.ypt = f;
    }

    public float jhl() {
        return this.ypu;
    }

    public void aoh(float f) {
        this.ypu = f;
    }

    public float jhm() {
        return this.ypv;
    }

    public void aoi(float f) {
        this.ypv = f;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }
}

