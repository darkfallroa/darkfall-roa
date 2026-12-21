// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

public final class SFStructureStatus
extends Enum {
    public static final /* enum */ SFStructureStatus ENABLED = new SFStructureStatus("ENABLED", 0);
    public static final /* enum */ SFStructureStatus DISABLED = new SFStructureStatus("DISABLED", 1);
    public static final /* enum */ SFStructureStatus RESTORING = new SFStructureStatus("RESTORING", 2);
    public static final /* enum */ SFStructureStatus FACTION_BIND_STONE_INVULNERABLE = new SFStructureStatus("FACTION_BIND_STONE_INVULNERABLE", 3);
    public static final /* enum */ SFStructureStatus FACTION_BIND_STONE_SHIELDED = new SFStructureStatus("FACTION_BIND_STONE_SHIELDED", 4);
    public static final /* enum */ SFStructureStatus FACTION_BIND_STONE_COUNTING_DOWN = new SFStructureStatus("FACTION_BIND_STONE_COUNTING_DOWN", 5);
    public static final /* enum */ SFStructureStatus FACTION_BIND_STONE_VULNERABLE = new SFStructureStatus("FACTION_BIND_STONE_VULNERABLE", 6);
    public static final /* enum */ SFStructureStatus FACTION_SIEGE_DECLARED = new SFStructureStatus("FACTION_SIEGE_DECLARED", 7);
    public static final /* enum */ SFStructureStatus FACTION_SIEGE_PREPARATION = new SFStructureStatus("FACTION_SIEGE_PREPARATION", 8);
    public static final /* enum */ SFStructureStatus FACTION_SIEGE_ACTIVE = new SFStructureStatus("FACTION_SIEGE_ACTIVE", 9);
    private static final /* synthetic */ SFStructureStatus[] yti;

    public static SFStructureStatus[] values() {
        return (SFStructureStatus[])yti.clone();
    }

    public static SFStructureStatus valueOf(String string) {
        return Enum.valueOf(SFStructureStatus.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStructureStatus() {
        void var2_-1;
        void var1_-1;
    }

    public boolean hasFactionVulnerabilityCountdown() {
        return this == FACTION_BIND_STONE_INVULNERABLE || this == FACTION_BIND_STONE_SHIELDED || this == FACTION_BIND_STONE_COUNTING_DOWN || this == FACTION_BIND_STONE_VULNERABLE || this.isFactionSiege();
    }

    public boolean isFactionSiege() {
        return this == FACTION_SIEGE_DECLARED || this == FACTION_SIEGE_PREPARATION || this == FACTION_SIEGE_ACTIVE;
    }

    public static SFStructureStatus fromOrdinal(int n) {
        return SFStructureStatus.values()[Math.min(Math.max(0, n), SFStructureStatus.values().length - 1)];
    }

    private static /* synthetic */ SFStructureStatus[] jki() {
        return new SFStructureStatus[]{ENABLED, DISABLED, RESTORING, FACTION_BIND_STONE_INVULNERABLE, FACTION_BIND_STONE_SHIELDED, FACTION_BIND_STONE_COUNTING_DOWN, FACTION_BIND_STONE_VULNERABLE, FACTION_SIEGE_DECLARED, FACTION_SIEGE_PREPARATION, FACTION_SIEGE_ACTIVE};
    }

    static {
        yti = SFStructureStatus.jki();
    }
}

