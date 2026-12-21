// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

import spenefett.hid.input.util.SFInputEvent;
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;
import spenefett.util.SFGUID;
import spenefett.util.jni.SFJNStub;

public class SFDirectInputDevice {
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
    public final SFGUID GUID;
    public final String Name;
    public final String ProductName;
    public final short UsagePage;
    public final short Usage;
    public final int Type;
    public final SFInputDeviceObject[] DeviceObjects;

    public static final String typeName(int n) {
        switch (n) {
            case 17: {
                return "Device";
            }
            case 18: {
                return "Mouse";
            }
            case 19: {
                return "Keyboard";
            }
            case 20: {
                return "Joystick";
            }
            case 21: {
                return "GamePad";
            }
            case 22: {
                return "Driving";
            }
            case 23: {
                return "Flight";
            }
            case 24: {
                return "FirstPerson";
            }
            case 25: {
                return "DeviceCtrl";
            }
            case 26: {
                return "ScreenPointer";
            }
            case 27: {
                return "Remote";
            }
            case 28: {
                return "Supplemental";
            }
        }
        return "" + n;
    }

    public SFDirectInputDevice(SFGUID sFGUID) {
        this.GUID = sFGUID;
        SFInputDeviceInfo sFInputDeviceInfo = SFJNStub.getInputDeviceInfo(this.GUID.getGUID());
        assert (sFInputDeviceInfo != null);
        this.Name = sFInputDeviceInfo.getName();
        this.ProductName = sFInputDeviceInfo.getProductName();
        this.UsagePage = sFInputDeviceInfo.getUsagePage();
        this.Usage = sFInputDeviceInfo.getUsage();
        this.Type = sFInputDeviceInfo.getType();
        int n = SFJNStub.getInputDeviceObjectCount(this.GUID.getGUID());
        this.DeviceObjects = new SFInputDeviceObject[n];
        for (int i = 0; i < n; ++i) {
            this.DeviceObjects[i] = SFJNStub.getInputDeviceObject(this.GUID.getGUID(), i);
        }
    }

    public SFInputEvent[] readInputEvents() {
        return SFJNStub.readDirectInputEvents(this.GUID.getGUID());
    }

    public int acquire(boolean bl, boolean bl2) {
        return SFJNStub.acquire(this.GUID.getGUID(), bl, bl2);
    }

    public int release() {
        return SFJNStub.release(this.GUID.getGUID());
    }

    public boolean isAcquired() {
        return SFJNStub.isAcquired(this.GUID.getGUID());
    }

    public String toString() {
        return "GUID=" + String.valueOf(this.GUID) + " Name='" + this.Name + "' ProductName='" + this.ProductName + "' UsagePage=" + this.UsagePage + " Usage=" + this.Usage + " Type=" + this.Type + " DOCount = " + this.DeviceObjects.length;
    }

    public void dump() {
    }
}

