// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public enum SFAILinkedSpawnpointsGroup$LinkType {
    NOSTRIP,
    USESTRIP;


    public static SFAILinkedSpawnpointsGroup$LinkType getType(String string) {
        for (SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType : SFAILinkedSpawnpointsGroup$LinkType.values()) {
            if (!sFAILinkedSpawnpointsGroup$LinkType.name().equalsIgnoreCase(string)) continue;
            return sFAILinkedSpawnpointsGroup$LinkType;
        }
        return null;
    }
}

