// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.input;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFMessageInputBindResponse$Result {
    Ok,
    UnparsableBinding,
    ExpectedLinearBinding,
    ExpectedSwitchBinding,
    NotBound;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFMessageInputBindResponse$Result.class.getEnumConstants()));
    }
}

