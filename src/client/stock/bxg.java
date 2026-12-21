// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class bxg
extends bvy {
    public bxg() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_MARKING_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        css css2 = (css)this.apq(foo2.TargetObjectGUID);
        if (css2 == null) {
            nhv.aav(5, "SFPerformMarkingEffectFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            return;
        }
        css2.abv(foo2.hjk, foo2.hjl);
        this.fdb();
    }
}

