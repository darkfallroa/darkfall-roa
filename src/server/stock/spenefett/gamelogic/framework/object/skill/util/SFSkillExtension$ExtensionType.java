// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public enum SFSkillExtension$ExtensionType {
    ALLOW_JUMPING,
    EXTRA_DAMAGE,
    FASTER_MISSILE,
    LONGER_MAX_TRAVEL,
    ALLOW_FIRING_UNDER_WATER,
    CONSUME_LESS_STAMINA,
    DESTROYER,
    DOUBLE_JUMP,
    GUARDSMAN,
    INDESTRUCTIBLE,
    MAGE_HUNTER,
    MAGE_KILLER,
    MANA_SHIELD,
    MASTER_SCOUT,
    SIDE_STEP,
    UNFAZED;


    public static SFSkillExtension$ExtensionType getExtensionType(int n2) {
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = SFSkillExtension$ExtensionType.values();
        if (n2 < 0 || n2 >= sFSkillExtension$ExtensionTypeArray.length) {
            dkh.c(5, "ExtensionType", "getExtensionType() Ordinal is invalid.");
            return null;
        }
        return sFSkillExtension$ExtensionTypeArray[n2];
    }

    public static SFSkillExtension$ExtensionType getExtensionType(String string) {
        if (string == null) {
            dkh.c(5, "ExtensionType", "getExtensionType() ExtensionName is null.");
            return null;
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = SFSkillExtension$ExtensionType.values();
        int n2 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillExtension$ExtensionTypeArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillExtension$ExtensionTypeArray[i2];
        }
        dkh.c(5, "ExtensionType", "getExtensionType() ExtensionName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillExtension$ExtensionType[] getExtensionTypes(int[] nArray) {
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n2 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            sFSkillExtension$ExtensionTypeArray[i2] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i2]);
            if (sFSkillExtension$ExtensionTypeArray[i2] != null) continue;
            dkh.c(5, "ExtensionType", "getExtensionTypes() Invalid extensiontypeordinal provided: " + nArray[i2]);
            return null;
        }
        return sFSkillExtension$ExtensionTypeArray;
    }
}

