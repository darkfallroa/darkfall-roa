// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class jss
implements ndk {
    final /* synthetic */ jsq avut;

    jss(jsq jsq2) {
        this.avut = jsq2;
    }

    @Override
    public final void observeEvent() {
        if (this.avut.lyu().aogm.ofv() != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE && !jsq.aaa(this.avut).mgd()) {
            this.avut.lyu().aogm.ogb();
        }
    }
}

