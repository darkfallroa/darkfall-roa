// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class jsu
implements ndk {
    final /* synthetic */ jsq avuv;

    jsu(jsq jsq2) {
        this.avuv = jsq2;
    }

    @Override
    public final void observeEvent() {
        if (this.avuv.lyu().aogm.ofv() != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE && !jsq.aab(this.avuv).mgd()) {
            this.avuv.lyu().aogm.ogc();
        }
    }
}

