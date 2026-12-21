// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public final class SFCityConverter$CityRace
extends Enum {
    public static final /* enum */ SFCityConverter$CityRace UNKNOWN = new SFCityConverter$CityRace("UNKNOWN", 0, "Select..");
    public static final /* enum */ SFCityConverter$CityRace ALFAR = new SFCityConverter$CityRace("ALFAR", 1, "alfar");
    public static final /* enum */ SFCityConverter$CityRace DWARF = new SFCityConverter$CityRace("DWARF", 2, "dwarf");
    public static final /* enum */ SFCityConverter$CityRace HUMAN = new SFCityConverter$CityRace("HUMAN", 3, "human");
    public static final /* enum */ SFCityConverter$CityRace MAHIRIM = new SFCityConverter$CityRace("MAHIRIM", 4, "mahirim");
    public static final /* enum */ SFCityConverter$CityRace MIRDAIN = new SFCityConverter$CityRace("MIRDAIN", 5, "mirdain");
    public static final /* enum */ SFCityConverter$CityRace ORK = new SFCityConverter$CityRace("ORK", 6, "ork");
    private String Name;
    private static final /* synthetic */ SFCityConverter$CityRace[] kwb;

    public static SFCityConverter$CityRace[] values() {
        return (SFCityConverter$CityRace[])kwb.clone();
    }

    public static SFCityConverter$CityRace valueOf(String string) {
        return Enum.valueOf(SFCityConverter$CityRace.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityConverter$CityRace() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.Name = var3_1;
    }

    public String toString() {
        return this.Name;
    }

    private static /* synthetic */ SFCityConverter$CityRace[] dxn() {
        return new SFCityConverter$CityRace[]{UNKNOWN, ALFAR, DWARF, HUMAN, MAHIRIM, MIRDAIN, ORK};
    }

    static {
        kwb = SFCityConverter$CityRace.dxn();
    }
}

