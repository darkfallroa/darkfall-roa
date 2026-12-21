// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class SFAISpawnpoint$SFAISpawnpointStatData
extends Enum {
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData ACTIVATIONS = new SFAISpawnpoint$SFAISpawnpointStatData("ACTIVATIONS", 0);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData MOBS = new SFAISpawnpoint$SFAISpawnpointStatData("MOBS", 1);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData MOBS_DEATH = new SFAISpawnpoint$SFAISpawnpointStatData("MOBS_DEATH", 2);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData MOBS_NOPLAYERS = new SFAISpawnpoint$SFAISpawnpointStatData("MOBS_NOPLAYERS", 3);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData PLAYERS = new SFAISpawnpoint$SFAISpawnpointStatData("PLAYERS", 4);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData PLAYERS_DEATHS = new SFAISpawnpoint$SFAISpawnpointStatData("PLAYERS_DEATHS", 5);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnpointStatData PLAYERS_NOMOBS = new SFAISpawnpoint$SFAISpawnpointStatData("PLAYERS_NOMOBS", 6);
    public static final List Values;
    private static final /* synthetic */ SFAISpawnpoint$SFAISpawnpointStatData[] iyl;

    public static SFAISpawnpoint$SFAISpawnpointStatData[] values() {
        return (SFAISpawnpoint$SFAISpawnpointStatData[])iyl.clone();
    }

    public static SFAISpawnpoint$SFAISpawnpointStatData valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$SFAISpawnpointStatData.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$SFAISpawnpointStatData() {
        void var2_-1;
        void var1_-1;
    }

    public static int getOrdinal(SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData) {
        return Values.indexOf((Object)sFAISpawnpoint$SFAISpawnpointStatData);
    }

    private static /* synthetic */ SFAISpawnpoint$SFAISpawnpointStatData[] dkg() {
        return new SFAISpawnpoint$SFAISpawnpointStatData[]{ACTIVATIONS, MOBS, MOBS_DEATH, MOBS_NOPLAYERS, PLAYERS, PLAYERS_DEATHS, PLAYERS_NOMOBS};
    }

    static {
        iyl = SFAISpawnpoint$SFAISpawnpointStatData.dkg();
        Values = Collections.unmodifiableList(Arrays.asList((SFAISpawnpoint$SFAISpawnpointStatData[])SFAISpawnpoint$SFAISpawnpointStatData.class.getEnumConstants()));
    }
}

