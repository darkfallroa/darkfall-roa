// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

public final class SFObeliskAltarStructure$AltarStatus
extends Enum {
    public static final /* enum */ SFObeliskAltarStructure$AltarStatus INVULNERABLE = new SFObeliskAltarStructure$AltarStatus("INVULNERABLE", 0);
    public static final /* enum */ SFObeliskAltarStructure$AltarStatus CHALLENGE_COUNTING_DOWN = new SFObeliskAltarStructure$AltarStatus("CHALLENGE_COUNTING_DOWN", 1);
    public static final /* enum */ SFObeliskAltarStructure$AltarStatus VULNERABLE = new SFObeliskAltarStructure$AltarStatus("VULNERABLE", 2);
    private static final /* synthetic */ SFObeliskAltarStructure$AltarStatus[] yse;

    public static SFObeliskAltarStructure$AltarStatus[] values() {
        return (SFObeliskAltarStructure$AltarStatus[])yse.clone();
    }

    public static SFObeliskAltarStructure$AltarStatus valueOf(String string) {
        return Enum.valueOf(SFObeliskAltarStructure$AltarStatus.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObeliskAltarStructure$AltarStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static SFObeliskAltarStructure$AltarStatus getValueByOrdinal(int n) {
        if (n > SFObeliskAltarStructure$AltarStatus.values().length || n < 0) {
            return INVULNERABLE;
        }
        return SFObeliskAltarStructure$AltarStatus.values()[n];
    }

    private static /* synthetic */ SFObeliskAltarStructure$AltarStatus[] jjk() {
        return new SFObeliskAltarStructure$AltarStatus[]{INVULNERABLE, CHALLENGE_COUNTING_DOWN, VULNERABLE};
    }

    static {
        yse = SFObeliskAltarStructure$AltarStatus.jjk();
    }
}

