// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAISpawnpoint$SFAIWindConditions {
    BREEZE,
    CALM,
    STORM,
    WINDY;

    public static final List Values;

    public static int getOrdinal(SFAISpawnpoint$SFAIWindConditions sFAISpawnpoint$SFAIWindConditions) {
        return Values.indexOf((Object)sFAISpawnpoint$SFAIWindConditions);
    }

    public static SFAISpawnpoint$SFAIWindConditions getValue(String string) {
        for (SFAISpawnpoint$SFAIWindConditions sFAISpawnpoint$SFAIWindConditions : Values) {
            if (!sFAISpawnpoint$SFAIWindConditions.name().equalsIgnoreCase(string)) continue;
            return sFAISpawnpoint$SFAIWindConditions;
        }
        return null;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAISpawnpoint$SFAIWindConditions.class.getEnumConstants()));
    }
}

