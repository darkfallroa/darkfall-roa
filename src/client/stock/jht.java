// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;

public class jht
implements ndk {
    final /* synthetic */ SFComponentLoadoutPurchasePopup atyu;

    public jht(SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup) {
        this.atyu = sFComponentLoadoutPurchasePopup;
    }

    @Override
    public void observeEvent() {
        this.atyu.close();
        if (this.atyu.atyc != null) {
            this.atyu.atyc.observeEvent();
        }
    }
}

