// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants$SpecialCheckTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class jts {
    static final /* synthetic */ int[] NT;
    static final /* synthetic */ int[] dHJ;

    static {
        dHJ = new int[SFSkillFunctionConstants$SpecialCheckTypes.values().length];
        try {
            jts.dHJ[SFSkillFunctionConstants$SpecialCheckTypes.GUN_RELOAD_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jts.dHJ[SFSkillFunctionConstants$SpecialCheckTypes.TOTAL_ENCUMBRANCE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jts.dHJ[SFSkillFunctionConstants$SpecialCheckTypes.UNSPAWN_TIMER_LENGTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jts.dHJ[SFSkillFunctionConstants$SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        NT = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            jts.NT[SFSkillExtension$ExtensionType.CONSUME_LESS_STAMINA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jts.NT[SFSkillExtension$ExtensionType.GUARDSMAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

