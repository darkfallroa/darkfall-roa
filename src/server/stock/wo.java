// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class wo
extends fwe {
    private int Vs = 0;
    private SFVector3 Vt = null;

    public wo() {
        this.fdI = 519;
    }

    public int oN() {
        return this.Vs;
    }

    public void co(int n2) {
        this.Vs = n2;
    }

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }
}

