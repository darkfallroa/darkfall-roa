// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

import spenefett.hid.input.util.SFDirectInputDevice;
import spenefett.hid.input.util.SFInputEvent;
import spenefett.input.SFInputDeviceObject;

public class SFDirectInputEvent
extends SFInputEvent {
    public SFDirectInputDevice Device;
    public SFInputDeviceObject DeviceObject;
    public int DeviceObjectIndex;
    public int Value;
    public int Sequence;

    @Override
    public String toString() {
        return super.toString() + " DOI=" + this.DeviceObjectIndex + " V=" + this.Value + " S=" + this.Sequence;
    }
}

