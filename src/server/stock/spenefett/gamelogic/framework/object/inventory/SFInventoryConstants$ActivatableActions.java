// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public enum SFInventoryConstants$ActivatableActions {
    ACTIVATABLE_ACTION_NONE,
    ACTIVATABLE_ACTION_ATTACH,
    ACTIVATABLE_ACTION_BIND,
    ACTIVATABLE_ACTION_CONSUME,
    ACTIVATABLE_ACTION_OPEN,
    ACTIVATABLE_ACTION_READ,
    ACTIVATABLE_ACTION_VIEW,
    ACTIVATABLE_ACTION_START_CONQUEST,
    ACTIVATABLE_ACTION_START_CRAFTING,
    ACTIVATABLE_ACTION_TELEPORT,
    ACTIVATABLE_ACTION_USE;


    public static SFInventoryConstants$ActivatableActions getActivatableAction(String string) {
        if (string == null) {
            dkh.c(5, "ActivatableActions", "getActivatableAction() ActivatableActionName is null.");
            return null;
        }
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        int n2 = sFInventoryConstants$ActivatableActionsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFInventoryConstants$ActivatableActionsArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$ActivatableActionsArray[i2];
        }
        dkh.c(5, "ActivatableActions", "getActivatableAction() ActivatableActionName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$ActivatableActions getActivatableAction(int n2) {
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        if (n2 < 0 || n2 >= sFInventoryConstants$ActivatableActionsArray.length) {
            dkh.c(5, "ActivatableActions", "getActivatableAction() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$ActivatableActionsArray[n2];
    }

    public static String[] getActivatableActionNames() {
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        String[] stringArray = new String[sFInventoryConstants$ActivatableActionsArray.length];
        int n2 = sFInventoryConstants$ActivatableActionsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFInventoryConstants$ActivatableActionsArray[i2].name();
        }
        return stringArray;
    }
}

