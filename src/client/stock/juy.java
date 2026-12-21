// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

class juy
implements ndk {
    final /* synthetic */ jux avyp;

    juy(jux jux2) {
        this.avyp = jux2;
    }

    @Override
    public final void observeEvent() {
        if (this.avyp.mfm()) {
            return;
        }
        if (this.avyp.aomz.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM) {
            // empty if block
        }
        this.avyp.mfo();
    }
}

