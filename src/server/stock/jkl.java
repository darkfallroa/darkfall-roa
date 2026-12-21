// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;

class jkl {
    static final /* synthetic */ int[] gVY;

    static {
        gVY = new int[SFInventoryConstants$ItemStateTypes.values().length];
        try {
            jkl.gVY[SFInventoryConstants$ItemStateTypes.ITEM_ATTACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jkl.gVY[SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jkl.gVY[SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

