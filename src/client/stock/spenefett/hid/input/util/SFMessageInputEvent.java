// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

import spenefett.hid.input.util.SFInputEvent;

public class SFMessageInputEvent
extends SFInputEvent {
    public int Message;
    public int WParam;
    public int LParam;
    public int X;
    public int Y;

    @Override
    public String toString() {
        return super.toString() + " Msg=" + this.Message + " WP=" + this.WParam + " LP=" + this.LParam + " X=" + this.X + " Y=" + this.Y;
    }
}

