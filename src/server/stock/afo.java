// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class afo
extends hmr {
    private Map apn = kvs.cgz();

    public final void a(wh wh2) {
        assert (!this.apn.containsKey(wh2.ID));
        this.apn.put(wh2.ID, wh2);
    }

    public final void c(String string, boolean bl2) {
        wh wh2 = (wh)this.apn.get(string);
        if (wh2 == null) {
            dkh.c(5, "SFActionManager", "triggerToggleAction(): Action ID " + string + " not registered");
            return;
        }
        if (!(wh2 instanceof ffb)) {
            dkh.c(5, "SFActionManager", "triggerToggleAction(): Action ID " + string + " is not a toggle action");
            return;
        }
        ((ffb)wh2).iE(bl2);
    }

    public final void a(String string, float f2) {
        wh wh2 = (wh)this.apn.get(string);
        if (wh2 == null) {
            dkh.c(5, "SFActionManager", "triggerValueAction(): Action ID " + string + " not registered");
            return;
        }
        if (!(wh2 instanceof gai)) {
            dkh.c(5, "SFActionManager", "triggerValueAction(): Action ID " + string + " is not a value action");
            return;
        }
        ((gai)wh2).gp(f2);
    }
}

