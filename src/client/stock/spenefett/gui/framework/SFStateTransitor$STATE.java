// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFStateTransitor$STATE
extends Enum {
    public static final /* enum */ SFStateTransitor$STATE ALPHA = new SFStateTransitor$STATE("ALPHA", 0);
    public static final /* enum */ SFStateTransitor$STATE BETA = new SFStateTransitor$STATE("BETA", 1);
    public static final /* enum */ SFStateTransitor$STATE FROM_BETA_TO_ALPHA = new SFStateTransitor$STATE("FROM_BETA_TO_ALPHA", 2);
    public static final /* enum */ SFStateTransitor$STATE FROM_ALPHA_TO_BETA = new SFStateTransitor$STATE("FROM_ALPHA_TO_BETA", 3);
    private static final int axrh = 2;
    public static final List ListOfValue;
    private static final /* synthetic */ SFStateTransitor$STATE[] axri;

    public static SFStateTransitor$STATE[] values() {
        return (SFStateTransitor$STATE[])axri.clone();
    }

    public static SFStateTransitor$STATE valueOf(String string) {
        return Enum.valueOf(SFStateTransitor$STATE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStateTransitor$STATE() {
        void var2_-1;
        void var1_-1;
    }

    public final SFStateTransitor$STATE withTransition() {
        return (SFStateTransitor$STATE)((Object)ListOfValue.get(this.ordinal() | 2));
    }

    public final SFStateTransitor$STATE withoutTransition() {
        return (SFStateTransitor$STATE)((Object)ListOfValue.get(this.ordinal() & 0xFFFFFFFD));
    }

    public final boolean isInTransition() {
        return (this.ordinal() & 2) != 0;
    }

    private static /* synthetic */ SFStateTransitor$STATE[] pcm() {
        return new SFStateTransitor$STATE[]{ALPHA, BETA, FROM_BETA_TO_ALPHA, FROM_ALPHA_TO_BETA};
    }

    static {
        axri = SFStateTransitor$STATE.pcm();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFStateTransitor$STATE[])SFStateTransitor$STATE.class.getEnumConstants()));
    }
}

