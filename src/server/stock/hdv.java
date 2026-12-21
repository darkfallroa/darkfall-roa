// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;
import spenefett.gamelogic.framework.object.skill.client.duration.movement.SFMovementDurationSkill$BoostStates;

class hdv {
    static final /* synthetic */ int[] hVb;
    static final /* synthetic */ int[] hVc;

    static {
        hVc = new int[SFMovementDurationSkill$BoostStates.values().length];
        try {
            hdv.hVc[SFMovementDurationSkill$BoostStates.NO_BOOST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hdv.hVc[SFMovementDurationSkill$BoostStates.BOOSTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hdv.hVc[SFMovementDurationSkill$BoostStates.RECHARGING_BOOST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hVb = new int[SFDurationSkillClient$PerformingStates.values().length];
        try {
            hdv.hVb[SFDurationSkillClient$PerformingStates.FIRST_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hdv.hVb[SFDurationSkillClient$PerformingStates.NTH_TIME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hdv.hVb[SFDurationSkillClient$PerformingStates.LAST_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

