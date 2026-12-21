// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForParty$LinkRole
extends Enum {
    public static final /* enum */ SFManagerForParty$LinkRole NONE = new SFManagerForParty$LinkRole("NONE", 0);
    public static final /* enum */ SFManagerForParty$LinkRole COMMANDER = new SFManagerForParty$LinkRole("COMMANDER", 1);
    public static final /* enum */ SFManagerForParty$LinkRole LIEUTENANT = new SFManagerForParty$LinkRole("LIEUTENANT", 2);
    private static final /* synthetic */ SFManagerForParty$LinkRole[] chco;

    public static SFManagerForParty$LinkRole[] values() {
        return (SFManagerForParty$LinkRole[])chco.clone();
    }

    public static SFManagerForParty$LinkRole valueOf(String string) {
        return Enum.valueOf(SFManagerForParty$LinkRole.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForParty$LinkRole() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForParty$LinkRole[] vhe() {
        return new SFManagerForParty$LinkRole[]{NONE, COMMANDER, LIEUTENANT};
    }

    static {
        chco = SFManagerForParty$LinkRole.vhe();
    }
}

