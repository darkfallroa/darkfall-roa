// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$TimeStepListTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$TimeStepListTypes TIMESTEPLIST_MELEE = new SFSkillConstants$TimeStepListTypes("TIMESTEPLIST_MELEE", 0);
    public static final /* enum */ SFSkillConstants$TimeStepListTypes TIMESTEPLIST_RANGED = new SFSkillConstants$TimeStepListTypes("TIMESTEPLIST_RANGED", 1);
    public static final /* enum */ SFSkillConstants$TimeStepListTypes TIMESTEPLIST_SPELL = new SFSkillConstants$TimeStepListTypes("TIMESTEPLIST_SPELL", 2);
    private static final /* synthetic */ SFSkillConstants$TimeStepListTypes[] wrm;

    public static SFSkillConstants$TimeStepListTypes[] values() {
        return (SFSkillConstants$TimeStepListTypes[])wrm.clone();
    }

    public static SFSkillConstants$TimeStepListTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$TimeStepListTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$TimeStepListTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$TimeStepListTypes getTimeStepListType(String string) {
        if (string == null) {
            nhv.aav(5, "TimeStepListTypes", "getTimeStepListType() TimeStepListName is null.");
            return null;
        }
        SFSkillConstants$TimeStepListTypes[] sFSkillConstants$TimeStepListTypesArray = SFSkillConstants$TimeStepListTypes.values();
        int n = sFSkillConstants$TimeStepListTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$TimeStepListTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TimeStepListTypesArray[i];
        }
        nhv.aav(5, "TimeStepListTypes", "getTimeStepListType() TimeStepListName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$TimeStepListTypes[] ipz() {
        return new SFSkillConstants$TimeStepListTypes[]{TIMESTEPLIST_MELEE, TIMESTEPLIST_RANGED, TIMESTEPLIST_SPELL};
    }

    static {
        wrm = SFSkillConstants$TimeStepListTypes.ipz();
    }
}

