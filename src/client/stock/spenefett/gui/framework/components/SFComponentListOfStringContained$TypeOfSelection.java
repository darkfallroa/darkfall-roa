// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentListOfStringContained$TypeOfSelection
extends Enum {
    public static final /* enum */ SFComponentListOfStringContained$TypeOfSelection None = new SFComponentListOfStringContained$TypeOfSelection("None", 0);
    public static final /* enum */ SFComponentListOfStringContained$TypeOfSelection Single = new SFComponentListOfStringContained$TypeOfSelection("Single", 1);
    public static final /* enum */ SFComponentListOfStringContained$TypeOfSelection Range = new SFComponentListOfStringContained$TypeOfSelection("Range", 2);
    public static final /* enum */ SFComponentListOfStringContained$TypeOfSelection Multi = new SFComponentListOfStringContained$TypeOfSelection("Multi", 3);
    private static final /* synthetic */ SFComponentListOfStringContained$TypeOfSelection[] azud;

    public static SFComponentListOfStringContained$TypeOfSelection[] values() {
        return (SFComponentListOfStringContained$TypeOfSelection[])azud.clone();
    }

    public static SFComponentListOfStringContained$TypeOfSelection valueOf(String string) {
        return Enum.valueOf(SFComponentListOfStringContained$TypeOfSelection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentListOfStringContained$TypeOfSelection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentListOfStringContained$TypeOfSelection[] pmc() {
        return new SFComponentListOfStringContained$TypeOfSelection[]{None, Single, Range, Multi};
    }

    static {
        azud = SFComponentListOfStringContained$TypeOfSelection.pmc();
    }
}

