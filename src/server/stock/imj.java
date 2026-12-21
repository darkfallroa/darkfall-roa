// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class imj
extends epa {
    public imj() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.PERFORM_MARKING_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        drx drx2 = (drx)this.br(ayz2.TargetObjectGUID);
        if (drx2 == null) {
            dkh.c(5, "SFPerformMarkingEffectFO", "doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
            return;
        }
        drx2.o(ayz2.IW, ayz2.NG);
        this.aAC();
    }
}

