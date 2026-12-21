// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$BlockingGroupTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_ONLY_SELF = new SFSkillConstants$BlockingGroupTypes("BLOCK_ONLY_SELF", 0);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_AOESPELLS = new SFSkillConstants$BlockingGroupTypes("BLOCK_AOESPELLS", 1);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_AOEBLINDSPELLS = new SFSkillConstants$BlockingGroupTypes("BLOCK_AOEBLINDSPELLS", 2);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_MELEEPOWERS = new SFSkillConstants$BlockingGroupTypes("BLOCK_MELEEPOWERS", 3);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_POWERSPELLS = new SFSkillConstants$BlockingGroupTypes("BLOCK_POWERSPELLS", 4);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_MIDPOWERSPELLS = new SFSkillConstants$BlockingGroupTypes("BLOCK_MIDPOWERSPELLS", 5);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_SPECIAL_MOVEMENT = new SFSkillConstants$BlockingGroupTypes("BLOCK_SPECIAL_MOVEMENT", 6);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_SPELLS_FOR_SKILLEXTENSIONS = new SFSkillConstants$BlockingGroupTypes("BLOCK_SPELLS_FOR_SKILLEXTENSIONS", 7);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_WHIRLWIND = new SFSkillConstants$BlockingGroupTypes("BLOCK_WHIRLWIND", 8);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_RAYSPELLS = new SFSkillConstants$BlockingGroupTypes("BLOCK_RAYSPELLS", 9);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_DISABLING = new SFSkillConstants$BlockingGroupTypes("BLOCK_DISABLING", 10);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_DISABLING_BLOW = new SFSkillConstants$BlockingGroupTypes("BLOCK_DISABLING_BLOW", 11);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_POWER_ATTACK = new SFSkillConstants$BlockingGroupTypes("BLOCK_POWER_ATTACK", 12);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_SEIZE = new SFSkillConstants$BlockingGroupTypes("BLOCK_SEIZE", 13);
    public static final /* enum */ SFSkillConstants$BlockingGroupTypes BLOCK_KNOCKBACK = new SFSkillConstants$BlockingGroupTypes("BLOCK_KNOCKBACK", 14);
    private static final /* synthetic */ SFSkillConstants$BlockingGroupTypes[] wqq;

    public static SFSkillConstants$BlockingGroupTypes[] values() {
        return (SFSkillConstants$BlockingGroupTypes[])wqq.clone();
    }

    public static SFSkillConstants$BlockingGroupTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$BlockingGroupTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$BlockingGroupTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$BlockingGroupTypes getBlockingGroupType(int n) {
        SFSkillConstants$BlockingGroupTypes[] sFSkillConstants$BlockingGroupTypesArray = (SFSkillConstants$BlockingGroupTypes[])SFSkillConstants$BlockingGroupTypes.class.getEnumConstants();
        if (n < 0 || n >= sFSkillConstants$BlockingGroupTypesArray.length) {
            nhv.aav(5, "BlockingGroupTypes", "getBlockingGroupType() Ordinal is invalid.");
            return null;
        }
        return sFSkillConstants$BlockingGroupTypesArray[n];
    }

    public static SFSkillConstants$BlockingGroupTypes getBlockingGroupType(String string) {
        if (string == null) {
            nhv.aav(5, "BlockingGroupTypes", "getBlockingGroupType() BlockingGroupName is null.");
            return null;
        }
        SFSkillConstants$BlockingGroupTypes[] sFSkillConstants$BlockingGroupTypesArray = SFSkillConstants$BlockingGroupTypes.values();
        int n = sFSkillConstants$BlockingGroupTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$BlockingGroupTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$BlockingGroupTypesArray[i];
        }
        nhv.aav(5, "BlockingGroupTypes", "getBlockingGroupType() BlockingGroupName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$BlockingGroupTypes[] iph() {
        return new SFSkillConstants$BlockingGroupTypes[]{BLOCK_ONLY_SELF, BLOCK_AOESPELLS, BLOCK_AOEBLINDSPELLS, BLOCK_MELEEPOWERS, BLOCK_POWERSPELLS, BLOCK_MIDPOWERSPELLS, BLOCK_SPECIAL_MOVEMENT, BLOCK_SPELLS_FOR_SKILLEXTENSIONS, BLOCK_WHIRLWIND, BLOCK_RAYSPELLS, BLOCK_DISABLING, BLOCK_DISABLING_BLOW, BLOCK_POWER_ATTACK, BLOCK_SEIZE, BLOCK_KNOCKBACK};
    }

    static {
        wqq = SFSkillConstants$BlockingGroupTypes.iph();
    }
}

