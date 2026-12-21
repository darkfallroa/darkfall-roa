// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAILinkedSpawnpointsGroup$LinkType
extends Enum {
    public static final /* enum */ SFAILinkedSpawnpointsGroup$LinkType NOSTRIP = new SFAILinkedSpawnpointsGroup$LinkType("NOSTRIP", 0);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$LinkType USESTRIP = new SFAILinkedSpawnpointsGroup$LinkType("USESTRIP", 1);
    private static final /* synthetic */ SFAILinkedSpawnpointsGroup$LinkType[] iun;

    public static SFAILinkedSpawnpointsGroup$LinkType[] values() {
        return (SFAILinkedSpawnpointsGroup$LinkType[])iun.clone();
    }

    public static SFAILinkedSpawnpointsGroup$LinkType valueOf(String string) {
        return Enum.valueOf(SFAILinkedSpawnpointsGroup$LinkType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAILinkedSpawnpointsGroup$LinkType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFAILinkedSpawnpointsGroup$LinkType getType(String string) {
        for (SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType : SFAILinkedSpawnpointsGroup$LinkType.values()) {
            if (!sFAILinkedSpawnpointsGroup$LinkType.name().equalsIgnoreCase(string)) continue;
            return sFAILinkedSpawnpointsGroup$LinkType;
        }
        return null;
    }

    private static /* synthetic */ SFAILinkedSpawnpointsGroup$LinkType[] dhs() {
        return new SFAILinkedSpawnpointsGroup$LinkType[]{NOSTRIP, USESTRIP};
    }

    static {
        iun = SFAILinkedSpawnpointsGroup$LinkType.dhs();
    }
}

