// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class hae
extends gzz {
    protected SFVector3 Direction = null;
    protected float zwz = -1.0f;
    protected float zxa = -1.0f;

    hae() {
        super(8967);
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float jwr() {
        return this.zwz;
    }

    public void apy(float f) {
        this.zwz = f;
    }

    public float jws() {
        return this.zxa;
    }

    public void apz(float f) {
        this.zxa = f;
    }
}

