// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.timer;

public final class SFAITimer$SFAITimerType
extends Enum {
    public static final /* enum */ SFAITimer$SFAITimerType ATTACK = new SFAITimer$SFAITimerType("ATTACK", 0);
    public static final /* enum */ SFAITimer$SFAITimerType CHAT = new SFAITimer$SFAITimerType("CHAT", 1);
    public static final /* enum */ SFAITimer$SFAITimerType DROWNING = new SFAITimer$SFAITimerType("DROWNING", 2);
    public static final /* enum */ SFAITimer$SFAITimerType SUICIDE = new SFAITimer$SFAITimerType("SUICIDE", 3);
    public static final /* enum */ SFAITimer$SFAITimerType MONSTER_INITIALISATION_TAKE1 = new SFAITimer$SFAITimerType("MONSTER_INITIALISATION_TAKE1", 4);
    public static final /* enum */ SFAITimer$SFAITimerType MONSTER_INITIALISATION_TAKE2 = new SFAITimer$SFAITimerType("MONSTER_INITIALISATION_TAKE2", 5);
    public static final /* enum */ SFAITimer$SFAITimerType MONSTER_INITIALISATION_TAKE3 = new SFAITimer$SFAITimerType("MONSTER_INITIALISATION_TAKE3", 6);
    public static final /* enum */ SFAITimer$SFAITimerType NO_SOURCE = new SFAITimer$SFAITimerType("NO_SOURCE", 7);
    public static final /* enum */ SFAITimer$SFAITimerType UPDATE_GPO = new SFAITimer$SFAITimerType("UPDATE_GPO", 8);
    private static final /* synthetic */ SFAITimer$SFAITimerType[] jjo;

    public static SFAITimer$SFAITimerType[] values() {
        return (SFAITimer$SFAITimerType[])jjo.clone();
    }

    public static SFAITimer$SFAITimerType valueOf(String string) {
        return Enum.valueOf(SFAITimer$SFAITimerType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAITimer$SFAITimerType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAITimer$SFAITimerType[] dql() {
        return new SFAITimer$SFAITimerType[]{ATTACK, CHAT, DROWNING, SUICIDE, MONSTER_INITIALISATION_TAKE1, MONSTER_INITIALISATION_TAKE2, MONSTER_INITIALISATION_TAKE3, NO_SOURCE, UPDATE_GPO};
    }

    static {
        jjo = SFAITimer$SFAITimerType.dql();
    }
}

