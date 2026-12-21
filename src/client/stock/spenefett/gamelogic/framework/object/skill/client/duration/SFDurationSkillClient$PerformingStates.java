// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.client.duration;

public final class SFDurationSkillClient$PerformingStates
extends Enum {
    public static final /* enum */ SFDurationSkillClient$PerformingStates FIRST_TIME = new SFDurationSkillClient$PerformingStates("FIRST_TIME", 0);
    public static final /* enum */ SFDurationSkillClient$PerformingStates NTH_TIME = new SFDurationSkillClient$PerformingStates("NTH_TIME", 1);
    public static final /* enum */ SFDurationSkillClient$PerformingStates LAST_TIME = new SFDurationSkillClient$PerformingStates("LAST_TIME", 2);
    private static final /* synthetic */ SFDurationSkillClient$PerformingStates[] wzp;

    public static SFDurationSkillClient$PerformingStates[] values() {
        return (SFDurationSkillClient$PerformingStates[])wzp.clone();
    }

    public static SFDurationSkillClient$PerformingStates valueOf(String string) {
        return Enum.valueOf(SFDurationSkillClient$PerformingStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDurationSkillClient$PerformingStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDurationSkillClient$PerformingStates[] irp() {
        return new SFDurationSkillClient$PerformingStates[]{FIRST_TIME, NTH_TIME, LAST_TIME};
    }

    static {
        wzp = SFDurationSkillClient$PerformingStates.irp();
    }
}

