// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public enum SFPaperdollConstants$MaterialPriorityLevels {
    HEAD_NAKED(SFPaperdollConstants$PriorityLevels.NAKED),
    HEAD_FEATURE_UNDER_HELMET(SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_UNDER_HELMET),
    HEAD_FEATURE_WITH_HALF_HELMET(SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_WITH_HALF_HELMET),
    HEAD_HALF_HELMET(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    HEAD_FULL_HELMET(SFPaperdollConstants$PriorityLevels.LARGE_ARMOR),
    TORSO_NAKED(SFPaperdollConstants$PriorityLevels.NAKED),
    TORSO_CLOTHING(SFPaperdollConstants$PriorityLevels.CLOTHING),
    TORSO_SMALL_ARMOR(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    TORSO_LARGE_ARMOR(SFPaperdollConstants$PriorityLevels.LARGE_ARMOR),
    TORSO_ROBE(SFPaperdollConstants$PriorityLevels.ROBE),
    ARMS_NAKED(SFPaperdollConstants$PriorityLevels.NAKED),
    ARMS_CLOTHING(SFPaperdollConstants$PriorityLevels.CLOTHING),
    ARMS_SMALL_ARMOR(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    ARMS_ROBE(SFPaperdollConstants$PriorityLevels.ROBE),
    LEGS_NAKED(SFPaperdollConstants$PriorityLevels.NAKED),
    LEGS_CLOTHING(SFPaperdollConstants$PriorityLevels.CLOTHING),
    LEGS_SMALL_ARMOR(SFPaperdollConstants$PriorityLevels.SMALL_ARMOR),
    LEGS_ROBE(SFPaperdollConstants$PriorityLevels.ROBE);

    private final SFPaperdollConstants$PriorityLevels dzh;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$MaterialPriorityLevels() {
        void var3_1;
        this.dzh = var3_1;
    }

    public static SFPaperdollConstants$MaterialPriorityLevels getMaterialPriorityLevel(String string) {
        if (string == null) {
            dkh.c(5, "MaterialPriorityLevels", "getMaterialPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$MaterialPriorityLevels[] sFPaperdollConstants$MaterialPriorityLevelsArray = SFPaperdollConstants$MaterialPriorityLevels.values();
        int n2 = sFPaperdollConstants$MaterialPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$MaterialPriorityLevelsArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$MaterialPriorityLevelsArray[i2];
        }
        dkh.c(5, "MaterialPriorityLevels", "getMaterialPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$MaterialPriorityLevels[] sFPaperdollConstants$MaterialPriorityLevelsArray = SFPaperdollConstants$MaterialPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$MaterialPriorityLevelsArray.length];
        int n2 = sFPaperdollConstants$MaterialPriorityLevelsArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFPaperdollConstants$MaterialPriorityLevelsArray[i2].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.dzh.getValue();
    }
}

