// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class bxk
extends age {
    public static final int ddR = 1;
    public static final int ddS = 8;
    public static final int ddT = 16;
    public static final int ddU = 32;
    public static final int ddV = 64;
    public static final int ddW = 128;
    public static final int ddX = 256;
    public static final int ddY = 512;
    public static final int ddZ = 1024;
    public static final int dea = 2048;
    public int deb = 0;
    public float dec = -1.0f;
    public int ded = -1;
    public SFVector3 DeltaPos = null;
    public SFVector3 dee = null;

    bxk() {
        this.cd(773);
    }

    public int Yw() {
        return this.deb;
    }

    public void ka(int n2) {
        this.deb = n2;
    }

    public float Yx() {
        return this.dec;
    }

    public void do(float f2) {
        this.dec = f2;
    }

    public int Yy() {
        return this.ded;
    }

    public void kb(int n2) {
        this.ded = n2;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void setDeltaPos(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public SFVector3 Yz() {
        return this.dee;
    }

    public void ab(SFVector3 sFVector3) {
        this.dee = sFVector3;
    }
}

