// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$Races
extends Enum {
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_UNKNOWN_ENUM = new SFDarkfallConstants$Races("DF_RACE_UNKNOWN_ENUM", 0, "unknown");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_ALFAR_ENUM = new SFDarkfallConstants$Races("DF_RACE_ALFAR_ENUM", 1, "alfar");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_DWARF_ENUM = new SFDarkfallConstants$Races("DF_RACE_DWARF_ENUM", 2, "dwarf");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_HUMAN_ENUM = new SFDarkfallConstants$Races("DF_RACE_HUMAN_ENUM", 3, "human");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_MAHIRIM_ENUM = new SFDarkfallConstants$Races("DF_RACE_MAHIRIM_ENUM", 4, "mahirim");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_MIRDAIN_ENUM = new SFDarkfallConstants$Races("DF_RACE_MIRDAIN_ENUM", 5, "mirdain");
    public static final /* enum */ SFDarkfallConstants$Races DF_RACE_ORK_ENUM = new SFDarkfallConstants$Races("DF_RACE_ORK_ENUM", 6, "ork");
    String amr;
    private static final /* synthetic */ SFDarkfallConstants$Races[] ams;

    public static SFDarkfallConstants$Races[] values() {
        return (SFDarkfallConstants$Races[])ams.clone();
    }

    public static SFDarkfallConstants$Races valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$Races.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$Races() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.amr = var3_1;
    }

    private static /* synthetic */ SFDarkfallConstants$Races[] acw() {
        return new SFDarkfallConstants$Races[]{DF_RACE_UNKNOWN_ENUM, DF_RACE_ALFAR_ENUM, DF_RACE_DWARF_ENUM, DF_RACE_HUMAN_ENUM, DF_RACE_MAHIRIM_ENUM, DF_RACE_MIRDAIN_ENUM, DF_RACE_ORK_ENUM};
    }

    static {
        ams = SFDarkfallConstants$Races.acw();
    }
}

