// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAISpawnpoint$SFAIWeatherConditions {
    CLOUDY,
    FOGGY,
    RAINY,
    SNOWY,
    SUNNY;

    public static final List Values;

    public static int getOrdinal(SFAISpawnpoint$SFAIWeatherConditions sFAISpawnpoint$SFAIWeatherConditions) {
        return Values.indexOf((Object)sFAISpawnpoint$SFAIWeatherConditions);
    }

    public static SFAISpawnpoint$SFAIWeatherConditions getValue(String string) {
        for (SFAISpawnpoint$SFAIWeatherConditions sFAISpawnpoint$SFAIWeatherConditions : Values) {
            if (!sFAISpawnpoint$SFAIWeatherConditions.name().equalsIgnoreCase(string)) continue;
            return sFAISpawnpoint$SFAIWeatherConditions;
        }
        return null;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAISpawnpoint$SFAIWeatherConditions.class.getEnumConstants()));
    }
}

