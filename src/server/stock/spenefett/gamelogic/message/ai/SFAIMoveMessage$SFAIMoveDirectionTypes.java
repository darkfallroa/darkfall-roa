// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.ai;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAIMoveMessage$SFAIMoveDirectionTypes {
    FORWARD,
    BACKWARD,
    RIGHT,
    LEFT;

    public static final List Values;

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAIMoveMessage$SFAIMoveDirectionTypes.class.getEnumConstants()));
    }
}

