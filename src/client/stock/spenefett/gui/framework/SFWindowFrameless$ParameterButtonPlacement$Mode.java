// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

public final class SFWindowFrameless$ParameterButtonPlacement$Mode
extends Enum {
    public static final /* enum */ SFWindowFrameless$ParameterButtonPlacement$Mode INSIDE = new SFWindowFrameless$ParameterButtonPlacement$Mode("INSIDE", 0);
    public static final /* enum */ SFWindowFrameless$ParameterButtonPlacement$Mode STRIP = new SFWindowFrameless$ParameterButtonPlacement$Mode("STRIP", 1);
    private static final /* synthetic */ SFWindowFrameless$ParameterButtonPlacement$Mode[] cwgb;

    public static SFWindowFrameless$ParameterButtonPlacement$Mode[] values() {
        return (SFWindowFrameless$ParameterButtonPlacement$Mode[])cwgb.clone();
    }

    public static SFWindowFrameless$ParameterButtonPlacement$Mode valueOf(String string) {
        return Enum.valueOf(SFWindowFrameless$ParameterButtonPlacement$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWindowFrameless$ParameterButtonPlacement$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFWindowFrameless$ParameterButtonPlacement$Mode[] you() {
        return new SFWindowFrameless$ParameterButtonPlacement$Mode[]{INSIDE, STRIP};
    }

    static {
        cwgb = SFWindowFrameless$ParameterButtonPlacement$Mode.you();
    }
}

