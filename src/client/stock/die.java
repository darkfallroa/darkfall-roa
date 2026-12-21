// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;

public class die {
    public static final /* synthetic */ int[] xah;

    static {
        xah = new int[SFDurationSkillClient$PerformingStates.values().length];
        try {
            die.xah[SFDurationSkillClient$PerformingStates.FIRST_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            die.xah[SFDurationSkillClient$PerformingStates.NTH_TIME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            die.xah[SFDurationSkillClient$PerformingStates.LAST_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

