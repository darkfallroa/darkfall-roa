// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class hvd {
    static final /* synthetic */ int[] NT;
    static final /* synthetic */ int[] iBy;
    static final /* synthetic */ int[] cQq;

    static {
        cQq = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.cQq[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iBy = new int[SFSkillConstants$HitLocationTypes.values().length];
        try {
            hvd.iBy[SFSkillConstants$HitLocationTypes.NO_HIT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.iBy[SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.iBy[SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        NT = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            hvd.NT[SFSkillExtension$ExtensionType.DESTROYER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hvd.NT[SFSkillExtension$ExtensionType.MAGE_KILLER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

