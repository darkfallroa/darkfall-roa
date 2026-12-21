// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components.duel;

public final class SFComponentDuelOverlayTeam$Orientation
extends Enum {
    public static final /* enum */ SFComponentDuelOverlayTeam$Orientation NORMAL = new SFComponentDuelOverlayTeam$Orientation("NORMAL", 0);
    public static final /* enum */ SFComponentDuelOverlayTeam$Orientation MIRRORED = new SFComponentDuelOverlayTeam$Orientation("MIRRORED", 1);
    private static final /* synthetic */ SFComponentDuelOverlayTeam$Orientation[] atjl;

    public static SFComponentDuelOverlayTeam$Orientation[] values() {
        return (SFComponentDuelOverlayTeam$Orientation[])atjl.clone();
    }

    public static SFComponentDuelOverlayTeam$Orientation valueOf(String string) {
        return Enum.valueOf(SFComponentDuelOverlayTeam$Orientation.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentDuelOverlayTeam$Orientation() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentDuelOverlayTeam$Orientation[] nsv() {
        return new SFComponentDuelOverlayTeam$Orientation[]{NORMAL, MIRRORED};
    }

    static {
        atjl = SFComponentDuelOverlayTeam$Orientation.nsv();
    }
}

