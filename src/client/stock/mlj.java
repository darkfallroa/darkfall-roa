// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mlj
extends mlk {
    public static final int blzr = 0;
    public static final int blzs = 1;
    public static final int blzt = 2;
    public static final int blzu = 3;
    protected SFVector3 Position;
    protected int blzv = 0;

    mlj() {
        this.clt(770);
    }

    public void aim(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 rhz() {
        return new SFVector3(this.Position);
    }

    public void drt(int n) {
        this.blzv = n;
    }

    public int ria() {
        return this.blzv;
    }
}

