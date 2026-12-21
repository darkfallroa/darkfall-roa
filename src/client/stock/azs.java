// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class azs {
    public static final int hhj = 1;
    public static final int hhk = 2;
    public static final int hhl = 3;
    public static final int hhm = 4;
    public static final int hhn = 5;
    private static final String[] hho = new String[]{"Undefined ExtraAbility", "Attribute Modifier Enchantment", "Enchantment Template", "Extra Skill Enchantment", "Skill Modifier Enchantment", "Use Ability"};
    public static final int hhp = 1;
    public static final int hhq = 2;
    public static final int hhr = 3;
    public static final int hhs = 4;
    public static final int hht = 5;
    public static final int hhu = 6;
    private static final String[] hhv = new String[]{"Undefined EnchantmentClass", "EnchantmentClass Add Effect", "EnchantmentClass Add Skill Modifier", "EnchantmentClass Baneful", "EnchantmentClass Character Alteration", "EnchantmentClass Item Alteration", "EnchantmentClass Minimum SkillLevel"};
    public static final int hhw = 1;
    public static final int hhx = 2;
    public static final int hhy = 3;
    public static final int hhz = 4;
    public static final int hia = 5;
    public static final int hib = 6;
    public static final int hic = 7;
    public static final int hid = 8;
    public static final int hie = 9;
    private static final String[] hif = new String[]{"Undefined ItemClass", "ItemClass Accessories", "ItemClass All", "ItemClass Armor", "ItemClass Armor And Accessories", "ItemClass Mage Staffs", "ItemClass Mage Staffs And Accessories", "ItemClass Melee Weapons", "ItemClass Missile Weapons", "ItemClass Weapons"};

    public static int aff(String string) {
        if (string == null) {
            nhv.aav(5, "SFExtraAbilityConstants", "getExtraAbilityType() ExtraAbilityName is null.");
            return -1;
        }
        for (int i = 0; i < hho.length; ++i) {
            if (!hho[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFExtraAbilityConstants", "getExtraAbilityType() ExtraAbilityName '" + string + "' is invalid.");
        return -1;
    }

    public static String aoo(int n) {
        if (n < 0 || n >= hho.length) {
            nhv.aav(5, "SFExtraAbilityConstants", "getExtraAbilityName() ExtraAbilityType is invalid.");
            return null;
        }
        return hho[n];
    }

    public static int afg(String string) {
        if (string == null) {
            nhv.aav(5, "SFExtraAbilityConstants", "getEnchantmentClassType() EnchantmentClassName is null.");
            return -1;
        }
        for (int i = 0; i < hhv.length; ++i) {
            if (!hhv[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFExtraAbilityConstants", "getEnchantmentClassType() EnchantmentClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String aop(int n) {
        if (n < 0 || n >= hhv.length) {
            nhv.aav(5, "SFExtraAbilityConstants", "getEnchantmentClassName() EnchantmentClassType is invalid.");
            return null;
        }
        return hhv[n];
    }

    public static String[] chx() {
        String[] stringArray = new String[hhv.length - 1];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = hhv[i + 1];
        }
        return stringArray;
    }

    public static int afh(String string) {
        if (string == null) {
            nhv.aav(5, "SFExtraAbilityConstants", "getItemClassType() ItemClassName is null.");
            return -1;
        }
        for (int i = 0; i < hif.length; ++i) {
            if (!hif[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFExtraAbilityConstants", "getItemClassType() ItemClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String aoq(int n) {
        if (n < 0 || n >= hif.length) {
            nhv.aav(5, "SFExtraAbilityConstants", "getItemClassName() ItemClassType is invalid.");
            return null;
        }
        return hif[n];
    }

    public static String[] chy() {
        String[] stringArray = new String[hif.length - 1];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = hif[i + 1];
        }
        return stringArray;
    }

    private azs() {
    }
}

