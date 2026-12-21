// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview;

public class smc
implements ndk {
    final /* synthetic */ kdw[] cxbq;
    final /* synthetic */ SFComponentClanOverview cxbr;

    public smc(SFComponentClanOverview sFComponentClanOverview, kdw[] kdwArray) {
        this.cxbr = sFComponentClanOverview;
        this.cxbq = kdwArray;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.cxbq[0].pcu();
        if (kup2.poq() != SFComponentClanOverview.clid) {
            return;
        }
        this.cxbr.anzq.mfz().aofz.odb();
        this.cxbr.wfo();
    }
}

