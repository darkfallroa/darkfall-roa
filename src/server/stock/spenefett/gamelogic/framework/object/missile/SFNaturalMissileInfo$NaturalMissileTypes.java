// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.missile;

public enum SFNaturalMissileInfo$NaturalMissileTypes {
    AREA_MODIFICATION_DURATION,
    AREA_MODIFICATION_INSTANT,
    MODIFICATION_DURATION,
    MODIFICATION_INSTANT;


    public static SFNaturalMissileInfo$NaturalMissileTypes getNaturalMissileTypes(String string) {
        if (string == null) {
            dkh.c(5, "NaturalMissileTypes", "getNaturalMissileTypes() NaturalMissileName is null.");
            return null;
        }
        SFNaturalMissileInfo$NaturalMissileTypes[] sFNaturalMissileInfo$NaturalMissileTypesArray = SFNaturalMissileInfo$NaturalMissileTypes.values();
        int n2 = sFNaturalMissileInfo$NaturalMissileTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFNaturalMissileInfo$NaturalMissileTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFNaturalMissileInfo$NaturalMissileTypesArray[i2];
        }
        dkh.c(5, "NaturalMissileTypes", "getNaturalMissileTypes() NaturalMissileName '" + string + "' is invalid.");
        return null;
    }
}

