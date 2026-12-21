// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class qkc
implements ndk {
    final /* synthetic */ SFGuiDarkfall cfkt;
    final /* synthetic */ kay[] cfku;

    qkc(SFGuiDarkfall sFGuiDarkfall, kay[] kayArray) {
        this.cfkt = sFGuiDarkfall;
        this.cfku = kayArray;
    }

    @Override
    public void observeEvent() {
        this.cfkt.aav(this.cfku[0]);
    }
}

