// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public final class SFSkillController$SkillControllerTypes
extends Enum {
    public static final /* enum */ SFSkillController$SkillControllerTypes SKILLCONTROLLER_CHARGING = new SFSkillController$SkillControllerTypes("SKILLCONTROLLER_CHARGING", 0);
    public static final /* enum */ SFSkillController$SkillControllerTypes SKILLCONTROLLER_SIMPLE = new SFSkillController$SkillControllerTypes("SKILLCONTROLLER_SIMPLE", 1);
    private static final /* synthetic */ SFSkillController$SkillControllerTypes[] xqk;

    public static SFSkillController$SkillControllerTypes[] values() {
        return (SFSkillController$SkillControllerTypes[])xqk.clone();
    }

    public static SFSkillController$SkillControllerTypes valueOf(String string) {
        return Enum.valueOf(SFSkillController$SkillControllerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillController$SkillControllerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillController$SkillControllerTypes getSkillControllerType(String string) {
        if (string == null) {
            return null;
        }
        SFSkillController$SkillControllerTypes[] sFSkillController$SkillControllerTypesArray = SFSkillController$SkillControllerTypes.values();
        for (int i = 0; i < sFSkillController$SkillControllerTypesArray.length; ++i) {
            if (!sFSkillController$SkillControllerTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillController$SkillControllerTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFSkillController$SkillControllerTypes[] izy() {
        return new SFSkillController$SkillControllerTypes[]{SKILLCONTROLLER_CHARGING, SKILLCONTROLLER_SIMPLE};
    }

    static {
        xqk = SFSkillController$SkillControllerTypes.izy();
    }
}

