// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForTerritoryControl$LAWLESS_SETTINGS
extends Enum {
    public static final /* enum */ SFManagerForTerritoryControl$LAWLESS_SETTINGS LAWLESS = new SFManagerForTerritoryControl$LAWLESS_SETTINGS("LAWLESS", 0);
    public static final /* enum */ SFManagerForTerritoryControl$LAWLESS_SETTINGS LAWFUL_LAWLESS = new SFManagerForTerritoryControl$LAWLESS_SETTINGS("LAWFUL_LAWLESS", 1);
    public static final /* enum */ SFManagerForTerritoryControl$LAWLESS_SETTINGS LAWFUL_LAWFUL = new SFManagerForTerritoryControl$LAWLESS_SETTINGS("LAWFUL_LAWFUL", 2);
    private static final /* synthetic */ SFManagerForTerritoryControl$LAWLESS_SETTINGS[] avna;

    public static SFManagerForTerritoryControl$LAWLESS_SETTINGS[] values() {
        return (SFManagerForTerritoryControl$LAWLESS_SETTINGS[])avna.clone();
    }

    public static SFManagerForTerritoryControl$LAWLESS_SETTINGS valueOf(String string) {
        return Enum.valueOf(SFManagerForTerritoryControl$LAWLESS_SETTINGS.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForTerritoryControl$LAWLESS_SETTINGS() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForTerritoryControl$LAWLESS_SETTINGS[] ooh() {
        return new SFManagerForTerritoryControl$LAWLESS_SETTINGS[]{LAWLESS, LAWFUL_LAWLESS, LAWFUL_LAWFUL};
    }

    static {
        avna = SFManagerForTerritoryControl$LAWLESS_SETTINGS.ooh();
    }
}

