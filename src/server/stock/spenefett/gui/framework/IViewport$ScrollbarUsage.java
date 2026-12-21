// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum IViewport$ScrollbarUsage {
    Never,
    IfNeeded,
    Always;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(IViewport$ScrollbarUsage.class.getEnumConstants()));
    }
}

