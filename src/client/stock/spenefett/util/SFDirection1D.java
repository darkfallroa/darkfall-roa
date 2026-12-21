// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFDirection1D
extends Enum {
    public static final /* enum */ SFDirection1D BACKWARD = new SFDirection1D("BACKWARD", 0, -1);
    public static final /* enum */ SFDirection1D NONE = new SFDirection1D("NONE", 1, 0);
    public static final /* enum */ SFDirection1D FORWARD = new SFDirection1D("FORWARD", 2, 1);
    public static final List ListOfValue;
    public final int SignValue;
    private static final /* synthetic */ SFDirection1D[] bsyf;

    public static SFDirection1D[] values() {
        return (SFDirection1D[])bsyf.clone();
    }

    public static SFDirection1D valueOf(String string) {
        return Enum.valueOf(SFDirection1D.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDirection1D() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.SignValue = var3_1;
    }

    public final SFDirection1D opposite() {
        switch (this.ordinal()) {
            case 0: {
                return FORWARD;
            }
            case 2: {
                return BACKWARD;
            }
            case 1: {
                return NONE;
            }
        }
        assert (false);
        return NONE;
    }

    private static /* synthetic */ SFDirection1D[] sar() {
        return new SFDirection1D[]{BACKWARD, NONE, FORWARD};
    }

    static {
        bsyf = SFDirection1D.sar();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFDirection1D[])SFDirection1D.class.getEnumConstants()));
    }
}

