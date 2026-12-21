// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mif
extends mid {
    public static final int bkvm = 1;
    public static final int bkvn = 2;
    public static final int bkvo = 4;
    public static final int bkvp = 8;
    public static final int bkvq = 16;
    protected int bkvr = -1;
    protected float rvd = -1.0f;
    protected float rve = -1.0f;
    protected boolean zum = false;

    mif() {
        this.clt(1793);
    }

    public int rec() {
        return this.bkvr;
    }

    public void dpy(int n) {
        this.bkvr = n;
    }

    public float jvj() {
        return this.rvd;
    }

    public void afl(float f) {
        this.rvd = f;
    }

    public float jvk() {
        return this.rve;
    }

    public void afk(float f) {
        this.rve = f;
    }

    public boolean jvp() {
        return this.zum;
    }

    public void atx(boolean bl) {
        this.zum = bl;
    }
}

