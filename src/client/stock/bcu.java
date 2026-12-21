// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;

public class bcu {
    public static final /* synthetic */ int[] ijo;

    static {
        ijo = new int[SFActiveSkill$SkillStates.values().length];
        try {
            bcu.ijo[SFActiveSkill$SkillStates.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcu.ijo[SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcu.ijo[SFActiveSkill$SkillStates.CHARGING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

