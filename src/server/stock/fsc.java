// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fsc
extends kze {
    private SFVector3 gQz = null;
    private SFVector3 DeltaRotation = null;
    private SFVector3 gQA = null;

    fsc() {
        super(2823);
    }

    public SFVector3 aVW() {
        return this.gQz;
    }

    public void br(SFVector3 sFVector3) {
        this.gQz = sFVector3;
    }

    public SFVector3 getDeltaRotation() {
        return this.DeltaRotation;
    }

    public void setDeltaRotation(SFVector3 sFVector3) {
        this.DeltaRotation = sFVector3;
    }

    public SFVector3 aVX() {
        return this.gQA;
    }

    public void bs(SFVector3 sFVector3) {
        this.gQA = sFVector3;
    }
}

