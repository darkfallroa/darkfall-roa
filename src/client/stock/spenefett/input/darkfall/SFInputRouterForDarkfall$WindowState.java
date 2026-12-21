// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFInputRouterForDarkfall$WindowState
extends Enum {
    public static final /* enum */ SFInputRouterForDarkfall$WindowState Minimized = new SFInputRouterForDarkfall$WindowState("Minimized", 0);
    public static final /* enum */ SFInputRouterForDarkfall$WindowState Windowed = new SFInputRouterForDarkfall$WindowState("Windowed", 1);
    public static final /* enum */ SFInputRouterForDarkfall$WindowState Fullscreen = new SFInputRouterForDarkfall$WindowState("Fullscreen", 2);
    public static final List ListOfValue;
    private static final /* synthetic */ SFInputRouterForDarkfall$WindowState[] bdjv;

    public static SFInputRouterForDarkfall$WindowState[] values() {
        return (SFInputRouterForDarkfall$WindowState[])bdjv.clone();
    }

    public static SFInputRouterForDarkfall$WindowState valueOf(String string) {
        return Enum.valueOf(SFInputRouterForDarkfall$WindowState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInputRouterForDarkfall$WindowState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFInputRouterForDarkfall$WindowState[] qgu() {
        return new SFInputRouterForDarkfall$WindowState[]{Minimized, Windowed, Fullscreen};
    }

    static {
        bdjv = SFInputRouterForDarkfall$WindowState.qgu();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFInputRouterForDarkfall$WindowState[])SFInputRouterForDarkfall$WindowState.class.getEnumConstants()));
    }
}

