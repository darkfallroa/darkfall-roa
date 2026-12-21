// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public enum SFCommandConstants$SpecialEffectCommandTypes {
    START_MAIN_SPECIAL_EFFECT,
    START_SPECIAL_EFFECT;


    public static SFCommandConstants$SpecialEffectCommandTypes getSpecialEffectCommandType(int n2) {
        SFCommandConstants$SpecialEffectCommandTypes[] sFCommandConstants$SpecialEffectCommandTypesArray = SFCommandConstants$SpecialEffectCommandTypes.values();
        if (n2 < 0 || n2 >= sFCommandConstants$SpecialEffectCommandTypesArray.length) {
            return null;
        }
        return sFCommandConstants$SpecialEffectCommandTypesArray[n2];
    }

    public static SFCommandConstants$SpecialEffectCommandTypes getSpecialEffectCommandType(String string) {
        if (string == null) {
            return null;
        }
        SFCommandConstants$SpecialEffectCommandTypes[] sFCommandConstants$SpecialEffectCommandTypesArray = SFCommandConstants$SpecialEffectCommandTypes.values();
        int n2 = sFCommandConstants$SpecialEffectCommandTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFCommandConstants$SpecialEffectCommandTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFCommandConstants$SpecialEffectCommandTypesArray[i2];
        }
        return null;
    }
}

