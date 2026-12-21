// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;

public class jhs
implements ndk {
    final /* synthetic */ SFComponentLoadoutPurchasePopup atyt;

    public jhs(SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup) {
        this.atyt = sFComponentLoadoutPurchasePopup;
    }

    @Override
    public void observeEvent() {
        this.atyt.close();
    }
}

