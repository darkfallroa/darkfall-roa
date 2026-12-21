// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public final class SFCommandConstants$SpecialEffectCommandTypes
extends Enum {
    public static final /* enum */ SFCommandConstants$SpecialEffectCommandTypes START_MAIN_SPECIAL_EFFECT = new SFCommandConstants$SpecialEffectCommandTypes("START_MAIN_SPECIAL_EFFECT", 0);
    public static final /* enum */ SFCommandConstants$SpecialEffectCommandTypes START_SPECIAL_EFFECT = new SFCommandConstants$SpecialEffectCommandTypes("START_SPECIAL_EFFECT", 1);
    private static final /* synthetic */ SFCommandConstants$SpecialEffectCommandTypes[] ozm;

    public static SFCommandConstants$SpecialEffectCommandTypes[] values() {
        return (SFCommandConstants$SpecialEffectCommandTypes[])ozm.clone();
    }

    public static SFCommandConstants$SpecialEffectCommandTypes valueOf(String string) {
        return Enum.valueOf(SFCommandConstants$SpecialEffectCommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCommandConstants$SpecialEffectCommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFCommandConstants$SpecialEffectCommandTypes getSpecialEffectCommandType(int n) {
        SFCommandConstants$SpecialEffectCommandTypes[] sFCommandConstants$SpecialEffectCommandTypesArray = SFCommandConstants$SpecialEffectCommandTypes.values();
        if (n < 0 || n >= sFCommandConstants$SpecialEffectCommandTypesArray.length) {
            return null;
        }
        return sFCommandConstants$SpecialEffectCommandTypesArray[n];
    }

    public static SFCommandConstants$SpecialEffectCommandTypes getSpecialEffectCommandType(String string) {
        if (string == null) {
            return null;
        }
        SFCommandConstants$SpecialEffectCommandTypes[] sFCommandConstants$SpecialEffectCommandTypesArray = SFCommandConstants$SpecialEffectCommandTypes.values();
        int n = sFCommandConstants$SpecialEffectCommandTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFCommandConstants$SpecialEffectCommandTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFCommandConstants$SpecialEffectCommandTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFCommandConstants$SpecialEffectCommandTypes[] fvs() {
        return new SFCommandConstants$SpecialEffectCommandTypes[]{START_MAIN_SPECIAL_EFFECT, START_SPECIAL_EFFECT};
    }

    static {
        ozm = SFCommandConstants$SpecialEffectCommandTypes.fvs();
    }
}

