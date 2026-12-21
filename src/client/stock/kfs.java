// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class kfs
implements ndk {
    final /* synthetic */ SFGuiDarkfall cwgh;
    final /* synthetic */ kfq cfxb;

    kfs(kfq kfq2, SFGuiDarkfall sFGuiDarkfall) {
        this.cfxb = kfq2;
        this.cwgh = sFGuiDarkfall;
    }

    @Override
    public void observeEvent() {
        if (this.cfxb.axvx == null) {
            return;
        }
        this.cwgh.mfz().aofz.bkg(this.cfxb.axvx.autk);
        this.cfxb.aqde.bga(true);
        this.cfxb.clhi = System.currentTimeMillis() + 5000L;
    }
}

