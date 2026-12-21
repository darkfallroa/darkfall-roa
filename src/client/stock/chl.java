// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;

class chl {
    static final /* synthetic */ int[] pct;

    static {
        pct = new int[SFSkillConstants$ProgressTypes.values().length];
        try {
            chl.pct[SFSkillConstants$ProgressTypes.PROGRESS_BREATH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

