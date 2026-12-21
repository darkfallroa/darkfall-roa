// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.gui;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFGuiMarkerRequestMessage$OPERATION
extends Enum {
    public static final /* enum */ SFGuiMarkerRequestMessage$OPERATION CREATE = new SFGuiMarkerRequestMessage$OPERATION("CREATE", 0);
    public static final /* enum */ SFGuiMarkerRequestMessage$OPERATION MODIFY = new SFGuiMarkerRequestMessage$OPERATION("MODIFY", 1);
    public static final /* enum */ SFGuiMarkerRequestMessage$OPERATION DELETE = new SFGuiMarkerRequestMessage$OPERATION("DELETE", 2);
    public static final List ListOfValue;
    private static final /* synthetic */ SFGuiMarkerRequestMessage$OPERATION[] ahxx;

    public static SFGuiMarkerRequestMessage$OPERATION[] values() {
        return (SFGuiMarkerRequestMessage$OPERATION[])ahxx.clone();
    }

    public static SFGuiMarkerRequestMessage$OPERATION valueOf(String string) {
        return Enum.valueOf(SFGuiMarkerRequestMessage$OPERATION.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuiMarkerRequestMessage$OPERATION() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGuiMarkerRequestMessage$OPERATION[] lct() {
        return new SFGuiMarkerRequestMessage$OPERATION[]{CREATE, MODIFY, DELETE};
    }

    static {
        ahxx = SFGuiMarkerRequestMessage$OPERATION.lct();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiMarkerRequestMessage$OPERATION[])SFGuiMarkerRequestMessage$OPERATION.class.getEnumConstants()));
    }
}

