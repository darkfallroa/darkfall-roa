// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class IViewport$ScrollbarUsage
extends Enum {
    public static final /* enum */ IViewport$ScrollbarUsage Never = new IViewport$ScrollbarUsage("Never", 0);
    public static final /* enum */ IViewport$ScrollbarUsage IfNeeded = new IViewport$ScrollbarUsage("IfNeeded", 1);
    public static final /* enum */ IViewport$ScrollbarUsage Always = new IViewport$ScrollbarUsage("Always", 2);
    public static final List ListOfValue;
    private static final /* synthetic */ IViewport$ScrollbarUsage[] axdy;

    public static IViewport$ScrollbarUsage[] values() {
        return (IViewport$ScrollbarUsage[])axdy.clone();
    }

    public static IViewport$ScrollbarUsage valueOf(String string) {
        return Enum.valueOf(IViewport$ScrollbarUsage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IViewport$ScrollbarUsage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ IViewport$ScrollbarUsage[] oug() {
        return new IViewport$ScrollbarUsage[]{Never, IfNeeded, Always};
    }

    static {
        axdy = IViewport$ScrollbarUsage.oug();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((IViewport$ScrollbarUsage[])IViewport$ScrollbarUsage.class.getEnumConstants()));
    }
}

