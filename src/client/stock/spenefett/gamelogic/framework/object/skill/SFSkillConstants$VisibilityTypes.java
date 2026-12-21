// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$VisibilityTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$VisibilityTypes VISIBILITY_PUBLIC = new SFSkillConstants$VisibilityTypes("VISIBILITY_PUBLIC", 0);
    public static final /* enum */ SFSkillConstants$VisibilityTypes VISIBILITY_CLAN = new SFSkillConstants$VisibilityTypes("VISIBILITY_CLAN", 1);
    public static final /* enum */ SFSkillConstants$VisibilityTypes VISIBILITY_PARTY = new SFSkillConstants$VisibilityTypes("VISIBILITY_PARTY", 2);
    public static final /* enum */ SFSkillConstants$VisibilityTypes VISIBILITY_PRIVATE = new SFSkillConstants$VisibilityTypes("VISIBILITY_PRIVATE", 3);
    private static final /* synthetic */ SFSkillConstants$VisibilityTypes[] wrn;

    public static SFSkillConstants$VisibilityTypes[] values() {
        return (SFSkillConstants$VisibilityTypes[])wrn.clone();
    }

    public static SFSkillConstants$VisibilityTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$VisibilityTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$VisibilityTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$VisibilityTypes getVisibilityType(String string) {
        if (string == null) {
            nhv.aav(5, "VisibilityTypes", "getVisibilityType() VisibilityName is null.");
            return null;
        }
        SFSkillConstants$VisibilityTypes[] sFSkillConstants$VisibilityTypesArray = SFSkillConstants$VisibilityTypes.values();
        int n = sFSkillConstants$VisibilityTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$VisibilityTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$VisibilityTypesArray[i];
        }
        nhv.aav(5, "VisibilityTypes", "getVisibilityType() VisibilityName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$VisibilityTypes[] iqa() {
        return new SFSkillConstants$VisibilityTypes[]{VISIBILITY_PUBLIC, VISIBILITY_CLAN, VISIBILITY_PARTY, VISIBILITY_PRIVATE};
    }

    static {
        wrn = SFSkillConstants$VisibilityTypes.iqa();
    }
}

