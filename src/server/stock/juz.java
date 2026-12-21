// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;

class juz {
    static final /* synthetic */ int[] hVb;

    static {
        hVb = new int[SFDurationSkillClient$PerformingStates.values().length];
        try {
            juz.hVb[SFDurationSkillClient$PerformingStates.FIRST_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            juz.hVb[SFDurationSkillClient$PerformingStates.NTH_TIME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            juz.hVb[SFDurationSkillClient$PerformingStates.LAST_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

