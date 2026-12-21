// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

public final class SFAITactic$SFAITacticType
extends Enum {
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DUEL_MELEE = new SFAITactic$SFAITacticType("TACTIC_DUEL_MELEE", 0);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DUEL_MAGIC = new SFAITactic$SFAITacticType("TACTIC_DUEL_MAGIC", 1);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_AGGRESSIVE_MELEE = new SFAITactic$SFAITacticType("TACTIC_AGGRESSIVE_MELEE", 2);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FRENZY_MELEE = new SFAITactic$SFAITacticType("TACTIC_FRENZY_MELEE", 3);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FRENZY_MAGIC_SHORT = new SFAITactic$SFAITacticType("TACTIC_FRENZY_MAGIC_SHORT", 4);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FRENZY_MAGIC_LONG = new SFAITactic$SFAITacticType("TACTIC_FRENZY_MAGIC_LONG", 5);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_ANTITANK_COWARD_MELEE = new SFAITactic$SFAITacticType("TACTIC_ANTITANK_COWARD_MELEE", 6);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_ANTITANK_MAGIC = new SFAITactic$SFAITacticType("TACTIC_ANTITANK_MAGIC", 7);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_ANTITANK_MELEE = new SFAITactic$SFAITacticType("TACTIC_ANTITANK_MELEE", 8);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_ANTITANK_RANGE = new SFAITactic$SFAITacticType("TACTIC_ANTITANK_RANGE", 9);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_BUFF_RANGE_MAGIC = new SFAITactic$SFAITacticType("TACTIC_BUFF_RANGE_MAGIC", 10);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_BUFF_SELF_MAGIC = new SFAITactic$SFAITacticType("TACTIC_BUFF_SELF_MAGIC", 11);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_COMMAND = new SFAITactic$SFAITacticType("TACTIC_COMMAND", 12);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_COWARD_MELEE = new SFAITactic$SFAITacticType("TACTIC_COWARD_MELEE", 13);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DANCE = new SFAITactic$SFAITacticType("TACTIC_DANCE", 14);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DEBUFF_RANGE_MAGIC = new SFAITactic$SFAITacticType("TACTIC_DEBUFF_RANGE_MAGIC", 15);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DEFENSIVE_MELEE = new SFAITactic$SFAITacticType("TACTIC_DEFENSIVE_MELEE", 16);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FIND_COVER = new SFAITactic$SFAITacticType("TACTIC_FIND_COVER", 17);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYDIVE = new SFAITactic$SFAITacticType("TACTIC_FLYDIVE", 18);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYATTACK = new SFAITactic$SFAITacticType("TACTIC_FLYATTACK", 19);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYRANDOM = new SFAITactic$SFAITacticType("TACTIC_FLYRANDOM", 20);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYSPIRAL_UP = new SFAITactic$SFAITacticType("TACTIC_FLYSPIRAL_UP", 21);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYSPIRAL_DOWN = new SFAITactic$SFAITacticType("TACTIC_FLYSPIRAL_DOWN", 22);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLYSTOP = new SFAITactic$SFAITacticType("TACTIC_FLYSTOP", 23);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FOLLOW = new SFAITactic$SFAITacticType("TACTIC_FOLLOW", 24);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_GO_HOME = new SFAITactic$SFAITacticType("TACTIC_GO_HOME", 25);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_HEAL_RANGE_MAGIC = new SFAITactic$SFAITacticType("TACTIC_HEAL_RANGE_MAGIC", 26);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_HEAL_SELF_MAGIC = new SFAITactic$SFAITacticType("TACTIC_HEAL_SELF_MAGIC", 27);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_HITANDRUN_MAGIC = new SFAITactic$SFAITacticType("TACTIC_HITANDRUN_MAGIC", 28);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_HITANDRUN_RANGE = new SFAITactic$SFAITacticType("TACTIC_HITANDRUN_RANGE", 29);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_IDLE = new SFAITactic$SFAITacticType("TACTIC_IDLE", 30);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DEMON_SPECIAL = new SFAITactic$SFAITacticType("TACTIC_DEMON_SPECIAL", 31);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DEMON_SLAM = new SFAITactic$SFAITacticType("TACTIC_DEMON_SLAM", 32);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DEMON_LEAP = new SFAITactic$SFAITacticType("TACTIC_DEMON_LEAP", 33);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DIGGER_IDLE = new SFAITactic$SFAITacticType("TACTIC_DIGGER_IDLE", 34);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_DIGGER_MELEE = new SFAITactic$SFAITacticType("TACTIC_DIGGER_MELEE", 35);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_PROTECTED_IDLE = new SFAITactic$SFAITacticType("TACTIC_PROTECTED_IDLE", 36);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_OFFENSIVE_LONG_RANGE_MAGIC = new SFAITactic$SFAITacticType("TACTIC_OFFENSIVE_LONG_RANGE_MAGIC", 37);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC = new SFAITactic$SFAITacticType("TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC", 38);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_OFFENSIVE_LONG_STATIC_MAGIC = new SFAITactic$SFAITacticType("TACTIC_OFFENSIVE_LONG_STATIC_MAGIC", 39);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_OFFENSIVE_SHORT_STATIC_MAGIC = new SFAITactic$SFAITacticType("TACTIC_OFFENSIVE_SHORT_STATIC_MAGIC", 40);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_PANIC = new SFAITactic$SFAITacticType("TACTIC_PANIC", 41);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_PATROL = new SFAITactic$SFAITacticType("TACTIC_PATROL", 42);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_PET_FOLLOW = new SFAITactic$SFAITacticType("TACTIC_PET_FOLLOW", 43);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_PET_HOVER = new SFAITactic$SFAITacticType("TACTIC_PET_HOVER", 44);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_RANGE = new SFAITactic$SFAITacticType("TACTIC_RANGE", 45);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SEARCH_AND_DESTROY = new SFAITactic$SFAITacticType("TACTIC_SEARCH_AND_DESTROY", 46);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SWIMATTACK = new SFAITactic$SFAITacticType("TACTIC_SWIMATTACK", 47);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SWIMRANDOM = new SFAITactic$SFAITacticType("TACTIC_SWIMRANDOM", 48);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SWIMSPIRAL = new SFAITactic$SFAITacticType("TACTIC_SWIMSPIRAL", 49);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_FLEESPAWN = new SFAITactic$SFAITacticType("TACTIC_FLEESPAWN", 50);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SHORT_BURST = new SFAITactic$SFAITacticType("TACTIC_SHORT_BURST", 51);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_WATER_IDLE = new SFAITactic$SFAITacticType("TACTIC_WATER_IDLE", 52);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE = new SFAITactic$SFAITacticType("TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE", 53);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE = new SFAITactic$SFAITacticType("TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE", 54);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE = new SFAITactic$SFAITacticType("TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE", 55);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_WATER_FLEE = new SFAITactic$SFAITacticType("TACTIC_WATER_FLEE", 56);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_LEVEL_UP = new SFAITactic$SFAITacticType("TACTIC_LEVEL_UP", 57);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SHADE_TELEPORT = new SFAITactic$SFAITacticType("TACTIC_SHADE_TELEPORT", 58);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SHADE_HIDE = new SFAITactic$SFAITacticType("TACTIC_SHADE_HIDE", 59);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_SHADE_HIDE_AND_TELEPORT = new SFAITactic$SFAITacticType("TACTIC_SHADE_HIDE_AND_TELEPORT", 60);
    public static final /* enum */ SFAITactic$SFAITacticType TACTIC_STROLL = new SFAITactic$SFAITacticType("TACTIC_STROLL", 61);
    private static final /* synthetic */ SFAITactic$SFAITacticType[] isy;

    public static SFAITactic$SFAITacticType[] values() {
        return (SFAITactic$SFAITacticType[])isy.clone();
    }

    public static SFAITactic$SFAITacticType valueOf(String string) {
        return Enum.valueOf(SFAITactic$SFAITacticType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAITactic$SFAITacticType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAITactic$SFAITacticType[] dge() {
        return new SFAITactic$SFAITacticType[]{TACTIC_DUEL_MELEE, TACTIC_DUEL_MAGIC, TACTIC_AGGRESSIVE_MELEE, TACTIC_FRENZY_MELEE, TACTIC_FRENZY_MAGIC_SHORT, TACTIC_FRENZY_MAGIC_LONG, TACTIC_ANTITANK_COWARD_MELEE, TACTIC_ANTITANK_MAGIC, TACTIC_ANTITANK_MELEE, TACTIC_ANTITANK_RANGE, TACTIC_BUFF_RANGE_MAGIC, TACTIC_BUFF_SELF_MAGIC, TACTIC_COMMAND, TACTIC_COWARD_MELEE, TACTIC_DANCE, TACTIC_DEBUFF_RANGE_MAGIC, TACTIC_DEFENSIVE_MELEE, TACTIC_FIND_COVER, TACTIC_FLYDIVE, TACTIC_FLYATTACK, TACTIC_FLYRANDOM, TACTIC_FLYSPIRAL_UP, TACTIC_FLYSPIRAL_DOWN, TACTIC_FLYSTOP, TACTIC_FOLLOW, TACTIC_GO_HOME, TACTIC_HEAL_RANGE_MAGIC, TACTIC_HEAL_SELF_MAGIC, TACTIC_HITANDRUN_MAGIC, TACTIC_HITANDRUN_RANGE, TACTIC_IDLE, TACTIC_DEMON_SPECIAL, TACTIC_DEMON_SLAM, TACTIC_DEMON_LEAP, TACTIC_DIGGER_IDLE, TACTIC_DIGGER_MELEE, TACTIC_PROTECTED_IDLE, TACTIC_OFFENSIVE_LONG_RANGE_MAGIC, TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC, TACTIC_OFFENSIVE_LONG_STATIC_MAGIC, TACTIC_OFFENSIVE_SHORT_STATIC_MAGIC, TACTIC_PANIC, TACTIC_PATROL, TACTIC_PET_FOLLOW, TACTIC_PET_HOVER, TACTIC_RANGE, TACTIC_SEARCH_AND_DESTROY, TACTIC_SWIMATTACK, TACTIC_SWIMRANDOM, TACTIC_SWIMSPIRAL, TACTIC_FLEESPAWN, TACTIC_SHORT_BURST, TACTIC_WATER_IDLE, TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE, TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE, TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE, TACTIC_WATER_FLEE, TACTIC_LEVEL_UP, TACTIC_SHADE_TELEPORT, TACTIC_SHADE_HIDE, TACTIC_SHADE_HIDE_AND_TELEPORT, TACTIC_STROLL};
    }

    static {
        isy = SFAITactic$SFAITacticType.dge();
    }
}

