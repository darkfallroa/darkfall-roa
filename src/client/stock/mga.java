// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mga
extends mge {
    public static final int bkfn = 1;
    public static final int bkfo = 2;
    private int bkfp;
    private boolean Active = true;
    private SFVector3 bkfq = null;
    private float bkfr = 1.0f;

    mga() {
        this.clt(3084);
    }

    public int qzu() {
        return this.bkfp;
    }

    public void doe(int n) {
        this.bkfp = n;
    }

    public boolean qzv() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public SFVector3 qzw() {
        return this.bkfq;
    }

    public void aia(SFVector3 sFVector3) {
        this.bkfq = sFVector3;
    }

    public float qzx() {
        return this.bkfr;
    }

    public void avw(float f) {
        this.bkfr = f;
    }
}

