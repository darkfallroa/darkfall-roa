// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gqd
extends age {
    public static final int hAy = 0;
    public static final int hAz = 1;
    public static final int hAA = 2;
    public static final int hAB = 3;
    protected SFVector3 Position;
    protected int hAC = 0;

    gqd() {
        this.cd(770);
    }

    public void bM(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 bhX() {
        return new SFVector3(this.Position);
    }

    public void wW(int n2) {
        this.hAC = n2;
    }

    public int bhY() {
        return this.hAC;
    }
}

