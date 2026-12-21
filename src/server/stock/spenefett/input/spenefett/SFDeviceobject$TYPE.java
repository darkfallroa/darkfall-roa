// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.spenefett;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFDeviceobject$TYPE {
    UNSUPPORTED(0),
    KEY(1),
    BUTTON(2),
    AXIS_X(3),
    AXIS_Y(4),
    AXIS_Z(5),
    AXIS_ROTX(6),
    AXIS_ROTY(7),
    AXIS_ROTZ(8),
    SLIDER(9),
    POV(10);

    public static final List ListOfValue;
    public final int Value;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDeviceobject$TYPE() {
        void var3_1;
        this.Value = var3_1;
    }

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFDeviceobject$TYPE.class.getEnumConstants()));
    }
}

