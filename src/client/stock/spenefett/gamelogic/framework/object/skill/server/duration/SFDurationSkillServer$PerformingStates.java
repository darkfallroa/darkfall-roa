// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.server.duration;

public final class SFDurationSkillServer$PerformingStates
extends Enum {
    public static final /* enum */ SFDurationSkillServer$PerformingStates FIRST_TIME = new SFDurationSkillServer$PerformingStates("FIRST_TIME", 0);
    public static final /* enum */ SFDurationSkillServer$PerformingStates NTH_TIME = new SFDurationSkillServer$PerformingStates("NTH_TIME", 1);
    public static final /* enum */ SFDurationSkillServer$PerformingStates LAST_TIME = new SFDurationSkillServer$PerformingStates("LAST_TIME", 2);
    public static final /* enum */ SFDurationSkillServer$PerformingStates SKILL_STOPPED = new SFDurationSkillServer$PerformingStates("SKILL_STOPPED", 3);
    private static final /* synthetic */ SFDurationSkillServer$PerformingStates[] xfw;

    public static SFDurationSkillServer$PerformingStates[] values() {
        return (SFDurationSkillServer$PerformingStates[])xfw.clone();
    }

    public static SFDurationSkillServer$PerformingStates valueOf(String string) {
        return Enum.valueOf(SFDurationSkillServer$PerformingStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDurationSkillServer$PerformingStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDurationSkillServer$PerformingStates[] iuu() {
        return new SFDurationSkillServer$PerformingStates[]{FIRST_TIME, NTH_TIME, LAST_TIME, SKILL_STOPPED};
    }

    static {
        xfw = SFDurationSkillServer$PerformingStates.iuu();
    }
}

