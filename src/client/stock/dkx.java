// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class dkx {
    public static final /* synthetic */ int[] xke;

    static {
        xke = new int[SFDurationSkillServer$PerformingStates.values().length];
        try {
            dkx.xke[SFDurationSkillServer$PerformingStates.FIRST_TIME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkx.xke[SFDurationSkillServer$PerformingStates.NTH_TIME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkx.xke[SFDurationSkillServer$PerformingStates.LAST_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

