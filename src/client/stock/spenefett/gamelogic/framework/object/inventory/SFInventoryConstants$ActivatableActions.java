// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public final class SFInventoryConstants$ActivatableActions
extends Enum {
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_NONE = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_NONE", 0);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_ATTACH = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_ATTACH", 1);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_BIND = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_BIND", 2);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_CONSUME = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_CONSUME", 3);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_MOUNT_CONSUME = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_MOUNT_CONSUME", 4);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_OPEN = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_OPEN", 5);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_READ = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_READ", 6);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_VIEW = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_VIEW", 7);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_START_CONQUEST = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_START_CONQUEST", 8);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_EXTEND_CONQUEST_TIMER = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_EXTEND_CONQUEST_TIMER", 9);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_PROTECT_CITY_FROM_CONQUEST = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_PROTECT_CITY_FROM_CONQUEST", 10);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_START_CRAFTING = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_START_CRAFTING", 11);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_TELEPORT = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_TELEPORT", 12);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_USE = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_USE", 13);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_INTERACT = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_INTERACT", 14);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_OPEN_PACKAGE = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_OPEN_PACKAGE", 15);
    public static final /* enum */ SFInventoryConstants$ActivatableActions ACTIVATABLE_ACTION_CONQUER_GLYPH = new SFInventoryConstants$ActivatableActions("ACTIVATABLE_ACTION_CONQUER_GLYPH", 16);
    private static final /* synthetic */ SFInventoryConstants$ActivatableActions[] onb;

    public static SFInventoryConstants$ActivatableActions[] values() {
        return (SFInventoryConstants$ActivatableActions[])onb.clone();
    }

    public static SFInventoryConstants$ActivatableActions valueOf(String string) {
        return Enum.valueOf(SFInventoryConstants$ActivatableActions.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInventoryConstants$ActivatableActions() {
        void var2_-1;
        void var1_-1;
    }

    public static SFInventoryConstants$ActivatableActions getActivatableAction(String string) {
        if (string == null) {
            nhv.aav(5, "ActivatableActions", "getActivatableAction() ActivatableActionName is null.");
            return null;
        }
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        int n = sFInventoryConstants$ActivatableActionsArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFInventoryConstants$ActivatableActionsArray[i].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$ActivatableActionsArray[i];
        }
        nhv.aav(5, "ActivatableActions", "getActivatableAction() ActivatableActionName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$ActivatableActions getActivatableAction(int n) {
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        if (n < 0 || n >= sFInventoryConstants$ActivatableActionsArray.length) {
            nhv.aav(5, "ActivatableActions", "getActivatableAction() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$ActivatableActionsArray[n];
    }

    public static String[] getActivatableActionNames() {
        SFInventoryConstants$ActivatableActions[] sFInventoryConstants$ActivatableActionsArray = SFInventoryConstants$ActivatableActions.values();
        String[] stringArray = new String[sFInventoryConstants$ActivatableActionsArray.length];
        int n = sFInventoryConstants$ActivatableActionsArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFInventoryConstants$ActivatableActionsArray[i].name();
        }
        return stringArray;
    }

    private static /* synthetic */ SFInventoryConstants$ActivatableActions[] fnb() {
        return new SFInventoryConstants$ActivatableActions[]{ACTIVATABLE_ACTION_NONE, ACTIVATABLE_ACTION_ATTACH, ACTIVATABLE_ACTION_BIND, ACTIVATABLE_ACTION_CONSUME, ACTIVATABLE_ACTION_MOUNT_CONSUME, ACTIVATABLE_ACTION_OPEN, ACTIVATABLE_ACTION_READ, ACTIVATABLE_ACTION_VIEW, ACTIVATABLE_ACTION_START_CONQUEST, ACTIVATABLE_ACTION_EXTEND_CONQUEST_TIMER, ACTIVATABLE_ACTION_PROTECT_CITY_FROM_CONQUEST, ACTIVATABLE_ACTION_START_CRAFTING, ACTIVATABLE_ACTION_TELEPORT, ACTIVATABLE_ACTION_USE, ACTIVATABLE_ACTION_INTERACT, ACTIVATABLE_ACTION_OPEN_PACKAGE, ACTIVATABLE_ACTION_CONQUER_GLYPH};
    }

    static {
        onb = SFInventoryConstants$ActivatableActions.fnb();
    }
}

