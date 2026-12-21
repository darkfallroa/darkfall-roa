// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;

class hxn
implements ndk {
    final /* synthetic */ hxm apam;

    hxn(hxm hxm2) {
        this.apam = hxm2;
    }

    @Override
    public void observeEvent() {
        ((SFGuiDarkfall)this.apam.axfv).mfz().aad("invite " + SFClientStateInfo.kaj().awb(), null, "");
    }
}

