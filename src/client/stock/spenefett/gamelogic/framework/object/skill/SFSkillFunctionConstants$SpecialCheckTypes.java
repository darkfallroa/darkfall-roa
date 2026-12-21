// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillFunctionConstants$SpecialCheckTypes
extends Enum {
    public static final /* enum */ SFSkillFunctionConstants$SpecialCheckTypes GUN_RELOAD_TIME = new SFSkillFunctionConstants$SpecialCheckTypes("GUN_RELOAD_TIME", 0);
    public static final /* enum */ SFSkillFunctionConstants$SpecialCheckTypes TOTAL_ENCUMBRANCE = new SFSkillFunctionConstants$SpecialCheckTypes("TOTAL_ENCUMBRANCE", 1);
    public static final /* enum */ SFSkillFunctionConstants$SpecialCheckTypes UNSPAWN_TIMER_LENGTH = new SFSkillFunctionConstants$SpecialCheckTypes("UNSPAWN_TIMER_LENGTH", 2);
    public static final /* enum */ SFSkillFunctionConstants$SpecialCheckTypes WEAPON_MAGNITUDE_MODIFIER = new SFSkillFunctionConstants$SpecialCheckTypes("WEAPON_MAGNITUDE_MODIFIER", 3);
    private static final /* synthetic */ SFSkillFunctionConstants$SpecialCheckTypes[] wwv;

    public static SFSkillFunctionConstants$SpecialCheckTypes[] values() {
        return (SFSkillFunctionConstants$SpecialCheckTypes[])wwv.clone();
    }

    public static SFSkillFunctionConstants$SpecialCheckTypes valueOf(String string) {
        return Enum.valueOf(SFSkillFunctionConstants$SpecialCheckTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillFunctionConstants$SpecialCheckTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillFunctionConstants$SpecialCheckTypes getSpecialCheckType(String string) {
        if (string == null) {
            nhv.aav(5, "SpecialCheckTypes", "getSpecialCheckType() SpecialCheckName is null.");
            return null;
        }
        SFSkillFunctionConstants$SpecialCheckTypes[] sFSkillFunctionConstants$SpecialCheckTypesArray = SFSkillFunctionConstants$SpecialCheckTypes.values();
        int n = sFSkillFunctionConstants$SpecialCheckTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillFunctionConstants$SpecialCheckTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillFunctionConstants$SpecialCheckTypesArray[i];
        }
        nhv.aav(5, "SpecialCheckTypes", "getSpecialCheckType() SpecialCheckName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillFunctionConstants$SpecialCheckTypes[] iqi() {
        return new SFSkillFunctionConstants$SpecialCheckTypes[]{GUN_RELOAD_TIME, TOTAL_ENCUMBRANCE, UNSPAWN_TIMER_LENGTH, WEAPON_MAGNITUDE_MODIFIER};
    }

    static {
        wwv = SFSkillFunctionConstants$SpecialCheckTypes.iqi();
    }
}

