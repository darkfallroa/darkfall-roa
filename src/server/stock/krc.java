// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class krc
extends lyx {
    public static final int kHY = 1;
    public static final int kHZ = 2;
    public static final int dBe = 4;
    public static final int kIa = 8;
    protected int kIb = 0;
    protected SFVector3 cww = null;
    protected float hNA = -1.0f;

    krc() {
        this.cd(1795);
    }

    public int ceL() {
        return this.kIb;
    }

    public void HN(int n2) {
        this.kIb = n2;
    }

    public SFVector3 Oz() {
        return this.cww;
    }

    public void U(SFVector3 sFVector3) {
        this.cww = sFVector3;
    }

    public float blP() {
        return this.hNA;
    }

    public void gR(float f2) {
        this.hNA = f2;
    }
}

