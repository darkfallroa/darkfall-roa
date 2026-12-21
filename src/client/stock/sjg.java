// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;

class sjg {
    static final /* synthetic */ int[] cwbc;

    static {
        cwbc = new int[SFStructureStatus.values().length];
        try {
            sjg.cwbc[SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_BIND_STONE_SHIELDED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_BIND_STONE_COUNTING_DOWN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_BIND_STONE_VULNERABLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_SIEGE_DECLARED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_SIEGE_PREPARATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sjg.cwbc[SFStructureStatus.FACTION_SIEGE_ACTIVE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

