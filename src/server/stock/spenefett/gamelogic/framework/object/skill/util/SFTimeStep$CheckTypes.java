// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public enum SFTimeStep$CheckTypes {
    NI_NI,
    NI_I,
    I_NI,
    I_I;


    public static SFTimeStep$CheckTypes getCheckType(String string) {
        if (string == null) {
            return null;
        }
        SFTimeStep$CheckTypes[] sFTimeStep$CheckTypesArray = SFTimeStep$CheckTypes.values();
        for (int i2 = 0; i2 < sFTimeStep$CheckTypesArray.length; ++i2) {
            if (!sFTimeStep$CheckTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFTimeStep$CheckTypesArray[i2];
        }
        return null;
    }
}

