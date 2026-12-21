// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;

class ceb {
    static final /* synthetic */ int[] opy;

    static {
        opy = new int[SFInventoryConstants$ItemStateTypes.values().length];
        try {
            ceb.opy[SFInventoryConstants$ItemStateTypes.ITEM_ATTACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ceb.opy[SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ceb.opy[SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

