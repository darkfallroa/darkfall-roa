// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public enum SFInventoryConstants$ItemStateTypes {
    ITEM_ATTACHED,
    ITEM_DETACHED,
    ITEM_UNSHEATHED;


    public static SFInventoryConstants$ItemStateTypes getItemStateType(String string) {
        if (string == null) {
            dkh.c(5, "ItemStateTypes", "getItemStateType() ItemStateName is null.");
            return null;
        }
        SFInventoryConstants$ItemStateTypes[] sFInventoryConstants$ItemStateTypesArray = SFInventoryConstants$ItemStateTypes.values();
        int n2 = sFInventoryConstants$ItemStateTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFInventoryConstants$ItemStateTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$ItemStateTypesArray[i2];
        }
        dkh.c(5, "ItemStateTypes", "getItemStateType() ItemStateName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$ItemStateTypes getItemStateType(int n2) {
        SFInventoryConstants$ItemStateTypes[] sFInventoryConstants$ItemStateTypesArray = SFInventoryConstants$ItemStateTypes.values();
        if (n2 < 0 || n2 >= sFInventoryConstants$ItemStateTypesArray.length) {
            dkh.c(5, "ItemStateTypes", "getItemStateType() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$ItemStateTypesArray[n2];
    }
}

