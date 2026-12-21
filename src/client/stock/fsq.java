// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fsq
extends fsn {
    private SFVector3 aicy = null;
    private SFVector3 DeltaRotation = null;
    private SFVector3 aicz = null;

    fsq() {
        super(2823);
    }

    public SFVector3 ldu() {
        return this.aicy;
    }

    public void ahd(SFVector3 sFVector3) {
        this.aicy = sFVector3;
    }

    public SFVector3 getDeltaRotation() {
        return this.DeltaRotation;
    }

    public void setDeltaRotation(SFVector3 sFVector3) {
        this.DeltaRotation = sFVector3;
    }

    public SFVector3 ldv() {
        return this.aicz;
    }

    public void ahe(SFVector3 sFVector3) {
        this.aicz = sFVector3;
    }
}

