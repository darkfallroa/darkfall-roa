// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public abstract class dbf
extends emy {
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 Rotation = new SFVector3();
    protected SFVector3 Direction = new SFVector3();
    protected SFVector3 emc = new SFVector3();
    protected SFVector3 emd = new SFVector3();
    protected SFVector3 eme = new SFVector3();
    protected SFVector3 aoG = new SFVector3();
    protected float Range = 100.0f;
    protected float aoH = 1.0f;
    protected float eic = 0.5f;
    protected float eid = 0.4f;
    protected boolean Sk = true;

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

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public SFVector3 anz() {
        return this.emc;
    }

    public void ar(SFVector3 sFVector3) {
        this.emc = sFVector3;
    }

    public SFVector3 anA() {
        return this.emd;
    }

    public void as(SFVector3 sFVector3) {
        this.emd = sFVector3;
    }

    public SFVector3 anB() {
        return this.eme;
    }

    public void at(SFVector3 sFVector3) {
        this.eme = sFVector3;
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

    public boolean isOn() {
        return this.Sk;
    }

    public void setOn(boolean bl2) {
        this.Sk = bl2;
    }
}

