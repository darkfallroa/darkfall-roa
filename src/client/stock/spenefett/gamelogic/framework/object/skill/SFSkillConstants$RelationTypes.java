// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$RelationTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$RelationTypes DEFAULT_WEAPON_SKILL = new SFSkillConstants$RelationTypes("DEFAULT_WEAPON_SKILL", 0);
    public static final /* enum */ SFSkillConstants$RelationTypes DURABLE_SKILL = new SFSkillConstants$RelationTypes("DURABLE_SKILL", 1);
    public static final /* enum */ SFSkillConstants$RelationTypes HARVESTING_SKILL = new SFSkillConstants$RelationTypes("HARVESTING_SKILL", 2);
    public static final /* enum */ SFSkillConstants$RelationTypes INTENSIFY_SKILL = new SFSkillConstants$RelationTypes("INTENSIFY_SKILL", 3);
    public static final /* enum */ SFSkillConstants$RelationTypes MAGIC_SCHOOL_SKILL = new SFSkillConstants$RelationTypes("MAGIC_SCHOOL_SKILL", 4);
    public static final /* enum */ SFSkillConstants$RelationTypes MANA_EFFICIENCY_SKILL = new SFSkillConstants$RelationTypes("MANA_EFFICIENCY_SKILL", 5);
    public static final /* enum */ SFSkillConstants$RelationTypes MASTERY_SKILL = new SFSkillConstants$RelationTypes("MASTERY_SKILL", 6);
    public static final /* enum */ SFSkillConstants$RelationTypes QUICKEN_SKILL = new SFSkillConstants$RelationTypes("QUICKEN_SKILL", 7);
    public static final /* enum */ SFSkillConstants$RelationTypes SPECIAL_ATTACKS_SKILL = new SFSkillConstants$RelationTypes("SPECIAL_ATTACKS_SKILL", 8);
    private static final /* synthetic */ SFSkillConstants$RelationTypes[] wrb;

    public static SFSkillConstants$RelationTypes[] values() {
        return (SFSkillConstants$RelationTypes[])wrb.clone();
    }

    public static SFSkillConstants$RelationTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$RelationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$RelationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$RelationTypes getRelationType(String string) {
        if (string == null) {
            nhv.aav(5, "RelationTypes", "getRelationType() RelationName is null.");
            return null;
        }
        SFSkillConstants$RelationTypes[] sFSkillConstants$RelationTypesArray = SFSkillConstants$RelationTypes.values();
        int n = sFSkillConstants$RelationTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$RelationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$RelationTypesArray[i];
        }
        nhv.aav(5, "RelationTypes", "getRelationType() RelationName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isImportantRelation(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes) {
        switch (sFSkillConstants$RelationTypes.ordinal()) {
            case 0: 
            case 4: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFSkillConstants$RelationTypes[] ipr() {
        return new SFSkillConstants$RelationTypes[]{DEFAULT_WEAPON_SKILL, DURABLE_SKILL, HARVESTING_SKILL, INTENSIFY_SKILL, MAGIC_SCHOOL_SKILL, MANA_EFFICIENCY_SKILL, MASTERY_SKILL, QUICKEN_SKILL, SPECIAL_ATTACKS_SKILL};
    }

    static {
        wrb = SFSkillConstants$RelationTypes.ipr();
    }
}

