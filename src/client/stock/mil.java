// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public abstract class mil
extends min {
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 Rotation = new SFVector3();
    protected SFVector3 Direction = new SFVector3();
    protected SFVector3 bkwx = new SFVector3();
    protected SFVector3 bkwy = new SFVector3();
    protected SFVector3 bkwz = new SFVector3();
    protected SFVector3 zwj = new SFVector3();
    protected float Range = 100.0f;
    protected float zwk = 1.0f;
    protected float zwz = 0.5f;
    protected float zxa = 0.4f;
    protected boolean zwd = true;

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public SFVector3 reh() {
        return this.bkwx;
    }

    public void aid(SFVector3 sFVector3) {
        this.bkwx = sFVector3;
    }

    public SFVector3 rei() {
        return this.bkwy;
    }

    public void aie(SFVector3 sFVector3) {
        this.bkwy = sFVector3;
    }

    public SFVector3 rej() {
        return this.bkwz;
    }

    public void aif(SFVector3 sFVector3) {
        this.bkwz = sFVector3;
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

    public boolean isOn() {
        return this.zwd;
    }

    public void setOn(boolean bl) {
        this.zwd = bl;
    }
}

