// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public enum SFObjectStateConstants$EventTypes {
    EVENT_FLYINGSKILL_STARTED,
    EVENT_FLYINGSKILL_STOPPED,
    EVENT_MOVEMENTSKILL_STARTED,
    EVENT_MOVEMENTSKILL_STOPPED,
    EVENT_OBJECT_STARTED_CLIMBING,
    EVENT_OBJECT_STOPPED_CLIMBING,
    EVENT_OBJECT_STARTED_MOVING,
    EVENT_OBJECT_STOPPED_MOVING,
    EVENT_OBJECT_GAINED_CONTACT,
    EVENT_OBJECT_LOST_CONTACT,
    EVENT_MAGIC_STAFF_SHEATHED,
    EVENT_MAGIC_STAFF_UNSHEATHED,
    EVENT_TOOL_ATTACHED,
    EVENT_TOOL_DETACHED,
    EVENT_WEAPON_SHEATHED,
    EVENT_WEAPON_UNSHEATHED,
    EVENT_OBJECT_DIED,
    EVENT_OBJECT_DYING,
    EVENT_OBJECT_ENTERED_GANKMODE,
    EVENT_OBJECT_REVIVED,
    EVENT_OBJECT_RESPAWNED,
    EVENT_OBJECT_MOUNTED,
    EVENT_OBJECT_UNMOUNTED,
    EVENT_OBJECT_LEANING_LEFT,
    EVENT_OBJECT_LEANING_RIGHT,
    EVENT_OBJECT_STRAIGHTENED,
    EVENT_OBJECT_ATTACHED,
    EVENT_OBJECT_DETACHED,
    EVENT_OBJECT_CROUCHING,
    EVENT_OBJECT_GETTING_UP,
    EVENT_OBJECT_SITTING_DOWN,
    EVENT_OBJECT_STANDING,
    EVENT_OBJECT_LEFT_THE_WATER,
    EVENT_OBJECT_WADING,
    EVENT_OBJECT_STARTED_SWIMMING,
    EVENT_OBJECT_DIVED,
    EVENT_POSTUREMODE_CHANGED,
    EVENT_OBJECT_ENTERED_LIMBO,
    EVENT_OBJECT_LEFT_LIMBO;


    public static SFObjectStateConstants$EventTypes getEventType(String string) {
        if (string == null) {
            dkh.c(5, "EventTypes", "getEventType() EventName is null.");
            return null;
        }
        SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = (SFObjectStateConstants$EventTypes[])SFObjectStateConstants$EventTypes.class.getEnumConstants();
        int n2 = sFObjectStateConstants$EventTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFObjectStateConstants$EventTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFObjectStateConstants$EventTypesArray[i2];
        }
        dkh.c(5, "EventTypes", "getEventType() EventName '" + string + "' is invalid.");
        return null;
    }
}

