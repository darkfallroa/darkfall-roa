// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFScrollMode
extends Enum {
    public static final /* enum */ SFScrollMode LINE = new SFScrollMode("LINE", 0);
    public static final /* enum */ SFScrollMode PAGE = new SFScrollMode("PAGE", 1);
    public static final /* enum */ SFScrollMode END = new SFScrollMode("END", 2);
    public static final List ListOfValue;
    private static final /* synthetic */ SFScrollMode[] axow;

    public static SFScrollMode[] values() {
        return (SFScrollMode[])axow.clone();
    }

    public static SFScrollMode valueOf(String string) {
        return Enum.valueOf(SFScrollMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFScrollMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFScrollMode[] pbo() {
        return new SFScrollMode[]{LINE, PAGE, END};
    }

    static {
        axow = SFScrollMode.pbo();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFScrollMode[])SFScrollMode.class.getEnumConstants()));
    }
}

