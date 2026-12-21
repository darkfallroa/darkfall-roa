// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class huz {
    public static final int iBa = 1;
    public static final int iBb = 2;
    public static final int iBc = 3;
    public static final int iBd = 4;
    public static final int iBe = 5;
    private static final String[] iBf = new String[]{"Undefined ExtraAbility", "Attribute Modifier Enchantment", "Enchantment Template", "Extra Skill Enchantment", "Skill Modifier Enchantment", "Use Ability"};
    public static final int iBg = 1;
    public static final int iBh = 2;
    public static final int iBi = 3;
    public static final int iBj = 4;
    public static final int iBk = 5;
    public static final int iBl = 6;
    private static final String[] iBm = new String[]{"Undefined EnchantmentClass", "EnchantmentClass Add Effect", "EnchantmentClass Add Skill Modifier", "EnchantmentClass Baneful", "EnchantmentClass Character Alteration", "EnchantmentClass Item Alteration", "EnchantmentClass Minimum SkillLevel"};
    public static final int iBn = 1;
    public static final int iBo = 2;
    public static final int iBp = 3;
    public static final int iBq = 4;
    public static final int iBr = 5;
    public static final int iBs = 6;
    public static final int iBt = 7;
    public static final int iBu = 8;
    public static final int iBv = 9;
    private static final String[] iBw = new String[]{"Undefined ItemClass", "ItemClass Accessories", "ItemClass All", "ItemClass Armor", "ItemClass Armor And Accessories", "ItemClass Mage Staffs", "ItemClass Mage Staffs And Accessories", "ItemClass Melee Weapons", "ItemClass Missile Weapons", "ItemClass Weapons"};

    public static int mJ(String string) {
        if (string == null) {
            dkh.c(5, "SFExtraAbilityConstants", "getExtraAbilityType() ExtraAbilityName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < iBf.length; ++i2) {
            if (!iBf[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFExtraAbilityConstants", "getExtraAbilityType() ExtraAbilityName '" + string + "' is invalid.");
        return -1;
    }

    public static String AU(int n2) {
        if (n2 < 0 || n2 >= iBf.length) {
            dkh.c(5, "SFExtraAbilityConstants", "getExtraAbilityName() ExtraAbilityType is invalid.");
            return null;
        }
        return iBf[n2];
    }

    public static int mK(String string) {
        if (string == null) {
            dkh.c(5, "SFExtraAbilityConstants", "getEnchantmentClassType() EnchantmentClassName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < iBm.length; ++i2) {
            if (!iBm[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFExtraAbilityConstants", "getEnchantmentClassType() EnchantmentClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String AV(int n2) {
        if (n2 < 0 || n2 >= iBm.length) {
            dkh.c(5, "SFExtraAbilityConstants", "getEnchantmentClassName() EnchantmentClassType is invalid.");
            return null;
        }
        return iBm[n2];
    }

    public static String[] bxY() {
        String[] stringArray = new String[iBm.length - 1];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = iBm[i2 + 1];
        }
        return stringArray;
    }

    public static int mL(String string) {
        if (string == null) {
            dkh.c(5, "SFExtraAbilityConstants", "getItemClassType() ItemClassName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < iBw.length; ++i2) {
            if (!iBw[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFExtraAbilityConstants", "getItemClassType() ItemClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String AW(int n2) {
        if (n2 < 0 || n2 >= iBw.length) {
            dkh.c(5, "SFExtraAbilityConstants", "getItemClassName() ItemClassType is invalid.");
            return null;
        }
        return iBw[n2];
    }

    public static String[] bxZ() {
        String[] stringArray = new String[iBw.length - 1];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = iBw[i2 + 1];
        }
        return stringArray;
    }

    private huz() {
    }
}

