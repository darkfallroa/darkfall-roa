// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.instrument;

import spenefett.util.instrument.SFMidiCommand$Kind;

public final class SFMidiCommand {
    public final SFMidiCommand$Kind cyni;
    public final int cynj;

    private SFMidiCommand(SFMidiCommand$Kind sFMidiCommand$Kind, int n) {
        this.cyni = sFMidiCommand$Kind;
        this.cynj = n;
    }

    public static SFMidiCommand csc(String string) {
        int n;
        String string2;
        String string3 = string2 = string == null ? "" : string.trim().toLowerCase();
        if (string2.length() == 0) {
            return new SFMidiCommand(SFMidiCommand$Kind.STATUS, 0);
        }
        if (string2.equals("all")) {
            return new SFMidiCommand(SFMidiCommand$Kind.ALL, 0);
        }
        if (string2.equals("on")) {
            return new SFMidiCommand(SFMidiCommand$Kind.ON, 0);
        }
        if (string2.equals("off")) {
            return new SFMidiCommand(SFMidiCommand$Kind.OFF, 0);
        }
        if (string2.length() > 4) {
            return new SFMidiCommand(SFMidiCommand$Kind.INVALID, 0);
        }
        for (n = 0; n < string2.length(); ++n) {
            if (string2.charAt(n) >= '0' && string2.charAt(n) <= '9') continue;
            return new SFMidiCommand(SFMidiCommand$Kind.INVALID, 0);
        }
        n = Integer.parseInt(string2);
        if (n < 1) {
            return new SFMidiCommand(SFMidiCommand$Kind.INVALID, 0);
        }
        return new SFMidiCommand(SFMidiCommand$Kind.SELECT, n);
    }
}

