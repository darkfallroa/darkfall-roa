// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class had
extends gzz {
    protected SFVector3 Position = null;
    protected SFVector3 zwj = null;
    protected float Range = -1.0f;
    protected float zwk = -1.0f;

    had() {
        super(8966);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 jwo() {
        return this.zwj;
    }

    public void agm(SFVector3 sFVector3) {
        this.zwj = sFVector3;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f) {
        this.Range = f;
    }

    public float jwp() {
        return this.zwk;
    }

    public void apx(float f) {
        this.zwk = f;
    }
}

