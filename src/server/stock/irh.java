// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class irh
extends dzi {
    protected float eyz = -1.0f;
    protected float UR = -1.0f;
    protected float jen = -1.0f;
    protected float Speed = -1.0f;
    protected SFVector3 Direction = null;

    irh() {
        super(8972);
    }

    public float asd() {
        return this.eyz;
    }

    public void eY(float f2) {
        this.eyz = f2;
    }

    public float oL() {
        return this.UR;
    }

    public void an(float f2) {
        this.UR = f2;
    }

    public float bIt() {
        return this.jen;
    }

    public void ij(float f2) {
        this.jen = f2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }
}

