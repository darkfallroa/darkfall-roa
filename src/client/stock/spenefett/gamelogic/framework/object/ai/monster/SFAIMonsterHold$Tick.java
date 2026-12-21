// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

public final class SFAIMonsterHold$Tick
extends Enum {
    public static final /* enum */ SFAIMonsterHold$Tick FREE = new SFAIMonsterHold$Tick("FREE", 0, false);
    public static final /* enum */ SFAIMonsterHold$Tick HOLD_STUN = new SFAIMonsterHold$Tick("HOLD_STUN", 1, true);
    public static final /* enum */ SFAIMonsterHold$Tick STUN_ENDED = new SFAIMonsterHold$Tick("STUN_ENDED", 2, false);
    public static final /* enum */ SFAIMonsterHold$Tick GUARD_RAISED = new SFAIMonsterHold$Tick("GUARD_RAISED", 3, true);
    public static final /* enum */ SFAIMonsterHold$Tick HOLD_GUARD = new SFAIMonsterHold$Tick("HOLD_GUARD", 4, true);
    public static final /* enum */ SFAIMonsterHold$Tick GUARD_LOWERED = new SFAIMonsterHold$Tick("GUARD_LOWERED", 5, false);
    private final boolean cmil;
    private static final /* synthetic */ SFAIMonsterHold$Tick[] cmim;

    public static SFAIMonsterHold$Tick[] values() {
        return (SFAIMonsterHold$Tick[])cmim.clone();
    }

    public static SFAIMonsterHold$Tick valueOf(String string) {
        return Enum.valueOf(SFAIMonsterHold$Tick.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterHold$Tick() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.cmil = var3_1;
    }

    public boolean isHeld() {
        return this.cmil;
    }

    private static /* synthetic */ SFAIMonsterHold$Tick[] woj() {
        return new SFAIMonsterHold$Tick[]{FREE, HOLD_STUN, STUN_ENDED, GUARD_RAISED, HOLD_GUARD, GUARD_LOWERED};
    }

    static {
        cmim = SFAIMonsterHold$Tick.woj();
    }
}

