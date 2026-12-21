// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class dhl {
    static final /* synthetic */ int[] wrv;
    static final /* synthetic */ int[] wrw;

    static {
        wrw = new int[SFSkillFunctionConstants$SpecialCheckTypes.values().length];
        try {
            dhl.wrw[SFSkillFunctionConstants$SpecialCheckTypes.GUN_RELOAD_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhl.wrw[SFSkillFunctionConstants$SpecialCheckTypes.TOTAL_ENCUMBRANCE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhl.wrw[SFSkillFunctionConstants$SpecialCheckTypes.UNSPAWN_TIMER_LENGTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhl.wrw[SFSkillFunctionConstants$SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        wrv = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            dhl.wrv[SFSkillExtension$ExtensionType.CONSUME_LESS_STAMINA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhl.wrv[SFSkillExtension$ExtensionType.GUARDSMAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

