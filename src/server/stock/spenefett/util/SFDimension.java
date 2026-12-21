// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFDimension {
    HORIZONTAL,
    VERTICAL;

    public static final List ListOfValue;

    public final SFDimension other() {
        return (SFDimension)((Object)ListOfValue.get(1 - this.ordinal()));
    }

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFDimension.class.getEnumConstants()));
    }
}

