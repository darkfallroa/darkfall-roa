// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForTerritoryControl$SESSIONSTATE
extends Enum {
    public static final /* enum */ SFManagerForTerritoryControl$SESSIONSTATE INACTIVE = new SFManagerForTerritoryControl$SESSIONSTATE("INACTIVE", 0);
    public static final /* enum */ SFManagerForTerritoryControl$SESSIONSTATE EVIL = new SFManagerForTerritoryControl$SESSIONSTATE("EVIL", 1);
    public static final /* enum */ SFManagerForTerritoryControl$SESSIONSTATE GOOD = new SFManagerForTerritoryControl$SESSIONSTATE("GOOD", 2);
    private static final /* synthetic */ SFManagerForTerritoryControl$SESSIONSTATE[] avnb;

    public static SFManagerForTerritoryControl$SESSIONSTATE[] values() {
        return (SFManagerForTerritoryControl$SESSIONSTATE[])avnb.clone();
    }

    public static SFManagerForTerritoryControl$SESSIONSTATE valueOf(String string) {
        return Enum.valueOf(SFManagerForTerritoryControl$SESSIONSTATE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForTerritoryControl$SESSIONSTATE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForTerritoryControl$SESSIONSTATE[] ooi() {
        return new SFManagerForTerritoryControl$SESSIONSTATE[]{INACTIVE, EVIL, GOOD};
    }

    static {
        avnb = SFManagerForTerritoryControl$SESSIONSTATE.ooi();
    }
}

