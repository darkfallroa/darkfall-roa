// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.instrument;

public final class SFMidiInput$OpenResult$Status
extends Enum {
    public static final /* enum */ SFMidiInput$OpenResult$Status OPENED = new SFMidiInput$OpenResult$Status("OPENED", 0);
    public static final /* enum */ SFMidiInput$OpenResult$Status BUSY = new SFMidiInput$OpenResult$Status("BUSY", 1);
    public static final /* enum */ SFMidiInput$OpenResult$Status UNAVAILABLE = new SFMidiInput$OpenResult$Status("UNAVAILABLE", 2);
    private static final /* synthetic */ SFMidiInput$OpenResult$Status[] cynx;

    public static SFMidiInput$OpenResult$Status[] values() {
        return (SFMidiInput$OpenResult$Status[])cynx.clone();
    }

    public static SFMidiInput$OpenResult$Status valueOf(String string) {
        return Enum.valueOf(SFMidiInput$OpenResult$Status.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMidiInput$OpenResult$Status() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMidiInput$OpenResult$Status[] ysq() {
        return new SFMidiInput$OpenResult$Status[]{OPENED, BUSY, UNAVAILABLE};
    }

    static {
        cynx = SFMidiInput$OpenResult$Status.ysq();
    }
}

