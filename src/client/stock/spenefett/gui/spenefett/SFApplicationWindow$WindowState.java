// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.spenefett;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFApplicationWindow$WindowState {
    MINIMIZED,
    WINDOWED,
    FULLSCREEN;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFApplicationWindow$WindowState[])SFApplicationWindow$WindowState.class.getEnumConstants()));
    }
}

