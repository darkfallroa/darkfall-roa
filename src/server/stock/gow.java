// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gow {
    private fyd hxe = null;
    private bly hxf = null;
    private igx hxg = null;
    private SFVector3 CurrentPosition = null;
    private jei cxs = null;
    private float Scale = 1.0f;
    private float Speed = 1.0f;

    public fyd bhv() {
        return this.hxe;
    }

    public void b(fyd fyd2) {
        this.hxe = fyd2;
    }

    public SFVector3 pB() {
        return this.CurrentPosition;
    }

    public jei Pc() {
        return this.cxs;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public igx bhw() {
        return this.hxg;
    }

    public void a(igx igx2) {
        this.hxg = igx2;
    }

    public bly bhx() {
        return this.hxf;
    }

    public void a(bly bly2) {
        this.hxf = bly2;
    }

    public gow bhy() {
        gow gow2 = new gow();
        gow2.b(this.hxe.aYI());
        gow2.a((bly)this.hxf.Sy());
        gow2.a((igx)this.hxg.Sy());
        gow2.setScale(this.Scale);
        gow2.setSpeed(this.Speed);
        return gow2;
    }

    public void gK(float f2) {
        if (this.hxf != null) {
            this.CurrentPosition = this.hxf.de(f2 * this.Speed);
            this.CurrentPosition.multiply(this.Scale);
        }
        if (this.hxg != null) {
            this.cxs = this.hxg.hY(f2 * this.Speed);
        }
    }

    public float getDuration() {
        if (this.hxg != null) {
            return this.hxg.getDuration();
        }
        if (this.hxf != null) {
            return this.hxf.getDuration();
        }
        return 0.0f;
    }
}

