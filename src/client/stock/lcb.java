// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class lcb
implements ndk {
    final /* synthetic */ SFGuiDarkfall crdu;
    final /* synthetic */ hmb cjxc;

    lcb(hmb hmb2, SFGuiDarkfall sFGuiDarkfall) {
        this.cjxc = hmb2;
        this.crdu = sFGuiDarkfall;
    }

    @Override
    public void observeEvent() {
        this.crdu.crii.byb(!this.crdu.crii.xuw());
        this.cjxc.crcz.bgn(this.crdu.crii.xuw());
    }
}

