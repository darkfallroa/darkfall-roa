// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.teleporters.strategy;

public final class SFDynamicPortalType
extends Enum {
    public static final /* enum */ SFDynamicPortalType TIMED_TELEPORT = new SFDynamicPortalType("TIMED_TELEPORT", 0);
    public static final /* enum */ SFDynamicPortalType TUTORIAL_ISLAND_EXIT = new SFDynamicPortalType("TUTORIAL_ISLAND_EXIT", 1);
    public static final SFDynamicPortalType[] VALUES;
    private static final /* synthetic */ SFDynamicPortalType[] skd;

    public static SFDynamicPortalType[] values() {
        return (SFDynamicPortalType[])skd.clone();
    }

    public static SFDynamicPortalType valueOf(String string) {
        return Enum.valueOf(SFDynamicPortalType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDynamicPortalType() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < VALUES.length;
    }

    public static SFDynamicPortalType getValueByOrdinal(int n) {
        return VALUES[n];
    }

    private static /* synthetic */ SFDynamicPortalType[] hpa() {
        return new SFDynamicPortalType[]{TIMED_TELEPORT, TUTORIAL_ISLAND_EXIT};
    }

    static {
        skd = SFDynamicPortalType.hpa();
        VALUES = SFDynamicPortalType.values();
    }
}

