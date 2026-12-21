// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill$BoostStates;

class kxm {
    static final /* synthetic */ int[] kPg;
    static final /* synthetic */ int[] kPh;

    static {
        kPh = new int[SFMovementDurationSkill$BoostStates.values().length];
        try {
            kxm.kPh[SFMovementDurationSkill$BoostStates.NO_BOOST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kxm.kPh[SFMovementDurationSkill$BoostStates.BOOSTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kxm.kPh[SFMovementDurationSkill$BoostStates.RECHARGING_BOOST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        kPg = new int[SFDurationSkillServer$PerformingStates.values().length];
        try {
            kxm.kPg[SFDurationSkillServer$PerformingStates.FIRST_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kxm.kPg[SFDurationSkillServer$PerformingStates.NTH_TIME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kxm.kPg[SFDurationSkillServer$PerformingStates.LAST_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

