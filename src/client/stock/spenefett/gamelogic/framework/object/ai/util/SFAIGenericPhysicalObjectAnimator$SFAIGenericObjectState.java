// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

public final class SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState
extends Enum {
    public static final /* enum */ SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState ACTIVE = new SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState("ACTIVE", 0);
    public static final /* enum */ SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState DEAD = new SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState("DEAD", 1);
    public static final /* enum */ SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState WAITING = new SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState("WAITING", 2);
    private static final /* synthetic */ SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState[] jbh;

    public static SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState[] values() {
        return (SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState[])jbh.clone();
    }

    public static SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState valueOf(String string) {
        return Enum.valueOf(SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState[] dli() {
        return new SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState[]{ACTIVE, DEAD, WAITING};
    }

    static {
        jbh = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.dli();
    }
}

