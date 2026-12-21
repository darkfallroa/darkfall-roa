// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class czd
extends bpq {
    protected SFVector3 Direction = null;
    protected float eic = -1.0f;
    protected float eid = -1.0f;

    czd() {
        super(8967);
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float amq() {
        return this.eic;
    }

    public void es(float f2) {
        this.eic = f2;
    }

    public float amr() {
        return this.eid;
    }

    public void et(float f2) {
        this.eid = f2;
    }
}

