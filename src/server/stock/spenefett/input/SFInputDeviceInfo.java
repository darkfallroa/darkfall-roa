// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input;

import spenefett.util.SFGUID;

public class SFInputDeviceInfo {
    public static final int DEVTYPE_DI8_DEVICE = 17;
    public static final int DEVTYPE_DI8_MOUSE = 18;
    public static final int DEVTYPE_DI8_KEYBOARD = 19;
    public static final int DEVTYPE_DI8_JOYSTICK = 20;
    public static final int DEVTYPE_DI8_GAMEPAD = 21;
    public static final int DEVTYPE_DI8_DRIVING = 22;
    public static final int DEVTYPE_DI8_FLIGHT = 23;
    public static final int DEVTYPE_DI8_1STPERSON = 24;
    public static final int DEVTYPE_DI8_DEVICECTRL = 25;
    public static final int DEVTYPE_DI8_SCREENPOINTER = 26;
    public static final int DEVTYPE_DI8_REMOTE = 27;
    public static final int DEVTYPE_DI8_SUPPLEMENTAL = 28;
    public static final int DEVTYPE_WINDOWS_MESSAGE_QUEUE = 255;
    private SFGUID GUID;
    private String Name;
    private String ProductName;
    private short UsagePage;
    private short Usage;
    private int Type;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String getProductName() {
        return this.ProductName;
    }

    public void setProductName(String string) {
        this.ProductName = string;
    }

    public int getType() {
        return this.Type & 0xFF;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public short getUsage() {
        return this.Usage;
    }

    public void setUsage(short s2) {
        this.Usage = s2;
    }

    public short getUsagePage() {
        return this.UsagePage;
    }

    public void setUsagePage(short s2) {
        this.UsagePage = s2;
    }
}

