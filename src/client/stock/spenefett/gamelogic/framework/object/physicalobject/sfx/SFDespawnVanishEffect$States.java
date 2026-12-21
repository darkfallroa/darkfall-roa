// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.sfx;

final class SFDespawnVanishEffect$States
extends Enum {
    public static final /* enum */ SFDespawnVanishEffect$States CONFIRMING = new SFDespawnVanishEffect$States("CONFIRMING", 0);
    public static final /* enum */ SFDespawnVanishEffect$States SHRINKING = new SFDespawnVanishEffect$States("SHRINKING", 1);
    private static final /* synthetic */ SFDespawnVanishEffect$States[] cnzi;

    public static SFDespawnVanishEffect$States[] values() {
        return (SFDespawnVanishEffect$States[])cnzi.clone();
    }

    public static SFDespawnVanishEffect$States valueOf(String string) {
        return Enum.valueOf(SFDespawnVanishEffect$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDespawnVanishEffect$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDespawnVanishEffect$States[] xbj() {
        return new SFDespawnVanishEffect$States[]{CONFIRMING, SHRINKING};
    }

    static {
        cnzi = SFDespawnVanishEffect$States.xbj();
    }
}

