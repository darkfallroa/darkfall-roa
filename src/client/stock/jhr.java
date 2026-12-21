// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;

public class jhr
implements ndk {
    final /* synthetic */ SFComponentLoadoutPurchasePopup atys;

    public jhr(SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup) {
        this.atys = sFComponentLoadoutPurchasePopup;
    }

    @Override
    public void observeEvent() {
        this.atys.close();
        if (this.atys.atyc != null) {
            this.atys.atyc.observeEvent();
        }
    }
}

