// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

public final class SFInputDeviceType
extends Enum {
    public static final /* enum */ SFInputDeviceType KEYBOARD = new SFInputDeviceType("KEYBOARD", 0);
    public static final /* enum */ SFInputDeviceType MOUSE = new SFInputDeviceType("MOUSE", 1);
    public static final /* enum */ SFInputDeviceType JOYSTICK = new SFInputDeviceType("JOYSTICK", 2);
    public static final /* enum */ SFInputDeviceType POV = new SFInputDeviceType("POV", 3);
    private static final /* synthetic */ SFInputDeviceType[] bcze;

    public static SFInputDeviceType[] values() {
        return (SFInputDeviceType[])bcze.clone();
    }

    public static SFInputDeviceType valueOf(String string) {
        return Enum.valueOf(SFInputDeviceType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInputDeviceType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFInputDeviceType[] qfl() {
        return new SFInputDeviceType[]{KEYBOARD, MOUSE, JOYSTICK, POV};
    }

    static {
        bcze = SFInputDeviceType.qfl();
    }
}

