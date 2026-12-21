// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAISpawnpoint$SFAISpawnpointStatData {
    ACTIVATIONS,
    MOBS,
    MOBS_DEATH,
    MOBS_NOPLAYERS,
    PLAYERS,
    PLAYERS_DEATHS,
    PLAYERS_NOMOBS;

    public static final List Values;

    public static int getOrdinal(SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData) {
        return Values.indexOf((Object)sFAISpawnpoint$SFAISpawnpointStatData);
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAISpawnpoint$SFAISpawnpointStatData.class.getEnumConstants()));
    }
}

