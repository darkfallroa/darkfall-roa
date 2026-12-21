// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class zh
extends eoj {
    public static final int pF = 1;
    public static final int Zo = 2;
    private int Zp;
    private boolean Active = true;
    private SFVector3 Zq = null;
    private float Zr = 1.0f;

    zh() {
        this.cd(3084);
    }

    public int qy() {
        return this.Zp;
    }

    public void cJ(int n2) {
        this.Zp = n2;
    }

    public boolean qz() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public SFVector3 qA() {
        return this.Zq;
    }

    public void u(SFVector3 sFVector3) {
        this.Zq = sFVector3;
    }

    public float qB() {
        return this.Zr;
    }

    public void at(float f2) {
        this.Zr = f2;
    }
}

