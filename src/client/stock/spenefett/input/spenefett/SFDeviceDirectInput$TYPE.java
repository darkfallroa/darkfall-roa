// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.spenefett;

public final class SFDeviceDirectInput$TYPE
extends Enum {
    public static final /* enum */ SFDeviceDirectInput$TYPE KEYBOARD = new SFDeviceDirectInput$TYPE("KEYBOARD", 0);
    public static final /* enum */ SFDeviceDirectInput$TYPE MOUSE = new SFDeviceDirectInput$TYPE("MOUSE", 1);
    public static final /* enum */ SFDeviceDirectInput$TYPE JOYSTICK = new SFDeviceDirectInput$TYPE("JOYSTICK", 2);
    public static final /* enum */ SFDeviceDirectInput$TYPE GAMEPAD = new SFDeviceDirectInput$TYPE("GAMEPAD", 3);
    public static final /* enum */ SFDeviceDirectInput$TYPE DRIVING = new SFDeviceDirectInput$TYPE("DRIVING", 4);
    public static final /* enum */ SFDeviceDirectInput$TYPE FLIGHT = new SFDeviceDirectInput$TYPE("FLIGHT", 5);
    public static final /* enum */ SFDeviceDirectInput$TYPE FIRSTPERSON = new SFDeviceDirectInput$TYPE("FIRSTPERSON", 6);
    public static final /* enum */ SFDeviceDirectInput$TYPE DEVICECTRL = new SFDeviceDirectInput$TYPE("DEVICECTRL", 7);
    public static final /* enum */ SFDeviceDirectInput$TYPE SCREENPOINTER = new SFDeviceDirectInput$TYPE("SCREENPOINTER", 8);
    public static final /* enum */ SFDeviceDirectInput$TYPE REMOTE = new SFDeviceDirectInput$TYPE("REMOTE", 9);
    public static final /* enum */ SFDeviceDirectInput$TYPE SUPPLEMENTAL = new SFDeviceDirectInput$TYPE("SUPPLEMENTAL", 10);
    public static final /* enum */ SFDeviceDirectInput$TYPE OTHER = new SFDeviceDirectInput$TYPE("OTHER", 11);
    public static final /* enum */ SFDeviceDirectInput$TYPE UNKNOWN = new SFDeviceDirectInput$TYPE("UNKNOWN", 12);
    private static final /* synthetic */ SFDeviceDirectInput$TYPE[] bedm;

    public static SFDeviceDirectInput$TYPE[] values() {
        return (SFDeviceDirectInput$TYPE[])bedm.clone();
    }

    public static SFDeviceDirectInput$TYPE valueOf(String string) {
        return Enum.valueOf(SFDeviceDirectInput$TYPE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDeviceDirectInput$TYPE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDeviceDirectInput$TYPE[] qjz() {
        return new SFDeviceDirectInput$TYPE[]{KEYBOARD, MOUSE, JOYSTICK, GAMEPAD, DRIVING, FLIGHT, FIRSTPERSON, DEVICECTRL, SCREENPOINTER, REMOTE, SUPPLEMENTAL, OTHER, UNKNOWN};
    }

    static {
        bedm = SFDeviceDirectInput$TYPE.qjz();
    }
}

