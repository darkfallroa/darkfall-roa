// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAISpawnpoint$SFAIWeatherConditions
extends Enum {
    public static final /* enum */ SFAISpawnpoint$SFAIWeatherConditions CLOUDY = new SFAISpawnpoint$SFAIWeatherConditions("CLOUDY", 0);
    public static final /* enum */ SFAISpawnpoint$SFAIWeatherConditions FOGGY = new SFAISpawnpoint$SFAIWeatherConditions("FOGGY", 1);
    public static final /* enum */ SFAISpawnpoint$SFAIWeatherConditions RAINY = new SFAISpawnpoint$SFAIWeatherConditions("RAINY", 2);
    public static final /* enum */ SFAISpawnpoint$SFAIWeatherConditions SNOWY = new SFAISpawnpoint$SFAIWeatherConditions("SNOWY", 3);
    public static final /* enum */ SFAISpawnpoint$SFAIWeatherConditions SUNNY = new SFAISpawnpoint$SFAIWeatherConditions("SUNNY", 4);
    public static final List Values;
    private static final /* synthetic */ SFAISpawnpoint$SFAIWeatherConditions[] iym;

    public static SFAISpawnpoint$SFAIWeatherConditions[] values() {
        return (SFAISpawnpoint$SFAIWeatherConditions[])iym.clone();
    }

    public static SFAISpawnpoint$SFAIWeatherConditions valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$SFAIWeatherConditions.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$SFAIWeatherConditions() {
        void var2_-1;
        void var1_-1;
    }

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

    private static /* synthetic */ SFAISpawnpoint$SFAIWeatherConditions[] dkh() {
        return new SFAISpawnpoint$SFAIWeatherConditions[]{CLOUDY, FOGGY, RAINY, SNOWY, SUNNY};
    }

    static {
        iym = SFAISpawnpoint$SFAIWeatherConditions.dkh();
        Values = Collections.unmodifiableList(Arrays.asList((SFAISpawnpoint$SFAIWeatherConditions[])SFAISpawnpoint$SFAIWeatherConditions.class.getEnumConstants()));
    }
}

