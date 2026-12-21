// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFCraftingQuestIndicator$Indicators;

class hwm
implements ndk {
    final /* synthetic */ hwh aoxh;

    hwm(hwh hwh2) {
        this.aoxh = hwh2;
    }

    @Override
    public void observeEvent() {
        this.aoxh.mqf().mfz().aad("bindstone_recall", null, "");
        if (this.aoxh.mqf().xui()) {
            this.aoxh.mqf().crid.aaa(SFCraftingQuestIndicator$Indicators.RECALL_BUTTON);
        }
    }
}

