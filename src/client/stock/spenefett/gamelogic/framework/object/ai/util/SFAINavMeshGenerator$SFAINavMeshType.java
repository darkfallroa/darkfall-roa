// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAINavMeshGenerator$SFAINavMeshType
extends Enum {
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType AIR = new SFAINavMeshGenerator$SFAINavMeshType("AIR", 0);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType BIG = new SFAINavMeshGenerator$SFAINavMeshType("BIG", 1);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType GIGANTIC = new SFAINavMeshGenerator$SFAINavMeshType("GIGANTIC", 2);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType HUGE = new SFAINavMeshGenerator$SFAINavMeshType("HUGE", 3);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType NORMAL = new SFAINavMeshGenerator$SFAINavMeshType("NORMAL", 4);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType QUADRUPED_BIG = new SFAINavMeshGenerator$SFAINavMeshType("QUADRUPED_BIG", 5);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType QUADRUPED_GIGANTIC = new SFAINavMeshGenerator$SFAINavMeshType("QUADRUPED_GIGANTIC", 6);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType QUADRUPED_HUGE = new SFAINavMeshGenerator$SFAINavMeshType("QUADRUPED_HUGE", 7);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType QUADRUPED_NORMAL = new SFAINavMeshGenerator$SFAINavMeshType("QUADRUPED_NORMAL", 8);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType UNDERWATER = new SFAINavMeshGenerator$SFAINavMeshType("UNDERWATER", 9);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType WATER_DWELLER = new SFAINavMeshGenerator$SFAINavMeshType("WATER_DWELLER", 10);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType WATER_FLOATER = new SFAINavMeshGenerator$SFAINavMeshType("WATER_FLOATER", 11);
    public static final /* enum */ SFAINavMeshGenerator$SFAINavMeshType WILDLIFE = new SFAINavMeshGenerator$SFAINavMeshType("WILDLIFE", 12);
    public static final List Values;
    private static final /* synthetic */ SFAINavMeshGenerator$SFAINavMeshType[] jfb;

    public static SFAINavMeshGenerator$SFAINavMeshType[] values() {
        return (SFAINavMeshGenerator$SFAINavMeshType[])jfb.clone();
    }

    public static SFAINavMeshGenerator$SFAINavMeshType valueOf(String string) {
        return Enum.valueOf(SFAINavMeshGenerator$SFAINavMeshType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAINavMeshGenerator$SFAINavMeshType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFAINavMeshGenerator$SFAINavMeshType getType(String string) {
        for (SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType : Values) {
            if (!sFAINavMeshGenerator$SFAINavMeshType.name().equalsIgnoreCase(string)) continue;
            return sFAINavMeshGenerator$SFAINavMeshType;
        }
        return null;
    }

    private static /* synthetic */ SFAINavMeshGenerator$SFAINavMeshType[] dnt() {
        return new SFAINavMeshGenerator$SFAINavMeshType[]{AIR, BIG, GIGANTIC, HUGE, NORMAL, QUADRUPED_BIG, QUADRUPED_GIGANTIC, QUADRUPED_HUGE, QUADRUPED_NORMAL, UNDERWATER, WATER_DWELLER, WATER_FLOATER, WILDLIFE};
    }

    static {
        jfb = SFAINavMeshGenerator$SFAINavMeshType.dnt();
        Values = Collections.unmodifiableList(Arrays.asList((SFAINavMeshGenerator$SFAINavMeshType[])SFAINavMeshGenerator$SFAINavMeshType.class.getEnumConstants()));
    }
}

