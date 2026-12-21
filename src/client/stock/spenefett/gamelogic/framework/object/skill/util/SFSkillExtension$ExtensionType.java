// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public final class SFSkillExtension$ExtensionType
extends Enum {
    public static final /* enum */ SFSkillExtension$ExtensionType ALLOW_JUMPING = new SFSkillExtension$ExtensionType("ALLOW_JUMPING", 0);
    public static final /* enum */ SFSkillExtension$ExtensionType EXTRA_DAMAGE = new SFSkillExtension$ExtensionType("EXTRA_DAMAGE", 1);
    public static final /* enum */ SFSkillExtension$ExtensionType FASTER_MISSILE = new SFSkillExtension$ExtensionType("FASTER_MISSILE", 2);
    public static final /* enum */ SFSkillExtension$ExtensionType LONGER_MAX_TRAVEL = new SFSkillExtension$ExtensionType("LONGER_MAX_TRAVEL", 3);
    public static final /* enum */ SFSkillExtension$ExtensionType ALLOW_FIRING_UNDER_WATER = new SFSkillExtension$ExtensionType("ALLOW_FIRING_UNDER_WATER", 4);
    public static final /* enum */ SFSkillExtension$ExtensionType CONSUME_LESS_STAMINA = new SFSkillExtension$ExtensionType("CONSUME_LESS_STAMINA", 5);
    public static final /* enum */ SFSkillExtension$ExtensionType DESTROYER = new SFSkillExtension$ExtensionType("DESTROYER", 6);
    public static final /* enum */ SFSkillExtension$ExtensionType DOUBLE_JUMP = new SFSkillExtension$ExtensionType("DOUBLE_JUMP", 7);
    public static final /* enum */ SFSkillExtension$ExtensionType GUARDSMAN = new SFSkillExtension$ExtensionType("GUARDSMAN", 8);
    public static final /* enum */ SFSkillExtension$ExtensionType INDESTRUCTIBLE = new SFSkillExtension$ExtensionType("INDESTRUCTIBLE", 9);
    public static final /* enum */ SFSkillExtension$ExtensionType MAGE_HUNTER = new SFSkillExtension$ExtensionType("MAGE_HUNTER", 10);
    public static final /* enum */ SFSkillExtension$ExtensionType MAGE_KILLER = new SFSkillExtension$ExtensionType("MAGE_KILLER", 11);
    public static final /* enum */ SFSkillExtension$ExtensionType MANA_SHIELD = new SFSkillExtension$ExtensionType("MANA_SHIELD", 12);
    public static final /* enum */ SFSkillExtension$ExtensionType MASTER_SCOUT = new SFSkillExtension$ExtensionType("MASTER_SCOUT", 13);
    public static final /* enum */ SFSkillExtension$ExtensionType SIDE_STEP = new SFSkillExtension$ExtensionType("SIDE_STEP", 14);
    public static final /* enum */ SFSkillExtension$ExtensionType UNFAZED = new SFSkillExtension$ExtensionType("UNFAZED", 15);
    private static final /* synthetic */ SFSkillExtension$ExtensionType[] xra;

    public static SFSkillExtension$ExtensionType[] values() {
        return (SFSkillExtension$ExtensionType[])xra.clone();
    }

    public static SFSkillExtension$ExtensionType valueOf(String string) {
        return Enum.valueOf(SFSkillExtension$ExtensionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillExtension$ExtensionType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillExtension$ExtensionType getExtensionType(int n) {
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = SFSkillExtension$ExtensionType.values();
        if (n < 0 || n >= sFSkillExtension$ExtensionTypeArray.length) {
            nhv.aav(5, "ExtensionType", "getExtensionType() Ordinal is invalid.");
            return null;
        }
        return sFSkillExtension$ExtensionTypeArray[n];
    }

    public static SFSkillExtension$ExtensionType getExtensionType(String string) {
        if (string == null) {
            nhv.aav(5, "ExtensionType", "getExtensionType() ExtensionName is null.");
            return null;
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = SFSkillExtension$ExtensionType.values();
        int n = sFSkillExtension$ExtensionTypeArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillExtension$ExtensionTypeArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillExtension$ExtensionTypeArray[i];
        }
        nhv.aav(5, "ExtensionType", "getExtensionType() ExtensionName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillExtension$ExtensionType[] getExtensionTypes(int[] nArray) {
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n = sFSkillExtension$ExtensionTypeArray.length;
        for (int i = 0; i < n; ++i) {
            sFSkillExtension$ExtensionTypeArray[i] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i]);
            if (sFSkillExtension$ExtensionTypeArray[i] != null) continue;
            nhv.aav(5, "ExtensionType", "getExtensionTypes() Invalid extensiontypeordinal provided: " + nArray[i]);
            return null;
        }
        return sFSkillExtension$ExtensionTypeArray;
    }

    private static /* synthetic */ SFSkillExtension$ExtensionType[] jab() {
        return new SFSkillExtension$ExtensionType[]{ALLOW_JUMPING, EXTRA_DAMAGE, FASTER_MISSILE, LONGER_MAX_TRAVEL, ALLOW_FIRING_UNDER_WATER, CONSUME_LESS_STAMINA, DESTROYER, DOUBLE_JUMP, GUARDSMAN, INDESTRUCTIBLE, MAGE_HUNTER, MAGE_KILLER, MANA_SHIELD, MASTER_SCOUT, SIDE_STEP, UNFAZED};
    }

    static {
        xra = SFSkillExtension$ExtensionType.jab();
    }
}

