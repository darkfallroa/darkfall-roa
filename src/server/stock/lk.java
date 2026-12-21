// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFVector3;

public class lk {
    private List fR = kvs.cgy();
    private SFVector3 rT;
    private SFVector3 rU;
    private boolean rV;
    private boolean rW;
    private float Duration = 10.0f;

    public float getDuration() {
        return this.Duration;
    }

    public void setDuration(float f2) {
        this.Duration = f2;
    }

    public List hK() {
        return this.fR;
    }

    public void j(List list) {
        this.fR = list;
    }

    public SFVector3 hL() {
        return this.rU;
    }

    public void k(SFVector3 sFVector3) {
        this.rU = sFVector3;
    }

    public SFVector3 hM() {
        return this.rT;
    }

    public void l(SFVector3 sFVector3) {
        this.rT = sFVector3;
    }

    public boolean hN() {
        return this.rV;
    }

    public void H(boolean bl2) {
        this.rV = bl2;
    }

    public boolean hO() {
        return this.rW;
    }

    public void I(boolean bl2) {
        this.rW = bl2;
    }
}

