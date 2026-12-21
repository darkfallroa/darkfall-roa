// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

class jvd
implements ndk {
    final /* synthetic */ jux avyu;

    jvd(jux jux2) {
        this.avyu = jux2;
    }

    @Override
    public void observeEvent() {
        if (!jux.aab(this.avyu).ozd()) {
            return;
        }
        if (!(this.avyu.aomz.aoma != SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER && this.avyu.aomz.aoma != SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER && this.avyu.aomz.aoma != SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM || jux.aac(this.avyu).mfz().pya())) {
            jux.aad(this.avyu).aal(false, true);
        }
    }
}

