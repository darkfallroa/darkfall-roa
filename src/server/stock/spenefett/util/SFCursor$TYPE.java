// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFCursor$TYPE {
    APPSTARTING,
    ARROW,
    CROSS,
    HAND,
    HELP,
    IBEAM,
    NO,
    SIZEALL,
    SIZENESW,
    SIZENS,
    SIZENWSE,
    SIZEWE,
    UPARROW,
    WAIT;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFCursor$TYPE.class.getEnumConstants()));
    }
}

