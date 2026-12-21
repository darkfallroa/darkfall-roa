// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers;

class iqm
extends ActionObservers {
    final /* synthetic */ iqj army;

    iqm(iqj iqj2) {
        this.army = iqj2;
    }

    @Override
    public void observeEvent() {
    }

    @Override
    public void aaa(lmi lmi2) {
        this.army.aaa(lmi2, true);
    }
}

