// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class hmg
implements ndk {
    final /* synthetic */ SFGuiDarkfall crdp;
    final /* synthetic */ hmb crdq;

    hmg(hmb hmb2, SFGuiDarkfall sFGuiDarkfall) {
        this.crdq = hmb2;
        this.crdp = sFGuiDarkfall;
    }

    @Override
    public void observeEvent() {
        boolean bl = !this.crdp.crhv.mfc();
        this.crdp.crhv.baw(bl);
        this.crdq.crcy.bgn(this.crdp.crhv.mfc());
    }
}

