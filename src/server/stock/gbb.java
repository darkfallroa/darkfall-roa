// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gbb
extends bpq {
    protected SFVector3 Position = null;
    protected SFVector3 aoG = null;
    protected float Range = -1.0f;
    protected float aoH = -1.0f;

    gbb() {
        super(8966);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 uV() {
        return this.aoG;
    }

    public void w(SFVector3 sFVector3) {
        this.aoG = sFVector3;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f2) {
        this.Range = f2;
    }

    public float uW() {
        return this.aoH;
    }

    public void aP(float f2) {
        this.aoH = f2;
    }
}

