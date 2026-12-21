// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dpm {
    private dpn yns = null;
    private dpk ynt = null;
    private dpj ynu = null;
    private SFVector3 CurrentPosition = null;
    private nir ynv = null;
    private float Scale = 1.0f;
    private float Speed = 1.0f;

    public dpn jfg() {
        return this.yns;
    }

    public void aab(dpn dpn2) {
        this.yns = dpn2;
    }

    public SFVector3 cbw() {
        return this.CurrentPosition;
    }

    public nir cbx() {
        return this.ynv;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f) {
        this.Speed = f;
    }

    public dpj jfh() {
        return this.ynu;
    }

    public void aab(dpj dpj2) {
        this.ynu = dpj2;
    }

    public dpk jfi() {
        return this.ynt;
    }

    public void aab(dpk dpk2) {
        this.ynt = dpk2;
    }

    public dpm jfj() {
        dpm dpm2 = new dpm();
        dpm2.aab(this.yns.jfk());
        dpm2.aab((dpk)this.ynt.jey());
        dpm2.aab((dpj)this.ynu.jey());
        dpm2.setScale(this.Scale);
        dpm2.setSpeed(this.Speed);
        return dpm2;
    }

    public void anq(float f) {
        if (this.ynt != null) {
            this.CurrentPosition = this.ynt.ann(f * this.Speed);
            this.CurrentPosition.multiply(this.Scale);
        }
        if (this.ynu != null) {
            this.ynv = this.ynu.anm(f * this.Speed);
        }
    }

    public float getDuration() {
        if (this.ynu != null) {
            return this.ynu.getDuration();
        }
        if (this.ynt != null) {
            return this.ynt.getDuration();
        }
        return 0.0f;
    }
}

