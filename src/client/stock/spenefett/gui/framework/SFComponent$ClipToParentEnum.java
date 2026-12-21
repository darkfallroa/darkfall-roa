// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

public final class SFComponent$ClipToParentEnum
extends Enum {
    public static final /* enum */ SFComponent$ClipToParentEnum ON = new SFComponent$ClipToParentEnum("ON", 0);
    public static final /* enum */ SFComponent$ClipToParentEnum OFF = new SFComponent$ClipToParentEnum("OFF", 1);
    public static final /* enum */ SFComponent$ClipToParentEnum INHERIT = new SFComponent$ClipToParentEnum("INHERIT", 2);
    private static final /* synthetic */ SFComponent$ClipToParentEnum[] axha;

    public static SFComponent$ClipToParentEnum[] values() {
        return (SFComponent$ClipToParentEnum[])axha.clone();
    }

    public static SFComponent$ClipToParentEnum valueOf(String string) {
        return Enum.valueOf(SFComponent$ClipToParentEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponent$ClipToParentEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponent$ClipToParentEnum[] oxo() {
        return new SFComponent$ClipToParentEnum[]{ON, OFF, INHERIT};
    }

    static {
        axha = SFComponent$ClipToParentEnum.oxo();
    }
}

