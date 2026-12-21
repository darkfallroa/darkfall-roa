// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public enum SFObjectStateConstants$OperationTypes {
    HANDLE_OBJECT_STOPPED_MOVING,
    HANDLE_FLYINGMODE_CHANGED,
    HANDLE_LEANINGMODE_CHANGED,
    HANDLE_LIFEMODE_CHANGED,
    HANDLE_POSTUREMODE_CHANGED,
    HANDLE_WATERCONTACTMODE_CHANGED,
    HANDLE_WEAPONMODE_CHANGED,
    NOTIFY_BOBBERMANAGER,
    START_FLYING_ANIMATION,
    STOP_CLIMBING,
    STOP_CURRENT_MOVEMENTSKILL,
    UPDATE_MAXCONTACTVELOCITY;


    public static SFObjectStateConstants$OperationTypes getOperationType(String string) {
        if (string == null) {
            dkh.c(5, "OperationTypes", "getOperationType() OperationName is null.");
            return null;
        }
        SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = SFObjectStateConstants$OperationTypes.values();
        int n2 = sFObjectStateConstants$OperationTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFObjectStateConstants$OperationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFObjectStateConstants$OperationTypesArray[i2];
        }
        dkh.c(5, "OperationTypes", "getOperationType() OperationName '" + string + "' is invalid.");
        return null;
    }
}

