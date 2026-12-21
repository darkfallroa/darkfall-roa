// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$StuckMoveType;

class bnl {
    static final /* synthetic */ int[] Vy;
    static final /* synthetic */ int[] cFM;

    static {
        cFM = new int[SFAITactic$StuckMoveType.values().length];
        try {
            bnl.cFM[SFAITactic$StuckMoveType.TRY_JUMP_NOW.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.cFM[SFAITactic$StuckMoveType.TRY_JUMP_LATER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.cFM[SFAITactic$StuckMoveType.TRY_LEFT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.cFM[SFAITactic$StuckMoveType.TRY_RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.cFM[SFAITactic$StuckMoveType.TRY_BACK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        Vy = new int[SFAITactic$SFAITacticType.values().length];
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FIND_COVER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DANCE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FOLLOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_PATROL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DUEL_MELEE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DUEL_MAGIC.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_MELEE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FRENZY_MELEE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_IDLE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DIGGER_MELEE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_GO_HOME.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_RANGE.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_RANGE.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_COWARD_MELEE.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_PANIC.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_BUFF_RANGE_MAGIC.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_BUFF_SELF_MAGIC.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_HEAL_SELF_MAGIC.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_COMMAND.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYRANDOM.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYDIVE.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYATTACK.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYSTOP.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_DOWN.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SWIMATTACK.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SWIMRANDOM.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SWIMSPIRAL.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_FLEESPAWN.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SHORT_BURST.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_WATER_IDLE.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_WATER_FLEE.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_LEVEL_UP.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnl.Vy[SFAITactic$SFAITacticType.TACTIC_DEMON_SPECIAL.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

