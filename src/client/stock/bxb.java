// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class bxb {
    static final /* synthetic */ int[] nnu;
    static final /* synthetic */ int[] nnv;
    static final /* synthetic */ int[] nnw;

    static {
        nnw = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnw[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        nnv = new int[SFSkillConstants$HitLocationTypes.values().length];
        try {
            bxb.nnv[SFSkillConstants$HitLocationTypes.NO_HIT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnv[SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnv[SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        nnu = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            bxb.nnu[SFSkillExtension$ExtensionType.DESTROYER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxb.nnu[SFSkillExtension$ExtensionType.MAGE_KILLER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

