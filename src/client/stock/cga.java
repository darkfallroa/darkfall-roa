// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class cga
extends SFLevelObject {
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private int EffectType;

    public cga() {
        this.ouk = SFLevelObject$Types.SPECIAL_EFFECT;
    }

    public final int fuu() {
        return this.EffectType;
    }

    public final void bdh(int n) {
        this.EffectType = n;
    }

    public final SFVector3 fuv() {
        return this.SourcePosition;
    }

    public final void adl(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final SFVector3 fuw() {
        return this.TargetPosition;
    }

    public final void adm(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }
}

