// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForCharacter$WayToTrack
extends Enum {
    public static final /* enum */ SFManagerForCharacter$WayToTrack None = new SFManagerForCharacter$WayToTrack("None", 0);
    public static final /* enum */ SFManagerForCharacter$WayToTrack ByWiretap = new SFManagerForCharacter$WayToTrack("ByWiretap", 1);
    public static final /* enum */ SFManagerForCharacter$WayToTrack Specially = new SFManagerForCharacter$WayToTrack("Specially", 2);
    private static final /* synthetic */ SFManagerForCharacter$WayToTrack[] auuq;

    public static SFManagerForCharacter$WayToTrack[] values() {
        return (SFManagerForCharacter$WayToTrack[])auuq.clone();
    }

    public static SFManagerForCharacter$WayToTrack valueOf(String string) {
        return Enum.valueOf(SFManagerForCharacter$WayToTrack.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForCharacter$WayToTrack() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForCharacter$WayToTrack[] ofn() {
        return new SFManagerForCharacter$WayToTrack[]{None, ByWiretap, Specially};
    }

    static {
        auuq = SFManagerForCharacter$WayToTrack.ofn();
    }
}

