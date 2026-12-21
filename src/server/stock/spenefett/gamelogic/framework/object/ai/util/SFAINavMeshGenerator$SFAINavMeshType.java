// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAINavMeshGenerator$SFAINavMeshType {
    AIR,
    BIG,
    GIGANTIC,
    HUGE,
    NORMAL,
    QUADRUPED_BIG,
    QUADRUPED_GIGANTIC,
    QUADRUPED_HUGE,
    QUADRUPED_NORMAL,
    UNDERWATER,
    WATER_DWELLER,
    WATER_FLOATER,
    WILDLIFE;

    public static final List Values;

    public static SFAINavMeshGenerator$SFAINavMeshType getType(String string) {
        for (SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType : Values) {
            if (!sFAINavMeshGenerator$SFAINavMeshType.name().equalsIgnoreCase(string)) continue;
            return sFAINavMeshGenerator$SFAINavMeshType;
        }
        return null;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAINavMeshGenerator$SFAINavMeshType.class.getEnumConstants()));
    }
}

