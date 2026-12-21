// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;

public class jhp
implements ndk {
    final /* synthetic */ int atyn;
    final /* synthetic */ SFComponentLoadoutPurchasePopup atyo;

    public jhp(SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup, int n) {
        this.atyo = sFComponentLoadoutPurchasePopup;
        this.atyn = n;
    }

    @Override
    public void observeEvent() {
        this.atyo.dbp(this.atyn);
    }
}

