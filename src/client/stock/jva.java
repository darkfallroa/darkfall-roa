// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

class jva
implements ndk {
    final /* synthetic */ jux avyr;

    jva(jux jux2) {
        this.avyr = jux2;
    }

    @Override
    public final void observeEvent() {
        if (!this.avyr.mfm()) {
            return;
        }
        if (this.avyr.aomz.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER || this.avyr.aomz.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
            jux.aaa(this.avyr).aal(false, true);
        }
        this.avyr.mfp();
    }
}

