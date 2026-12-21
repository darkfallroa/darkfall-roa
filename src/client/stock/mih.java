// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mih
extends mid {
    public static final int bkwj = 1;
    public static final int bkwk = 2;
    public static final int bkwl = 4;
    public static final int bkwm = 8;
    protected int bkwn = 0;
    protected SFVector3 zxu = null;
    protected float akev = -1.0f;

    mih() {
        this.clt(1795);
    }

    public int ree() {
        return this.bkwn;
    }

    public void dqb(int n) {
        this.bkwn = n;
    }

    public SFVector3 jwt() {
        return this.zxu;
    }

    public void agn(SFVector3 sFVector3) {
        this.zxu = sFVector3;
    }

    public float lqa() {
        return this.akev;
    }

    public void asn(float f) {
        this.akev = f;
    }
}

