// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;

public enum SFInputRouterForDarkfall$AcquisitionMode {
    None,
    WinMsgQueue,
    Mixed,
    DirectInput;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFInputRouterForDarkfall$WindowState.class.getEnumConstants()));
    }
}

