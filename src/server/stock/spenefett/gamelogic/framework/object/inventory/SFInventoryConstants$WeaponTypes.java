// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public final class SFInventoryConstants$WeaponTypes
extends Enum {
    public static final /* enum */ SFInventoryConstants$WeaponTypes AXE;
    public static final /* enum */ SFInventoryConstants$WeaponTypes BOW;
    public static final /* enum */ SFInventoryConstants$WeaponTypes CLUB;
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATAXE;
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATCLUB;
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATSWORD;
    public static final /* enum */ SFInventoryConstants$WeaponTypes KNIVES;
    public static final /* enum */ SFInventoryConstants$WeaponTypes MAGIC_STAFF;
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_BOW;
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_MAGIC_STAFF;
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_MELEE;
    public static final /* enum */ SFInventoryConstants$WeaponTypes POLEARM;
    public static final /* enum */ SFInventoryConstants$WeaponTypes SIEGE_WEAPON;
    public static final /* enum */ SFInventoryConstants$WeaponTypes SITHRA;
    public static final /* enum */ SFInventoryConstants$WeaponTypes SWORD;
    public static final /* enum */ SFInventoryConstants$WeaponTypes THROWABLE_WEAPON;
    public static final /* enum */ SFInventoryConstants$WeaponTypes TOOL;
    private static final /* synthetic */ SFInventoryConstants$WeaponTypes[] inj;
    static final /* synthetic */ boolean s;

    public static SFInventoryConstants$WeaponTypes[] values() {
        return (SFInventoryConstants$WeaponTypes[])inj.clone();
    }

    public static SFInventoryConstants$WeaponTypes valueOf(String string) {
        return Enum.valueOf(SFInventoryConstants$WeaponTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInventoryConstants$WeaponTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFInventoryConstants$WeaponTypes getWeaponType(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "WeaponTypes", "getWeaponType() ResourceType is invalid.");
            return null;
        }
        if (gsr.bjh().isDescendant(n2, lft.kZf)) {
            return BOW;
        }
        if (gsr.bjh().isDescendant(n2, lft.kZm)) {
            return MAGIC_STAFF;
        }
        if (gsr.bjh().isDescendant(n2, lft.kZn)) {
            if (gsr.bjh().isDescendant(n2, lft.kZe)) {
                return AXE;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZg)) {
                return CLUB;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZh)) {
                return GREATCLUB;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZi)) {
                return GREATCLUB;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZj)) {
                return GREATSWORD;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZl)) {
                return KNIVES;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZs)) {
                return POLEARM;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZx)) {
                return SIEGE_WEAPON;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZt)) {
                return SITHRA;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZu)) {
                return SWORD;
            }
        } else if (gsr.bjh().isDescendant(n2, lft.kZr)) {
            if (gsr.bjh().isDescendant(n2, lft.kZq)) {
                return NATURAL_BOW;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZo)) {
                return NATURAL_MAGIC_STAFF;
            }
            if (gsr.bjh().isDescendant(n2, lft.kZp)) {
                return NATURAL_MELEE;
            }
        } else {
            if (gsr.bjh().isDescendant(n2, lft.kZv)) {
                return THROWABLE_WEAPON;
            }
            if (gsr.bjh().isDescendant(n2, lft.lcr)) {
                return TOOL;
            }
        }
        dkh.c(5, "WeaponTypes", "getWeaponType() Resource '" + gsr.bjh().getName(n2) + "' is not a weapon.");
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    public static boolean isAllowedWhileMounted(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isAllowedWhileMounted() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                return true;
            }
        }
        return false;
    }

    public static boolean isMeleeWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isMeleeWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case CLUB: 
            case SITHRA: 
            case SWORD: 
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case KNIVES: 
            case NATURAL_MELEE: 
            case POLEARM: 
            case SIEGE_WEAPON: {
                return true;
            }
        }
        return false;
    }

    public static boolean isNaturalWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isNaturalWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case NATURAL_MELEE: 
            case NATURAL_BOW: 
            case NATURAL_MAGIC_STAFF: {
                return true;
            }
        }
        return false;
    }

    public static boolean isOneHandedWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isOneHandedWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case CLUB: 
            case SITHRA: 
            case SWORD: 
            case THROWABLE_WEAPON: 
            case TOOL: {
                return true;
            }
        }
        return false;
    }

    public static boolean isTwoHandedWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isTwoHandedWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case KNIVES: 
            case POLEARM: 
            case SIEGE_WEAPON: {
                return true;
            }
        }
        return false;
    }

    public static boolean isWeaponWithAmmunition(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "WeaponTypes", "isWeaponWithAmmunition() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case NATURAL_BOW: 
            case BOW: {
                return true;
            }
        }
        return false;
    }

    static {
        s = !gsr.class.desiredAssertionStatus();
        AXE = new SFInventoryConstants$WeaponTypes("AXE", 0);
        BOW = new SFInventoryConstants$WeaponTypes("BOW", 1);
        CLUB = new SFInventoryConstants$WeaponTypes("CLUB", 2);
        GREATAXE = new SFInventoryConstants$WeaponTypes("GREATAXE", 3);
        GREATCLUB = new SFInventoryConstants$WeaponTypes("GREATCLUB", 4);
        GREATSWORD = new SFInventoryConstants$WeaponTypes("GREATSWORD", 5);
        KNIVES = new SFInventoryConstants$WeaponTypes("KNIVES", 6);
        MAGIC_STAFF = new SFInventoryConstants$WeaponTypes("MAGIC_STAFF", 7);
        NATURAL_BOW = new SFInventoryConstants$WeaponTypes("NATURAL_BOW", 8);
        NATURAL_MAGIC_STAFF = new SFInventoryConstants$WeaponTypes("NATURAL_MAGIC_STAFF", 9);
        NATURAL_MELEE = new SFInventoryConstants$WeaponTypes("NATURAL_MELEE", 10);
        POLEARM = new SFInventoryConstants$WeaponTypes("POLEARM", 11);
        SIEGE_WEAPON = new SFInventoryConstants$WeaponTypes("SIEGE_WEAPON", 12);
        SITHRA = new SFInventoryConstants$WeaponTypes("SITHRA", 13);
        SWORD = new SFInventoryConstants$WeaponTypes("SWORD", 14);
        THROWABLE_WEAPON = new SFInventoryConstants$WeaponTypes("THROWABLE_WEAPON", 15);
        TOOL = new SFInventoryConstants$WeaponTypes("TOOL", 16);
        inj = new SFInventoryConstants$WeaponTypes[]{AXE, BOW, CLUB, GREATAXE, GREATCLUB, GREATSWORD, KNIVES, MAGIC_STAFF, NATURAL_BOW, NATURAL_MAGIC_STAFF, NATURAL_MELEE, POLEARM, SIEGE_WEAPON, SITHRA, SWORD, THROWABLE_WEAPON, TOOL};
    }
}

