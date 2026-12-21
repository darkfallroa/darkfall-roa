// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAISpawnpoint$SFAIWindConditions
extends Enum {
    public static final /* enum */ SFAISpawnpoint$SFAIWindConditions BREEZE = new SFAISpawnpoint$SFAIWindConditions("BREEZE", 0);
    public static final /* enum */ SFAISpawnpoint$SFAIWindConditions CALM = new SFAISpawnpoint$SFAIWindConditions("CALM", 1);
    public static final /* enum */ SFAISpawnpoint$SFAIWindConditions STORM = new SFAISpawnpoint$SFAIWindConditions("STORM", 2);
    public static final /* enum */ SFAISpawnpoint$SFAIWindConditions WINDY = new SFAISpawnpoint$SFAIWindConditions("WINDY", 3);
    public static final List Values;
    private static final /* synthetic */ SFAISpawnpoint$SFAIWindConditions[] iyn;

    public static SFAISpawnpoint$SFAIWindConditions[] values() {
        return (SFAISpawnpoint$SFAIWindConditions[])iyn.clone();
    }

    public static SFAISpawnpoint$SFAIWindConditions valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$SFAIWindConditions.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$SFAIWindConditions() {
        void var2_-1;
        void var1_-1;
    }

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

    private static /* synthetic */ SFAISpawnpoint$SFAIWindConditions[] dki() {
        return new SFAISpawnpoint$SFAIWindConditions[]{BREEZE, CALM, STORM, WINDY};
    }

    static {
        iyn = SFAISpawnpoint$SFAIWindConditions.dki();
        Values = Collections.unmodifiableList(Arrays.asList((SFAISpawnpoint$SFAIWindConditions[])SFAISpawnpoint$SFAIWindConditions.class.getEnumConstants()));
    }
}

