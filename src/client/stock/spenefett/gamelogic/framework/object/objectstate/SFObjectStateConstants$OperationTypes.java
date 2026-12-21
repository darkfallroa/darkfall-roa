// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public final class SFObjectStateConstants$OperationTypes
extends Enum {
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_OBJECT_STOPPED_MOVING = new SFObjectStateConstants$OperationTypes("HANDLE_OBJECT_STOPPED_MOVING", 0);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_FLYINGMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_FLYINGMODE_CHANGED", 1);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_LEANINGMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_LEANINGMODE_CHANGED", 2);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_LIFEMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_LIFEMODE_CHANGED", 3);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_POSTUREMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_POSTUREMODE_CHANGED", 4);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_WATERCONTACTMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_WATERCONTACTMODE_CHANGED", 5);
    public static final /* enum */ SFObjectStateConstants$OperationTypes HANDLE_WEAPONMODE_CHANGED = new SFObjectStateConstants$OperationTypes("HANDLE_WEAPONMODE_CHANGED", 6);
    public static final /* enum */ SFObjectStateConstants$OperationTypes NOTIFY_BOBBERMANAGER = new SFObjectStateConstants$OperationTypes("NOTIFY_BOBBERMANAGER", 7);
    public static final /* enum */ SFObjectStateConstants$OperationTypes START_FLYING_ANIMATION = new SFObjectStateConstants$OperationTypes("START_FLYING_ANIMATION", 8);
    public static final /* enum */ SFObjectStateConstants$OperationTypes STOP_CLIMBING = new SFObjectStateConstants$OperationTypes("STOP_CLIMBING", 9);
    public static final /* enum */ SFObjectStateConstants$OperationTypes STOP_CURRENT_MOVEMENTSKILL = new SFObjectStateConstants$OperationTypes("STOP_CURRENT_MOVEMENTSKILL", 10);
    public static final /* enum */ SFObjectStateConstants$OperationTypes UPDATE_MAXCONTACTVELOCITY = new SFObjectStateConstants$OperationTypes("UPDATE_MAXCONTACTVELOCITY", 11);
    private static final /* synthetic */ SFObjectStateConstants$OperationTypes[] qji;

    public static SFObjectStateConstants$OperationTypes[] values() {
        return (SFObjectStateConstants$OperationTypes[])qji.clone();
    }

    public static SFObjectStateConstants$OperationTypes valueOf(String string) {
        return Enum.valueOf(SFObjectStateConstants$OperationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectStateConstants$OperationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFObjectStateConstants$OperationTypes getOperationType(String string) {
        if (string == null) {
            nhv.aav(5, "OperationTypes", "getOperationType() OperationName is null.");
            return null;
        }
        SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = SFObjectStateConstants$OperationTypes.values();
        int n = sFObjectStateConstants$OperationTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFObjectStateConstants$OperationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFObjectStateConstants$OperationTypesArray[i];
        }
        nhv.aav(5, "OperationTypes", "getOperationType() OperationName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFObjectStateConstants$OperationTypes[] gor() {
        return new SFObjectStateConstants$OperationTypes[]{HANDLE_OBJECT_STOPPED_MOVING, HANDLE_FLYINGMODE_CHANGED, HANDLE_LEANINGMODE_CHANGED, HANDLE_LIFEMODE_CHANGED, HANDLE_POSTUREMODE_CHANGED, HANDLE_WATERCONTACTMODE_CHANGED, HANDLE_WEAPONMODE_CHANGED, NOTIFY_BOBBERMANAGER, START_FLYING_ANIMATION, STOP_CLIMBING, STOP_CURRENT_MOVEMENTSKILL, UPDATE_MAXCONTACTVELOCITY};
    }

    static {
        qji = SFObjectStateConstants$OperationTypes.gor();
    }
}

