// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lqg
extends kof {
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private String jsx;

    public final SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public final void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final String getSpecialEffectName() {
        return this.jsx;
    }

    public final void rZ(String string) {
        this.jsx = string;
    }

    public final SFVector3 getTargetPosition() {
        return this.TargetPosition;
    }

    public final void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }
}

