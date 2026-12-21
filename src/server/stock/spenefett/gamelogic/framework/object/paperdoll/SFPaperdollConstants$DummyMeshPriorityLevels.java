// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public enum SFPaperdollConstants$DummyMeshPriorityLevels {
    VISUAL_FEATURE(SFPaperdollConstants$PriorityLevels.NAKED);

    private final SFPaperdollConstants$PriorityLevels dzh;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$DummyMeshPriorityLevels() {
        void var3_1;
        this.dzh = var3_1;
    }

    public static SFPaperdollConstants$DummyMeshPriorityLevels getDummyMeshPriorityLevel(String string) {
        if (string == null) {
            dkh.c(5, "DummyMeshPriorityLevels", "getDummyMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$DummyMeshPriorityLevels[] sFPaperdollConstants$DummyMeshPriorityLevelsArray = SFPaperdollConstants$DummyMeshPriorityLevels.values();
        int n2 = sFPaperdollConstants$DummyMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$DummyMeshPriorityLevelsArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$DummyMeshPriorityLevelsArray[i2];
        }
        dkh.c(5, "DummyMeshPriorityLevels", "getDummyMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$DummyMeshPriorityLevels[] sFPaperdollConstants$DummyMeshPriorityLevelsArray = SFPaperdollConstants$DummyMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$DummyMeshPriorityLevelsArray.length];
        int n2 = sFPaperdollConstants$DummyMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFPaperdollConstants$DummyMeshPriorityLevelsArray[i2].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.dzh.getValue();
    }
}

