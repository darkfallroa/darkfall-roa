// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;

final class SFInputRouterForDarkfall$AcquisitionMode
extends Enum {
    public static final /* enum */ SFInputRouterForDarkfall$AcquisitionMode None = new SFInputRouterForDarkfall$AcquisitionMode("None", 0);
    public static final /* enum */ SFInputRouterForDarkfall$AcquisitionMode WinMsgQueue = new SFInputRouterForDarkfall$AcquisitionMode("WinMsgQueue", 1);
    public static final /* enum */ SFInputRouterForDarkfall$AcquisitionMode Mixed = new SFInputRouterForDarkfall$AcquisitionMode("Mixed", 2);
    public static final /* enum */ SFInputRouterForDarkfall$AcquisitionMode DirectInput = new SFInputRouterForDarkfall$AcquisitionMode("DirectInput", 3);
    public static final List ListOfValue;
    private static final /* synthetic */ SFInputRouterForDarkfall$AcquisitionMode[] bdju;

    public static SFInputRouterForDarkfall$AcquisitionMode[] values() {
        return (SFInputRouterForDarkfall$AcquisitionMode[])bdju.clone();
    }

    public static SFInputRouterForDarkfall$AcquisitionMode valueOf(String string) {
        return Enum.valueOf(SFInputRouterForDarkfall$AcquisitionMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInputRouterForDarkfall$AcquisitionMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFInputRouterForDarkfall$AcquisitionMode[] qgt() {
        return new SFInputRouterForDarkfall$AcquisitionMode[]{None, WinMsgQueue, Mixed, DirectInput};
    }

    static {
        bdju = SFInputRouterForDarkfall$AcquisitionMode.qgt();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFInputRouterForDarkfall$WindowState[])SFInputRouterForDarkfall$WindowState.class.getEnumConstants()));
    }
}

