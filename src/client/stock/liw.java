// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class liw
extends liq {
    private Map bcfc = ner.rzk();

    public final void aaa(lix lix2) {
        assert (!this.bcfc.containsKey(lix2.bcff));
        this.bcfc.put(lix2.bcff, lix2);
    }

    public final void aar(String string, boolean bl) {
        lix lix2 = (lix)this.bcfc.get(string);
        if (lix2 == null) {
            nhv.aav(5, "SFActionManager", "triggerToggleAction(): Action ID " + string + " not registered");
            return;
        }
        if (!(lix2 instanceof liy)) {
            nhv.aav(5, "SFActionManager", "triggerToggleAction(): Action ID " + string + " is not a toggle action");
            return;
        }
        ((liy)lix2).bhp(bl);
    }

    public final void aad(String string, float f) {
        lix lix2 = (lix)this.bcfc.get(string);
        if (lix2 == null) {
            nhv.aav(5, "SFActionManager", "triggerValueAction(): Action ID " + string + " not registered");
            return;
        }
        if (!(lix2 instanceof lit)) {
            nhv.aav(5, "SFActionManager", "triggerValueAction(): Action ID " + string + " is not a value action");
            return;
        }
        ((lit)lix2).aty(f);
    }
}

