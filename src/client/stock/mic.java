// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mic
extends mid {
    public static final int bkve = 1;
    public static final int bkvf = 2;
    public static final int bkvg = 4;
    public static final int bkvh = 8;
    public static final int bkvi = 16;
    public static final int bkvj = 32;
    private int ahqp;
    private float zsl;
    private float jij;
    private SFVector3 Direction;
    private float zsm;
    private float Speed;

    mic() {
        this.clt(1802);
        this.Direction = new SFVector3();
    }

    public int lbe() {
        return this.ahqp;
    }

    public void cnx(int n) {
        this.ahqp = n;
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

    public float juu() {
        return this.zsm;
    }

    public void apu(float f) {
        this.zsm = f;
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

