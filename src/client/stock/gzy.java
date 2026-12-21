// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gzy
extends haf {
    protected float zsl = -1.0f;
    protected float jij = -1.0f;
    protected float akeu = -1.0f;
    protected float Speed = -1.0f;
    protected SFVector3 Direction = null;

    gzy() {
        super(8972);
    }

    public float jut() {
        return this.zsl;
    }

    public void apt(float f) {
        this.zsl = f;
    }

    public float jff() {
        return this.jij;
    }

    public void anp(float f) {
        this.jij = f;
    }

    public float lpz() {
        return this.akeu;
    }

    public void asm(float f) {
        this.akeu = f;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f) {
        this.Speed = f;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }
}

