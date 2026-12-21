// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mgt
extends mgr {
    public static final int bkkb = 1;
    private int bkkc = 0;
    private boolean Active = true;
    private float yqh = 0.0f;
    private float yqi = 1.0f;
    private float yqj = 1.0f;
    private SFVector3 yqk = null;
    private SFVector3 yql = null;
    private SFVector3 Position = null;
    private SFVector3 cyx = null;
    private float yqo = 1.0f;
    private float yqn = 200.0f;
    private int yqm = 128;

    mgt() {
        this.clt(1285);
    }

    public int rbm() {
        return this.bkkc;
    }

    public void dox(int n) {
        this.bkkc = n;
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

    public SFVector3 jie() {
        return this.yqk;
    }

    public void afw(SFVector3 sFVector3) {
        this.yqk = sFVector3;
    }

    public SFVector3 jif() {
        return this.yql;
    }

    public void afx(SFVector3 sFVector3) {
        this.yql = sFVector3;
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

    public float rbp() {
        return this.yqo;
    }

    public void awb(float f) {
        this.yqo = f;
    }
}

