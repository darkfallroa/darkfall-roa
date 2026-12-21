// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public final class SFInventoryConstants$ItemStateTypes
extends Enum {
    public static final /* enum */ SFInventoryConstants$ItemStateTypes ITEM_ATTACHED = new SFInventoryConstants$ItemStateTypes("ITEM_ATTACHED", 0);
    public static final /* enum */ SFInventoryConstants$ItemStateTypes ITEM_DETACHED = new SFInventoryConstants$ItemStateTypes("ITEM_DETACHED", 1);
    public static final /* enum */ SFInventoryConstants$ItemStateTypes ITEM_UNSHEATHED = new SFInventoryConstants$ItemStateTypes("ITEM_UNSHEATHED", 2);
    private static final /* synthetic */ SFInventoryConstants$ItemStateTypes[] ond;

    public static SFInventoryConstants$ItemStateTypes[] values() {
        return (SFInventoryConstants$ItemStateTypes[])ond.clone();
    }

    public static SFInventoryConstants$ItemStateTypes valueOf(String string) {
        return Enum.valueOf(SFInventoryConstants$ItemStateTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInventoryConstants$ItemStateTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFInventoryConstants$ItemStateTypes getItemStateType(String string) {
        if (string == null) {
            nhv.aav(5, "ItemStateTypes", "getItemStateType() ItemStateName is null.");
            return null;
        }
        SFInventoryConstants$ItemStateTypes[] sFInventoryConstants$ItemStateTypesArray = SFInventoryConstants$ItemStateTypes.values();
        int n = sFInventoryConstants$ItemStateTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFInventoryConstants$ItemStateTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$ItemStateTypesArray[i];
        }
        nhv.aav(5, "ItemStateTypes", "getItemStateType() ItemStateName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$ItemStateTypes getItemStateType(int n) {
        SFInventoryConstants$ItemStateTypes[] sFInventoryConstants$ItemStateTypesArray = SFInventoryConstants$ItemStateTypes.values();
        if (n < 0 || n >= sFInventoryConstants$ItemStateTypesArray.length) {
            nhv.aav(5, "ItemStateTypes", "getItemStateType() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$ItemStateTypesArray[n];
    }

    private static /* synthetic */ SFInventoryConstants$ItemStateTypes[] fnd() {
        return new SFInventoryConstants$ItemStateTypes[]{ITEM_ATTACHED, ITEM_DETACHED, ITEM_UNSHEATHED};
    }

    static {
        ond = SFInventoryConstants$ItemStateTypes.fnd();
    }
}

