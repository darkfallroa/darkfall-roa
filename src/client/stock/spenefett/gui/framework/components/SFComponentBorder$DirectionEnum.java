// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFComponentBorder$DirectionEnum
extends Enum {
    public static final /* enum */ SFComponentBorder$DirectionEnum SW = new SFComponentBorder$DirectionEnum("SW", 0, 12);
    public static final /* enum */ SFComponentBorder$DirectionEnum SE = new SFComponentBorder$DirectionEnum("SE", 1, 6);
    public static final /* enum */ SFComponentBorder$DirectionEnum NW = new SFComponentBorder$DirectionEnum("NW", 2, 9);
    public static final /* enum */ SFComponentBorder$DirectionEnum NE = new SFComponentBorder$DirectionEnum("NE", 3, 3);
    public static final /* enum */ SFComponentBorder$DirectionEnum N = new SFComponentBorder$DirectionEnum("N", 4, 1);
    public static final /* enum */ SFComponentBorder$DirectionEnum S = new SFComponentBorder$DirectionEnum("S", 5, 4);
    public static final /* enum */ SFComponentBorder$DirectionEnum W = new SFComponentBorder$DirectionEnum("W", 6, 8);
    public static final /* enum */ SFComponentBorder$DirectionEnum E = new SFComponentBorder$DirectionEnum("E", 7, 2);
    public static final List ListOfValue;
    private int ayxt;
    private static final /* synthetic */ SFComponentBorder$DirectionEnum[] ayxu;

    public static SFComponentBorder$DirectionEnum[] values() {
        return (SFComponentBorder$DirectionEnum[])ayxu.clone();
    }

    public static SFComponentBorder$DirectionEnum valueOf(String string) {
        return Enum.valueOf(SFComponentBorder$DirectionEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentBorder$DirectionEnum() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.ayxt = var3_1;
    }

    public boolean contains(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        return (this.ayxt & sFComponentBorder$DirectionEnum.ayxt) != 0;
    }

    public static SFComponentBorder$DirectionEnum remove(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum, SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum2) {
        if (sFComponentBorder$DirectionEnum == null) {
            return null;
        }
        if (sFComponentBorder$DirectionEnum2 == null) {
            return sFComponentBorder$DirectionEnum;
        }
        int n = sFComponentBorder$DirectionEnum.ayxt & sFComponentBorder$DirectionEnum2.ayxt;
        if (n == sFComponentBorder$DirectionEnum.ayxt) {
            return sFComponentBorder$DirectionEnum;
        }
        for (SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum3 : ListOfValue) {
            if (sFComponentBorder$DirectionEnum3.ayxt != n) continue;
            return sFComponentBorder$DirectionEnum3;
        }
        return null;
    }

    private static /* synthetic */ SFComponentBorder$DirectionEnum[] pil() {
        return new SFComponentBorder$DirectionEnum[]{SW, SE, NW, NE, N, S, W, E};
    }

    static {
        ayxu = SFComponentBorder$DirectionEnum.pil();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFComponentBorder$DirectionEnum[])SFComponentBorder$DirectionEnum.class.getEnumConstants()));
    }
}

