// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFDragDropServer$STATE
extends Enum {
    public static final /* enum */ SFDragDropServer$STATE IDLE = new SFDragDropServer$STATE("IDLE", 0);
    public static final /* enum */ SFDragDropServer$STATE CHECKING = new SFDragDropServer$STATE("CHECKING", 1);
    public static final /* enum */ SFDragDropServer$STATE ACTIVE = new SFDragDropServer$STATE("ACTIVE", 2);
    public static final List ListOfValue;
    private static final /* synthetic */ SFDragDropServer$STATE[] axjm;

    public static SFDragDropServer$STATE[] values() {
        return (SFDragDropServer$STATE[])axjm.clone();
    }

    public static SFDragDropServer$STATE valueOf(String string) {
        return Enum.valueOf(SFDragDropServer$STATE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDragDropServer$STATE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDragDropServer$STATE[] oym() {
        return new SFDragDropServer$STATE[]{IDLE, CHECKING, ACTIVE};
    }

    static {
        axjm = SFDragDropServer$STATE.oym();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFDragDropServer$STATE[])SFDragDropServer$STATE.class.getEnumConstants()));
    }
}

