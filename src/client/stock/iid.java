// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.HotbarEntry;

class iid
implements ndk {
    final /* synthetic */ iia aqjm;

    iid(iia iia2) {
        this.aqjm = iia2;
    }

    @Override
    public final void observeEvent() {
        jup jup2 = this.aqjm.mzz().ansf;
        if (jup2.mfm()) {
            jup2.mfp();
        }
        jup2.mfn();
        jup2.aad((HotbarEntry)this.aqjm.naa().aogg.afw(this.aqjm.alws.auhr, this.aqjm.alws.auhs));
    }
}

