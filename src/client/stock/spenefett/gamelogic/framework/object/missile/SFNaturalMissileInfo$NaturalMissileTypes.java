// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.missile;

public final class SFNaturalMissileInfo$NaturalMissileTypes
extends Enum {
    public static final /* enum */ SFNaturalMissileInfo$NaturalMissileTypes AREA_MODIFICATION_DURATION = new SFNaturalMissileInfo$NaturalMissileTypes("AREA_MODIFICATION_DURATION", 0);
    public static final /* enum */ SFNaturalMissileInfo$NaturalMissileTypes AREA_MODIFICATION_INSTANT = new SFNaturalMissileInfo$NaturalMissileTypes("AREA_MODIFICATION_INSTANT", 1);
    public static final /* enum */ SFNaturalMissileInfo$NaturalMissileTypes MODIFICATION_DURATION = new SFNaturalMissileInfo$NaturalMissileTypes("MODIFICATION_DURATION", 2);
    public static final /* enum */ SFNaturalMissileInfo$NaturalMissileTypes MODIFICATION_INSTANT = new SFNaturalMissileInfo$NaturalMissileTypes("MODIFICATION_INSTANT", 3);
    private static final /* synthetic */ SFNaturalMissileInfo$NaturalMissileTypes[] pww;

    public static SFNaturalMissileInfo$NaturalMissileTypes[] values() {
        return (SFNaturalMissileInfo$NaturalMissileTypes[])pww.clone();
    }

    public static SFNaturalMissileInfo$NaturalMissileTypes valueOf(String string) {
        return Enum.valueOf(SFNaturalMissileInfo$NaturalMissileTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFNaturalMissileInfo$NaturalMissileTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFNaturalMissileInfo$NaturalMissileTypes getNaturalMissileTypes(String string) {
        if (string == null) {
            nhv.aav(5, "NaturalMissileTypes", "getNaturalMissileTypes() NaturalMissileName is null.");
            return null;
        }
        SFNaturalMissileInfo$NaturalMissileTypes[] sFNaturalMissileInfo$NaturalMissileTypesArray = SFNaturalMissileInfo$NaturalMissileTypes.values();
        int n = sFNaturalMissileInfo$NaturalMissileTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFNaturalMissileInfo$NaturalMissileTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFNaturalMissileInfo$NaturalMissileTypesArray[i];
        }
        nhv.aav(5, "NaturalMissileTypes", "getNaturalMissileTypes() NaturalMissileName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFNaturalMissileInfo$NaturalMissileTypes[] gih() {
        return new SFNaturalMissileInfo$NaturalMissileTypes[]{AREA_MODIFICATION_DURATION, AREA_MODIFICATION_INSTANT, MODIFICATION_DURATION, MODIFICATION_INSTANT};
    }

    static {
        pww = SFNaturalMissileInfo$NaturalMissileTypes.gih();
    }
}

