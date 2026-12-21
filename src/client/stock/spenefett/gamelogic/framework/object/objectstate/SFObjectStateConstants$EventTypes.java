// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public final class SFObjectStateConstants$EventTypes
extends Enum {
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_FLYINGSKILL_STARTED = new SFObjectStateConstants$EventTypes("EVENT_FLYINGSKILL_STARTED", 0);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_FLYINGSKILL_STOPPED = new SFObjectStateConstants$EventTypes("EVENT_FLYINGSKILL_STOPPED", 1);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_MOVEMENTSKILL_STARTED = new SFObjectStateConstants$EventTypes("EVENT_MOVEMENTSKILL_STARTED", 2);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_MOVEMENTSKILL_STOPPED = new SFObjectStateConstants$EventTypes("EVENT_MOVEMENTSKILL_STOPPED", 3);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STARTED_CLIMBING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STARTED_CLIMBING", 4);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STOPPED_CLIMBING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STOPPED_CLIMBING", 5);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STARTED_MOVING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STARTED_MOVING", 6);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STOPPED_MOVING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STOPPED_MOVING", 7);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_GAINED_CONTACT = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_GAINED_CONTACT", 8);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_LOST_CONTACT = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_LOST_CONTACT", 9);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_MAGIC_STAFF_SHEATHED = new SFObjectStateConstants$EventTypes("EVENT_MAGIC_STAFF_SHEATHED", 10);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_MAGIC_STAFF_UNSHEATHED = new SFObjectStateConstants$EventTypes("EVENT_MAGIC_STAFF_UNSHEATHED", 11);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_TOOL_ATTACHED = new SFObjectStateConstants$EventTypes("EVENT_TOOL_ATTACHED", 12);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_TOOL_DETACHED = new SFObjectStateConstants$EventTypes("EVENT_TOOL_DETACHED", 13);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_WEAPON_SHEATHED = new SFObjectStateConstants$EventTypes("EVENT_WEAPON_SHEATHED", 14);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_WEAPON_UNSHEATHED = new SFObjectStateConstants$EventTypes("EVENT_WEAPON_UNSHEATHED", 15);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_DIED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_DIED", 16);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_DYING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_DYING", 17);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_ENTERED_GANKMODE = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_ENTERED_GANKMODE", 18);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_REVIVED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_REVIVED", 19);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_RESPAWNED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_RESPAWNED", 20);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_MOUNTED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_MOUNTED", 21);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_UNMOUNTED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_UNMOUNTED", 22);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_LEANING_LEFT = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_LEANING_LEFT", 23);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_LEANING_RIGHT = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_LEANING_RIGHT", 24);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STRAIGHTENED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STRAIGHTENED", 25);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_ATTACHED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_ATTACHED", 26);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_DETACHED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_DETACHED", 27);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_CROUCHING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_CROUCHING", 28);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_GETTING_UP = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_GETTING_UP", 29);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_SITTING_DOWN = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_SITTING_DOWN", 30);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STANDING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STANDING", 31);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_LEFT_THE_WATER = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_LEFT_THE_WATER", 32);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_WADING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_WADING", 33);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_STARTED_SWIMMING = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_STARTED_SWIMMING", 34);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_DIVED = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_DIVED", 35);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_POSTUREMODE_CHANGED = new SFObjectStateConstants$EventTypes("EVENT_POSTUREMODE_CHANGED", 36);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_ENTERED_LIMBO = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_ENTERED_LIMBO", 37);
    public static final /* enum */ SFObjectStateConstants$EventTypes EVENT_OBJECT_LEFT_LIMBO = new SFObjectStateConstants$EventTypes("EVENT_OBJECT_LEFT_LIMBO", 38);
    private static final /* synthetic */ SFObjectStateConstants$EventTypes[] qjh;

    public static SFObjectStateConstants$EventTypes[] values() {
        return (SFObjectStateConstants$EventTypes[])qjh.clone();
    }

    public static SFObjectStateConstants$EventTypes valueOf(String string) {
        return Enum.valueOf(SFObjectStateConstants$EventTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectStateConstants$EventTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFObjectStateConstants$EventTypes getEventType(String string) {
        if (string == null) {
            nhv.aav(5, "EventTypes", "getEventType() EventName is null.");
            return null;
        }
        SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = (SFObjectStateConstants$EventTypes[])SFObjectStateConstants$EventTypes.class.getEnumConstants();
        int n = sFObjectStateConstants$EventTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFObjectStateConstants$EventTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFObjectStateConstants$EventTypesArray[i];
        }
        nhv.aav(5, "EventTypes", "getEventType() EventName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFObjectStateConstants$EventTypes[] goq() {
        return new SFObjectStateConstants$EventTypes[]{EVENT_FLYINGSKILL_STARTED, EVENT_FLYINGSKILL_STOPPED, EVENT_MOVEMENTSKILL_STARTED, EVENT_MOVEMENTSKILL_STOPPED, EVENT_OBJECT_STARTED_CLIMBING, EVENT_OBJECT_STOPPED_CLIMBING, EVENT_OBJECT_STARTED_MOVING, EVENT_OBJECT_STOPPED_MOVING, EVENT_OBJECT_GAINED_CONTACT, EVENT_OBJECT_LOST_CONTACT, EVENT_MAGIC_STAFF_SHEATHED, EVENT_MAGIC_STAFF_UNSHEATHED, EVENT_TOOL_ATTACHED, EVENT_TOOL_DETACHED, EVENT_WEAPON_SHEATHED, EVENT_WEAPON_UNSHEATHED, EVENT_OBJECT_DIED, EVENT_OBJECT_DYING, EVENT_OBJECT_ENTERED_GANKMODE, EVENT_OBJECT_REVIVED, EVENT_OBJECT_RESPAWNED, EVENT_OBJECT_MOUNTED, EVENT_OBJECT_UNMOUNTED, EVENT_OBJECT_LEANING_LEFT, EVENT_OBJECT_LEANING_RIGHT, EVENT_OBJECT_STRAIGHTENED, EVENT_OBJECT_ATTACHED, EVENT_OBJECT_DETACHED, EVENT_OBJECT_CROUCHING, EVENT_OBJECT_GETTING_UP, EVENT_OBJECT_SITTING_DOWN, EVENT_OBJECT_STANDING, EVENT_OBJECT_LEFT_THE_WATER, EVENT_OBJECT_WADING, EVENT_OBJECT_STARTED_SWIMMING, EVENT_OBJECT_DIVED, EVENT_POSTUREMODE_CHANGED, EVENT_OBJECT_ENTERED_LIMBO, EVENT_OBJECT_LEFT_LIMBO};
    }

    static {
        qjh = SFObjectStateConstants$EventTypes.goq();
    }
}

