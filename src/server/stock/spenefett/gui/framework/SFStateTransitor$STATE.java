// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFStateTransitor$STATE {
    ALPHA,
    BETA,
    FROM_BETA_TO_ALPHA,
    FROM_ALPHA_TO_BETA;

    private static final int hbn = 2;
    public static final List ListOfValue;

    public final SFStateTransitor$STATE withTransition() {
        return (SFStateTransitor$STATE)((Object)ListOfValue.get(this.ordinal() | 2));
    }

    public final SFStateTransitor$STATE withoutTransition() {
        return (SFStateTransitor$STATE)((Object)ListOfValue.get(this.ordinal() & 0xFFFFFFFD));
    }

    public final boolean isInTransition() {
        return (this.ordinal() & 2) != 0;
    }

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFStateTransitor$STATE.class.getEnumConstants()));
    }
}

