// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.spenefett;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFDeviceobject$TYPE
extends Enum {
    public static final /* enum */ SFDeviceobject$TYPE UNSUPPORTED = new SFDeviceobject$TYPE("UNSUPPORTED", 0, 0);
    public static final /* enum */ SFDeviceobject$TYPE KEY = new SFDeviceobject$TYPE("KEY", 1, 1);
    public static final /* enum */ SFDeviceobject$TYPE BUTTON = new SFDeviceobject$TYPE("BUTTON", 2, 2);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_X = new SFDeviceobject$TYPE("AXIS_X", 3, 3);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_Y = new SFDeviceobject$TYPE("AXIS_Y", 4, 4);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_Z = new SFDeviceobject$TYPE("AXIS_Z", 5, 5);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_ROTX = new SFDeviceobject$TYPE("AXIS_ROTX", 6, 6);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_ROTY = new SFDeviceobject$TYPE("AXIS_ROTY", 7, 7);
    public static final /* enum */ SFDeviceobject$TYPE AXIS_ROTZ = new SFDeviceobject$TYPE("AXIS_ROTZ", 8, 8);
    public static final /* enum */ SFDeviceobject$TYPE SLIDER = new SFDeviceobject$TYPE("SLIDER", 9, 9);
    public static final /* enum */ SFDeviceobject$TYPE POV = new SFDeviceobject$TYPE("POV", 10, 10);
    public static final List ListOfValue;
    public final int Value;
    private static final /* synthetic */ SFDeviceobject$TYPE[] beex;

    public static SFDeviceobject$TYPE[] values() {
        return (SFDeviceobject$TYPE[])beex.clone();
    }

    public static SFDeviceobject$TYPE valueOf(String string) {
        return Enum.valueOf(SFDeviceobject$TYPE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDeviceobject$TYPE() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.Value = var3_1;
    }

    private static /* synthetic */ SFDeviceobject$TYPE[] qki() {
        return new SFDeviceobject$TYPE[]{UNSUPPORTED, KEY, BUTTON, AXIS_X, AXIS_Y, AXIS_Z, AXIS_ROTX, AXIS_ROTY, AXIS_ROTZ, SLIDER, POV};
    }

    static {
        beex = SFDeviceobject$TYPE.qki();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFDeviceobject$TYPE[])SFDeviceobject$TYPE.class.getEnumConstants()));
    }
}

