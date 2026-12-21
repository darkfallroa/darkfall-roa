// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class kjv
extends ckm {
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private int EffectType;

    public kjv() {
        this.dHF = SFLevelObject$Types.SPECIAL_EFFECT;
    }

    public final int es() {
        return this.EffectType;
    }

    public final void ab(int n2) {
        this.EffectType = n2;
    }

    public final SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public final void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final SFVector3 getTargetPosition() {
        return this.TargetPosition;
    }

    public final void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }
}

