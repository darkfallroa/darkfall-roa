// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

public final class SFAITactic$ActionID
extends Enum {
    public static final /* enum */ SFAITactic$ActionID ALWAYS_LOOK_ENEMY = new SFAITactic$ActionID("ALWAYS_LOOK_ENEMY", 0);
    public static final /* enum */ SFAITactic$ActionID TELEGRAPH_HOLD = new SFAITactic$ActionID("TELEGRAPH_HOLD", 1);
    public static final /* enum */ SFAITactic$ActionID AVOID_NEAR_ENEMY = new SFAITactic$ActionID("AVOID_NEAR_ENEMY", 2);
    public static final /* enum */ SFAITactic$ActionID BAD_PATH = new SFAITactic$ActionID("BAD_PATH", 3);
    public static final /* enum */ SFAITactic$ActionID CONFIG_COMMAND = new SFAITactic$ActionID("CONFIG_COMMAND", 4);
    public static final /* enum */ SFAITactic$ActionID COWARD_ATTACK = new SFAITactic$ActionID("COWARD_ATTACK", 5);
    public static final /* enum */ SFAITactic$ActionID FLY = new SFAITactic$ActionID("FLY", 6);
    public static final /* enum */ SFAITactic$ActionID FORCED_RANGE_ATTACK = new SFAITactic$ActionID("FORCED_RANGE_ATTACK", 7);
    public static final /* enum */ SFAITactic$ActionID FORCED_MAGIC_ATTACK = new SFAITactic$ActionID("FORCED_MAGIC_ATTACK", 8);
    public static final /* enum */ SFAITactic$ActionID RAW_MAGIC_ATTACK = new SFAITactic$ActionID("RAW_MAGIC_ATTACK", 9);
    public static final /* enum */ SFAITactic$ActionID GO_TO = new SFAITactic$ActionID("GO_TO", 10);
    public static final /* enum */ SFAITactic$ActionID MAGIC_FROM_ABOVE = new SFAITactic$ActionID("MAGIC_FROM_ABOVE", 11);
    public static final /* enum */ SFAITactic$ActionID MAGIC_OFFENSIVE = new SFAITactic$ActionID("MAGIC_OFFENSIVE", 12);
    public static final /* enum */ SFAITactic$ActionID MAGIC_SUPPORT = new SFAITactic$ActionID("MAGIC_SUPPORT", 13);
    public static final /* enum */ SFAITactic$ActionID MAGIC_SELF = new SFAITactic$ActionID("MAGIC_SELF", 14);
    public static final /* enum */ SFAITactic$ActionID MELEE_ATTACK = new SFAITactic$ActionID("MELEE_ATTACK", 15);
    public static final /* enum */ SFAITactic$ActionID MOVE_COMMAND = new SFAITactic$ActionID("MOVE_COMMAND", 16);
    public static final /* enum */ SFAITactic$ActionID PATH_PENDING = new SFAITactic$ActionID("PATH_PENDING", 17);
    public static final /* enum */ SFAITactic$ActionID PROPERTY_COMMAND = new SFAITactic$ActionID("PROPERTY_COMMAND", 18);
    public static final /* enum */ SFAITactic$ActionID RANDOM_MOVEMENT = new SFAITactic$ActionID("RANDOM_MOVEMENT", 19);
    public static final /* enum */ SFAITactic$ActionID RANGE_ATTACK = new SFAITactic$ActionID("RANGE_ATTACK", 20);
    public static final /* enum */ SFAITactic$ActionID ROTATE_COMMAND = new SFAITactic$ActionID("ROTATE_COMMAND", 21);
    public static final /* enum */ SFAITactic$ActionID SIMPLE_PATH_READY = new SFAITactic$ActionID("SIMPLE_PATH_READY", 22);
    public static final /* enum */ SFAITactic$ActionID STAY_COVERED = new SFAITactic$ActionID("STAY_COVERED", 23);
    public static final /* enum */ SFAITactic$ActionID STOP = new SFAITactic$ActionID("STOP", 24);
    public static final /* enum */ SFAITactic$ActionID STOP_NEAR_ENEMY = new SFAITactic$ActionID("STOP_NEAR_ENEMY", 25);
    public static final /* enum */ SFAITactic$ActionID STUCKED = new SFAITactic$ActionID("STUCKED", 26);
    public static final /* enum */ SFAITactic$ActionID SWIM = new SFAITactic$ActionID("SWIM", 27);
    public static final /* enum */ SFAITactic$ActionID WATER_MELEE = new SFAITactic$ActionID("WATER_MELEE", 28);
    private static final /* synthetic */ SFAITactic$ActionID[] isx;

    public static SFAITactic$ActionID[] values() {
        return (SFAITactic$ActionID[])isx.clone();
    }

    public static SFAITactic$ActionID valueOf(String string) {
        return Enum.valueOf(SFAITactic$ActionID.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAITactic$ActionID() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAITactic$ActionID[] dgd() {
        return new SFAITactic$ActionID[]{ALWAYS_LOOK_ENEMY, TELEGRAPH_HOLD, AVOID_NEAR_ENEMY, BAD_PATH, CONFIG_COMMAND, COWARD_ATTACK, FLY, FORCED_RANGE_ATTACK, FORCED_MAGIC_ATTACK, RAW_MAGIC_ATTACK, GO_TO, MAGIC_FROM_ABOVE, MAGIC_OFFENSIVE, MAGIC_SUPPORT, MAGIC_SELF, MELEE_ATTACK, MOVE_COMMAND, PATH_PENDING, PROPERTY_COMMAND, RANDOM_MOVEMENT, RANGE_ATTACK, ROTATE_COMMAND, SIMPLE_PATH_READY, STAY_COVERED, STOP, STOP_NEAR_ENEMY, STUCKED, SWIM, WATER_MELEE};
    }

    static {
        isx = SFAITactic$ActionID.dgd();
    }
}

