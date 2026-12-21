// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public enum SFPaperdollConstants$AttachedMeshPriorityLevels {
    HEAD_FEATURE_UNDER_HELMET(SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_UNDER_HELMET),
    HEAD_HALF_HELMET(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    HEAD_ROBE_HOOD(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    TORSO_ARMOR_GEAR(SFPaperdollConstants$PriorityLevels.LARGE_ARMOR),
    ARMS_ARMOR_GEAR(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    ARMS_ROBE_GEAR(SFPaperdollConstants$PriorityLevels.ROBE),
    LEGS_ARMOR_GEAR(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);

    private final SFPaperdollConstants$PriorityLevels dzh;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$AttachedMeshPriorityLevels() {
        void var3_1;
        this.dzh = var3_1;
    }

    public static SFPaperdollConstants$AttachedMeshPriorityLevels getAttachedMeshPriorityLevel(String string) {
        if (string == null) {
            dkh.c(5, "AttachedMeshPriorityLevels", "getAttachedMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels[] sFPaperdollConstants$AttachedMeshPriorityLevelsArray = SFPaperdollConstants$AttachedMeshPriorityLevels.values();
        int n2 = sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i2];
        }
        dkh.c(5, "AttachedMeshPriorityLevels", "getAttachedMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$AttachedMeshPriorityLevels[] sFPaperdollConstants$AttachedMeshPriorityLevelsArray = SFPaperdollConstants$AttachedMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length];
        int n2 = sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i2].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.dzh.getValue();
    }
}

