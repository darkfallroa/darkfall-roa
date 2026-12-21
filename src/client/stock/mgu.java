// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mgu
extends mgr {
    public static final int bkkd = 1;
    public static final int bkke = 2;
    public static final int bkkf = 4;
    public static final int bkkg = 8;
    public static final int bkkh = 16;
    public static final int bkki = 32;
    public static final int bkkj = 64;
    public static final int bkkk = 128;
    public static final int bkkl = 256;
    public static final int bkkm = 512;
    public static final int bkkn = 1024;
    private int bkko = 0;
    private boolean Active = false;
    private float yqh = 0.0f;
    private float yqi = 0.0f;
    private float yqj = 0.0f;
    private SFVector3 Rotation = null;
    private SFVector3 Position = null;
    private SFVector3 cyx = null;
    private float yqo = 1.0f;
    private float yqn = 200.0f;
    private int yqm = 128;
    private float bkkp = 1.0f;

    mgu() {
        this.clt(1284);
    }

    public int rbq() {
        return this.bkko;
    }

    public void doz(int n) {
        this.bkko = n;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public float jib() {
        return this.yqh;
    }

    public void aoj(float f) {
        this.yqh = f;
    }

    public float jic() {
        return this.yqi;
    }

    public void aok(float f) {
        this.yqi = f;
    }

    public float jid() {
        return this.yqj;
    }

    public void aol(float f) {
        this.yqj = f;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getVelocity() {
        return this.cyx;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.cyx = sFVector3;
    }

    public float rbp() {
        return this.yqo;
    }

    public void awb(float f) {
        this.yqo = f;
    }

    public int rbn() {
        return this.yqm;
    }

    public void doy(int n) {
        this.yqm = n;
    }

    public float rbo() {
        return this.yqn;
    }

    public void awa(float f) {
        this.yqn = f;
    }

    public final float rbr() {
        return this.bkkp;
    }

    public final void awc(float f) {
        this.bkkp = f;
    }
}

