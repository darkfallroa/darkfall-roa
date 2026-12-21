// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

final class ChampionSpawn$RESET
extends Enum {
    public static final /* enum */ ChampionSpawn$RESET FAILED_STAGE = new ChampionSpawn$RESET("FAILED_STAGE", 0);
    public static final /* enum */ ChampionSpawn$RESET COMPLETED_SPAWN = new ChampionSpawn$RESET("COMPLETED_SPAWN", 1);
    private static final /* synthetic */ ChampionSpawn$RESET[] its;

    public static ChampionSpawn$RESET[] values() {
        return (ChampionSpawn$RESET[])its.clone();
    }

    public static ChampionSpawn$RESET valueOf(String string) {
        return Enum.valueOf(ChampionSpawn$RESET.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChampionSpawn$RESET() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ ChampionSpawn$RESET[] dhc() {
        return new ChampionSpawn$RESET[]{FAILED_STAGE, COMPLETED_SPAWN};
    }

    static {
        its = ChampionSpawn$RESET.dhc();
    }
}

