// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$SkillPartTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_NONE = new SFSkillConstants$SkillPartTypes("SKILLPART_NONE", 0);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_CHARGING = new SFSkillConstants$SkillPartTypes("SKILLPART_CHARGING", 1);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_PRE_ATTACK = new SFSkillConstants$SkillPartTypes("SKILLPART_PRE_ATTACK", 2);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_ATTACK = new SFSkillConstants$SkillPartTypes("SKILLPART_ATTACK", 3);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_PERFORMING = new SFSkillConstants$SkillPartTypes("SKILLPART_PERFORMING", 4);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_POST_ATTACK = new SFSkillConstants$SkillPartTypes("SKILLPART_POST_ATTACK", 5);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_BLOCKING_RESTART = new SFSkillConstants$SkillPartTypes("SKILLPART_BLOCKING_RESTART", 6);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_FUNCTION_COMPLETED = new SFSkillConstants$SkillPartTypes("SKILLPART_FUNCTION_COMPLETED", 7);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_SKILL_SUCCEEDED = new SFSkillConstants$SkillPartTypes("SKILLPART_SKILL_SUCCEEDED", 8);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_SKILL_FAILED = new SFSkillConstants$SkillPartTypes("SKILLPART_SKILL_FAILED", 9);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_TARGETOBJECT_ANY_FOUND = new SFSkillConstants$SkillPartTypes("SKILLPART_TARGETOBJECT_ANY_FOUND", 10);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND = new SFSkillConstants$SkillPartTypes("SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND", 11);
    public static final /* enum */ SFSkillConstants$SkillPartTypes SKILLPART_TARGETOBJECT_NOT_FOUND = new SFSkillConstants$SkillPartTypes("SKILLPART_TARGETOBJECT_NOT_FOUND", 12);
    private static final /* synthetic */ SFSkillConstants$SkillPartTypes[] wrh;

    public static SFSkillConstants$SkillPartTypes[] values() {
        return (SFSkillConstants$SkillPartTypes[])wrh.clone();
    }

    public static SFSkillConstants$SkillPartTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$SkillPartTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$SkillPartTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$SkillPartTypes getSkillPartType(String string) {
        if (string == null) {
            nhv.aav(5, "SkillPartTypes", "getSkillPartType() SkillPartName is null.");
            return null;
        }
        SFSkillConstants$SkillPartTypes[] sFSkillConstants$SkillPartTypesArray = SFSkillConstants$SkillPartTypes.values();
        int n = sFSkillConstants$SkillPartTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$SkillPartTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$SkillPartTypesArray[i];
        }
        nhv.aav(5, "SkillPartTypes", "getSkillPartType() SkillPartName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$SkillPartTypes[] ipu() {
        return new SFSkillConstants$SkillPartTypes[]{SKILLPART_NONE, SKILLPART_CHARGING, SKILLPART_PRE_ATTACK, SKILLPART_ATTACK, SKILLPART_PERFORMING, SKILLPART_POST_ATTACK, SKILLPART_BLOCKING_RESTART, SKILLPART_FUNCTION_COMPLETED, SKILLPART_SKILL_SUCCEEDED, SKILLPART_SKILL_FAILED, SKILLPART_TARGETOBJECT_ANY_FOUND, SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, SKILLPART_TARGETOBJECT_NOT_FOUND};
    }

    static {
        wrh = SFSkillConstants$SkillPartTypes.ipu();
    }
}

