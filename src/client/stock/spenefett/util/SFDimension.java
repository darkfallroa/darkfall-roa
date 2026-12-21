// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFDimension
extends Enum {
    public static final /* enum */ SFDimension HORIZONTAL = new SFDimension("HORIZONTAL", 0);
    public static final /* enum */ SFDimension VERTICAL = new SFDimension("VERTICAL", 1);
    public static final List ListOfValue;
    private static final /* synthetic */ SFDimension[] bsyd;

    public static SFDimension[] values() {
        return (SFDimension[])bsyd.clone();
    }

    public static SFDimension valueOf(String string) {
        return Enum.valueOf(SFDimension.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDimension() {
        void var2_-1;
        void var1_-1;
    }

    public final SFDimension other() {
        return (SFDimension)((Object)ListOfValue.get(1 - this.ordinal()));
    }

    private static /* synthetic */ SFDimension[] saq() {
        return new SFDimension[]{HORIZONTAL, VERTICAL};
    }

    static {
        bsyd = SFDimension.saq();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFDimension[])SFDimension.class.getEnumConstants()));
    }
}

