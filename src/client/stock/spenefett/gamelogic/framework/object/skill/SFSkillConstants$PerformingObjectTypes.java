// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$PerformingObjectTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_GET_UNSTUCK = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_GET_UNSTUCK", 0);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_MOVEMENT_CHECKING = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_MOVEMENT_CHECKING", 1);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_MOVEMENT_XPGAIN = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_MOVEMENT_XPGAIN", 2);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_PROGRESSBAR = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_PROGRESSBAR", 3);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_RESTING = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_RESTING", 4);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_TELEPORTATION = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_TELEPORTATION", 5);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION", 6);
    public static final /* enum */ SFSkillConstants$PerformingObjectTypes PERFORMING_OBJECT_XPGAIN_TIMED = new SFSkillConstants$PerformingObjectTypes("PERFORMING_OBJECT_XPGAIN_TIMED", 7);
    private static final /* synthetic */ SFSkillConstants$PerformingObjectTypes[] wqz;

    public static SFSkillConstants$PerformingObjectTypes[] values() {
        return (SFSkillConstants$PerformingObjectTypes[])wqz.clone();
    }

    public static SFSkillConstants$PerformingObjectTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$PerformingObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$PerformingObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$PerformingObjectTypes getPerformingObjectType(String string) {
        if (string == null) {
            nhv.aav(5, "PerformingObjectTypes", "getPerformingObjectType() PerformingObjectName is null.");
            return null;
        }
        SFSkillConstants$PerformingObjectTypes[] sFSkillConstants$PerformingObjectTypesArray = SFSkillConstants$PerformingObjectTypes.values();
        int n = sFSkillConstants$PerformingObjectTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$PerformingObjectTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$PerformingObjectTypesArray[i];
        }
        nhv.aav(5, "PerformingObjectTypes", "getPerformingObjectType() PerformingObjectName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$PerformingObjectTypes[] ipp() {
        return new SFSkillConstants$PerformingObjectTypes[]{PERFORMING_OBJECT_GET_UNSTUCK, PERFORMING_OBJECT_MOVEMENT_CHECKING, PERFORMING_OBJECT_MOVEMENT_XPGAIN, PERFORMING_OBJECT_PROGRESSBAR, PERFORMING_OBJECT_RESTING, PERFORMING_OBJECT_TELEPORTATION, PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION, PERFORMING_OBJECT_XPGAIN_TIMED};
    }

    static {
        wqz = SFSkillConstants$PerformingObjectTypes.ipp();
    }
}

