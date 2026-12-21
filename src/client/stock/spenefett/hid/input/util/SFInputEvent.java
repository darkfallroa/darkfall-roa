// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

import spenefett.util.SFGUID;

public class SFInputEvent {
    public static final int TypeDeviceAcquired = 0;
    public static final int TypeDeviceReleased = 1;
    public static final int TypeDeviceLost = 2;
    public static final int TypeDeviceOverflowed = 3;
    public static final int TypeButtonInput = 4;
    public static final int TypeAxisInput = 5;
    public static final int TypePOVInput = 6;
    public static final int TypeMessageInput = 7;
    public SFGUID DeviceGUID;
    public int Type;
    public int TimeStamp;

    public String toString() {
        if (this.DeviceGUID == null) {
            return "Type=" + this.Type + " TS=" + this.TimeStamp;
        }
        return "DG=" + String.valueOf(this.DeviceGUID) + " Type=" + this.Type + " TS=" + this.TimeStamp;
    }
}

