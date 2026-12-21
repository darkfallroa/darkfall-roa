// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public enum SFCityConverter$CityRace {
    UNKNOWN("Select.."),
    ALFAR("alfar"),
    DWARF("dwarf"),
    HUMAN("human"),
    MAHIRIM("mahirim"),
    MIRDAIN("mirdain"),
    ORK("ork");

    private String Name;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityConverter$CityRace() {
        void var3_1;
        this.Name = var3_1;
    }

    public String toString() {
        return this.Name;
    }
}

