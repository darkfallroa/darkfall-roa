// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.instrument;

public final class SFMidiCommand$Kind
extends Enum {
    public static final /* enum */ SFMidiCommand$Kind STATUS = new SFMidiCommand$Kind("STATUS", 0);
    public static final /* enum */ SFMidiCommand$Kind ALL = new SFMidiCommand$Kind("ALL", 1);
    public static final /* enum */ SFMidiCommand$Kind ON = new SFMidiCommand$Kind("ON", 2);
    public static final /* enum */ SFMidiCommand$Kind OFF = new SFMidiCommand$Kind("OFF", 3);
    public static final /* enum */ SFMidiCommand$Kind SELECT = new SFMidiCommand$Kind("SELECT", 4);
    public static final /* enum */ SFMidiCommand$Kind INVALID = new SFMidiCommand$Kind("INVALID", 5);
    private static final /* synthetic */ SFMidiCommand$Kind[] cynk;

    public static SFMidiCommand$Kind[] values() {
        return (SFMidiCommand$Kind[])cynk.clone();
    }

    public static SFMidiCommand$Kind valueOf(String string) {
        return Enum.valueOf(SFMidiCommand$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMidiCommand$Kind() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMidiCommand$Kind[] ysn() {
        return new SFMidiCommand$Kind[]{STATUS, ALL, ON, OFF, SELECT, INVALID};
    }

    static {
        cynk = SFMidiCommand$Kind.ysn();
    }
}

