// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$SESSIONSTATE;

class jxo
implements ndk {
    final /* synthetic */ jxm awdj;

    jxo(jxm jxm2) {
        this.awdj = jxm2;
    }

    @Override
    public void observeEvent() {
        if (this.awdj.lyu().aogn.ooc() != SFManagerForTerritoryControl$SESSIONSTATE.INACTIVE && !jxm.aaa(this.awdj).mgd()) {
            this.awdj.lyu().aogn.ogb();
        }
    }
}

