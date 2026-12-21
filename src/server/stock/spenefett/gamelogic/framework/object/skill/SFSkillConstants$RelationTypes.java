// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$RelationTypes {
    DEFAULT_WEAPON_SKILL,
    DURABLE_SKILL,
    HARVESTING_SKILL,
    INTENSIFY_SKILL,
    MAGIC_SCHOOL_SKILL,
    MANA_EFFICIENCY_SKILL,
    MASTERY_SKILL,
    QUICKEN_SKILL,
    SPECIAL_ATTACKS_SKILL;


    public static SFSkillConstants$RelationTypes getRelationType(String string) {
        if (string == null) {
            dkh.c(5, "RelationTypes", "getRelationType() RelationName is null.");
            return null;
        }
        SFSkillConstants$RelationTypes[] sFSkillConstants$RelationTypesArray = SFSkillConstants$RelationTypes.values();
        int n2 = sFSkillConstants$RelationTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$RelationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$RelationTypesArray[i2];
        }
        dkh.c(5, "RelationTypes", "getRelationType() RelationName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isImportantRelation(SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes) {
        switch (sFSkillConstants$RelationTypes) {
            case DEFAULT_WEAPON_SKILL: 
            case MAGIC_SCHOOL_SKILL: {
                return true;
            }
        }
        return false;
    }
}

