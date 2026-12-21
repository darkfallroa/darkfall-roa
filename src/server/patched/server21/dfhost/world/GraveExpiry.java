package dfhost.world;

import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;


public final class GraveExpiry {
    public static boolean startsOnOpen(SFInventoryConstants$InventoryType inventory) {
        return inventory != SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER;
    }
    public static boolean keepForSkinning(boolean roa, boolean requiresSkinning, boolean skinned) {
        return !roa && requiresSkinning && !skinned;
    }
    private boolean opened;
    private double deadline = Double.NaN;
    public void opened() { opened = true; }
    public boolean expired(double now) {
        if (!Double.isFinite(now) || !opened) return false;
        if (Double.isNaN(deadline)) deadline = now + 30.0;
        return now >= deadline;
    }
}
