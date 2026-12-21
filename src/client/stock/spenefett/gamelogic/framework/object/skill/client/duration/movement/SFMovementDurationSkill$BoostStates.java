// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.client.duration.movement;

final class SFMovementDurationSkill$BoostStates
extends Enum {
    public static final /* enum */ SFMovementDurationSkill$BoostStates NO_BOOST = new SFMovementDurationSkill$BoostStates("NO_BOOST", 0);
    public static final /* enum */ SFMovementDurationSkill$BoostStates BOOSTING = new SFMovementDurationSkill$BoostStates("BOOSTING", 1);
    public static final /* enum */ SFMovementDurationSkill$BoostStates RECHARGING_BOOST = new SFMovementDurationSkill$BoostStates("RECHARGING_BOOST", 2);
    private static final /* synthetic */ SFMovementDurationSkill$BoostStates[] xai;

    public static SFMovementDurationSkill$BoostStates[] values() {
        return (SFMovementDurationSkill$BoostStates[])xai.clone();
    }

    public static SFMovementDurationSkill$BoostStates valueOf(String string) {
        return Enum.valueOf(SFMovementDurationSkill$BoostStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMovementDurationSkill$BoostStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMovementDurationSkill$BoostStates[] ise() {
        return new SFMovementDurationSkill$BoostStates[]{NO_BOOST, BOOSTING, RECHARGING_BOOST};
    }

    static {
        xai = SFMovementDurationSkill$BoostStates.ise();
    }
}

