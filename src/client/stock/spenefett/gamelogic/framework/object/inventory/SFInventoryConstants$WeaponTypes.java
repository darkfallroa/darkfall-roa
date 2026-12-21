// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public final class SFInventoryConstants$WeaponTypes
extends Enum
implements ndw {
    public static final /* enum */ SFInventoryConstants$WeaponTypes AXE = new SFInventoryConstants$WeaponTypes("AXE", 0);
    public static final /* enum */ SFInventoryConstants$WeaponTypes BOW = new SFInventoryConstants$WeaponTypes("BOW", 1);
    public static final /* enum */ SFInventoryConstants$WeaponTypes CLUB = new SFInventoryConstants$WeaponTypes("CLUB", 2);
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATAXE = new SFInventoryConstants$WeaponTypes("GREATAXE", 3);
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATCLUB = new SFInventoryConstants$WeaponTypes("GREATCLUB", 4);
    public static final /* enum */ SFInventoryConstants$WeaponTypes GREATSWORD = new SFInventoryConstants$WeaponTypes("GREATSWORD", 5);
    public static final /* enum */ SFInventoryConstants$WeaponTypes KNIVES = new SFInventoryConstants$WeaponTypes("KNIVES", 6);
    public static final /* enum */ SFInventoryConstants$WeaponTypes MAGIC_STAFF = new SFInventoryConstants$WeaponTypes("MAGIC_STAFF", 7);
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_BOW = new SFInventoryConstants$WeaponTypes("NATURAL_BOW", 8);
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_MAGIC_STAFF = new SFInventoryConstants$WeaponTypes("NATURAL_MAGIC_STAFF", 9);
    public static final /* enum */ SFInventoryConstants$WeaponTypes NATURAL_MELEE = new SFInventoryConstants$WeaponTypes("NATURAL_MELEE", 10);
    public static final /* enum */ SFInventoryConstants$WeaponTypes POLEARM = new SFInventoryConstants$WeaponTypes("POLEARM", 11);
    public static final /* enum */ SFInventoryConstants$WeaponTypes SIEGE_WEAPON = new SFInventoryConstants$WeaponTypes("SIEGE_WEAPON", 12);
    public static final /* enum */ SFInventoryConstants$WeaponTypes SITHRA = new SFInventoryConstants$WeaponTypes("SITHRA", 13);
    public static final /* enum */ SFInventoryConstants$WeaponTypes SWORD = new SFInventoryConstants$WeaponTypes("SWORD", 14);
    public static final /* enum */ SFInventoryConstants$WeaponTypes THROWABLE_WEAPON = new SFInventoryConstants$WeaponTypes("THROWABLE_WEAPON", 15);
    public static final /* enum */ SFInventoryConstants$WeaponTypes TOOL = new SFInventoryConstants$WeaponTypes("TOOL", 16);
    private static final /* synthetic */ SFInventoryConstants$WeaponTypes[] one;

    public static SFInventoryConstants$WeaponTypes[] values() {
        return (SFInventoryConstants$WeaponTypes[])one.clone();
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

    public static SFInventoryConstants$WeaponTypes getWeaponType(int n) {
        if (n <= 0) {
            nhv.aav(5, "WeaponTypes", "getWeaponType() ResourceType is invalid.");
            return null;
        }
        if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.uge)) {
            return BOW;
        }
        if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugn)) {
            return MAGIC_STAFF;
        }
        if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugo)) {
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugd)) {
                return AXE;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugf)) {
                return CLUB;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugg)) {
                return GREATCLUB;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugh)) {
                return GREATCLUB;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugi)) {
                return GREATSWORD;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugm)) {
                return KNIVES;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugt)) {
                return POLEARM;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugy)) {
                return SIEGE_WEAPON;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugu)) {
                return SITHRA;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugv)) {
                return SWORD;
            }
        } else if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugs)) {
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugr)) {
                return NATURAL_BOW;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugp)) {
                return NATURAL_MAGIC_STAFF;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugq)) {
                return NATURAL_MELEE;
            }
        } else {
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.ugw)) {
                return THROWABLE_WEAPON;
            }
            if (SFInventoryConstants.ResourceTree.adz(n, SFResourceConstants.urk)) {
                return TOOL;
            }
        }
        return null;
    }

    public static boolean isAllowedWhileMounted(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isAllowedWhileMounted() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 0: 
            case 2: 
            case 13: 
            case 14: {
                return true;
            }
        }
        return false;
    }

    public static boolean isMeleeWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isMeleeWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 0: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                return true;
            }
        }
        return false;
    }

    public static boolean isNaturalWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isNaturalWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 8: 
            case 9: 
            case 10: {
                return true;
            }
        }
        return false;
    }

    public static boolean isOneHandedWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isOneHandedWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 0: 
            case 2: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                return true;
            }
        }
        return false;
    }

    public static boolean isTwoHandedWeapon(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isTwoHandedWeapon() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 11: 
            case 12: {
                return true;
            }
        }
        return false;
    }

    public static boolean isWeaponWithAmmunition(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "WeaponTypes", "isWeaponWithAmmunition() WeaponType is null.");
            return false;
        }
        switch (sFInventoryConstants$WeaponTypes.ordinal()) {
            case 1: 
            case 8: {
                return true;
            }
        }
        return false;
    }

    @Override
    public String utterDisplayName() {
        return "Blah";
    }

    @Override
    public Class getEnumClass() {
        return SFInventoryConstants$WeaponTypes.class;
    }

    private static /* synthetic */ SFInventoryConstants$WeaponTypes[] fne() {
        return new SFInventoryConstants$WeaponTypes[]{AXE, BOW, CLUB, GREATAXE, GREATCLUB, GREATSWORD, KNIVES, MAGIC_STAFF, NATURAL_BOW, NATURAL_MAGIC_STAFF, NATURAL_MELEE, POLEARM, SIEGE_WEAPON, SITHRA, SWORD, THROWABLE_WEAPON, TOOL};
    }

    static {
        one = SFInventoryConstants$WeaponTypes.fne();
    }
}

