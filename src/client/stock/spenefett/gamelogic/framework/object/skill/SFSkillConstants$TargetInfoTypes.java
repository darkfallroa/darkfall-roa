// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$TargetInfoTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_DISC = new SFSkillConstants$TargetInfoTypes("TARGETINFO_DISC", 0);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_DYNAMIC = new SFSkillConstants$TargetInfoTypes("TARGETINFO_DYNAMIC", 1);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_LINE = new SFSkillConstants$TargetInfoTypes("TARGETINFO_LINE", 2);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_MISSILE = new SFSkillConstants$TargetInfoTypes("TARGETINFO_MISSILE", 3);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_MOUNT = new SFSkillConstants$TargetInfoTypes("TARGETINFO_MOUNT", 4);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_SPHERE = new SFSkillConstants$TargetInfoTypes("TARGETINFO_SPHERE", 5);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_TARGETING_CONSTRAINT = new SFSkillConstants$TargetInfoTypes("TARGETINFO_TARGETING_CONSTRAINT", 6);
    public static final /* enum */ SFSkillConstants$TargetInfoTypes TARGETINFO_WHIRLWIND = new SFSkillConstants$TargetInfoTypes("TARGETINFO_WHIRLWIND", 7);
    private static final /* synthetic */ SFSkillConstants$TargetInfoTypes[] wrk;

    public static SFSkillConstants$TargetInfoTypes[] values() {
        return (SFSkillConstants$TargetInfoTypes[])wrk.clone();
    }

    public static SFSkillConstants$TargetInfoTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$TargetInfoTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$TargetInfoTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$TargetInfoTypes getTargetInfoType(String string) {
        if (string == null) {
            nhv.aav(5, "TargetInfoTypes", "getTargetInfoType() TargetInfoName is null.");
            return null;
        }
        SFSkillConstants$TargetInfoTypes[] sFSkillConstants$TargetInfoTypesArray = SFSkillConstants$TargetInfoTypes.values();
        int n = sFSkillConstants$TargetInfoTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$TargetInfoTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TargetInfoTypesArray[i];
        }
        nhv.aav(5, "TargetInfoTypes", "getTargetInfoType() TargetInfoName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$TargetInfoTypes[] ipx() {
        return new SFSkillConstants$TargetInfoTypes[]{TARGETINFO_DISC, TARGETINFO_DYNAMIC, TARGETINFO_LINE, TARGETINFO_MISSILE, TARGETINFO_MOUNT, TARGETINFO_SPHERE, TARGETINFO_TARGETING_CONSTRAINT, TARGETINFO_WHIRLWIND};
    }

    static {
        wrk = SFSkillConstants$TargetInfoTypes.ipx();
    }
}

