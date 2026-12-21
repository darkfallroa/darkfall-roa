// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public enum SFPaperdollConstants$SubsetMeshPriorityLevels {
    HEAD_BODY(SFPaperdollConstants$PriorityLevels.NAKED),
    HEAD_FULL_HELMET(SFPaperdollConstants$PriorityLevels.LARGE_ARMOR),
    TORSO_BODY(SFPaperdollConstants$PriorityLevels.NAKED),
    TORSO_LARGE_ARMOR(SFPaperdollConstants$PriorityLevels.LARGE_ARMOR),
    TORSO_ROBE(SFPaperdollConstants$PriorityLevels.ROBE),
    ARMS_BODY(SFPaperdollConstants$PriorityLevels.NAKED),
    LEGS_BODY(SFPaperdollConstants$PriorityLevels.NAKED),
    LEGS_ROBE(SFPaperdollConstants$PriorityLevels.ROBE);

    private final SFPaperdollConstants$PriorityLevels dzh;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$SubsetMeshPriorityLevels() {
        void var3_1;
        this.dzh = var3_1;
    }

    public static SFPaperdollConstants$SubsetMeshPriorityLevels getSubsetMeshPriorityLevel(String string) {
        if (string == null) {
            dkh.c(5, "SubsetMeshPriorityLevels", "getSubsetMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$SubsetMeshPriorityLevels[] sFPaperdollConstants$SubsetMeshPriorityLevelsArray = SFPaperdollConstants$SubsetMeshPriorityLevels.values();
        int n2 = sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i2];
        }
        dkh.c(5, "SubsetMeshPriorityLevels", "getSubsetMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$SubsetMeshPriorityLevels[] sFPaperdollConstants$SubsetMeshPriorityLevelsArray = SFPaperdollConstants$SubsetMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length];
        int n2 = sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i2].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.dzh.getValue();
    }
}

