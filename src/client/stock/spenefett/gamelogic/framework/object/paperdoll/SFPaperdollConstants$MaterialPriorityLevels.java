// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public final class SFPaperdollConstants$MaterialPriorityLevels
extends Enum {
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels HEAD_NAKED = new SFPaperdollConstants$MaterialPriorityLevels("HEAD_NAKED", 0, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels HEAD_FEATURE_UNDER_HELMET = new SFPaperdollConstants$MaterialPriorityLevels("HEAD_FEATURE_UNDER_HELMET", 1, SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_UNDER_HELMET);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels HEAD_FEATURE_WITH_HALF_HELMET = new SFPaperdollConstants$MaterialPriorityLevels("HEAD_FEATURE_WITH_HALF_HELMET", 2, SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_WITH_HALF_HELMET);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels HEAD_HALF_HELMET = new SFPaperdollConstants$MaterialPriorityLevels("HEAD_HALF_HELMET", 3, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels HEAD_FULL_HELMET = new SFPaperdollConstants$MaterialPriorityLevels("HEAD_FULL_HELMET", 4, SFPaperdollConstants$PriorityLevels.LARGE_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels TORSO_NAKED = new SFPaperdollConstants$MaterialPriorityLevels("TORSO_NAKED", 5, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels TORSO_CLOTHING = new SFPaperdollConstants$MaterialPriorityLevels("TORSO_CLOTHING", 6, SFPaperdollConstants$PriorityLevels.CLOTHING);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels TORSO_SMALL_ARMOR = new SFPaperdollConstants$MaterialPriorityLevels("TORSO_SMALL_ARMOR", 7, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels TORSO_LARGE_ARMOR = new SFPaperdollConstants$MaterialPriorityLevels("TORSO_LARGE_ARMOR", 8, SFPaperdollConstants$PriorityLevels.LARGE_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels TORSO_ROBE = new SFPaperdollConstants$MaterialPriorityLevels("TORSO_ROBE", 9, SFPaperdollConstants$PriorityLevels.ROBE);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels ARMS_NAKED = new SFPaperdollConstants$MaterialPriorityLevels("ARMS_NAKED", 10, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels ARMS_CLOTHING = new SFPaperdollConstants$MaterialPriorityLevels("ARMS_CLOTHING", 11, SFPaperdollConstants$PriorityLevels.CLOTHING);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels ARMS_SMALL_ARMOR = new SFPaperdollConstants$MaterialPriorityLevels("ARMS_SMALL_ARMOR", 12, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels ARMS_ROBE = new SFPaperdollConstants$MaterialPriorityLevels("ARMS_ROBE", 13, SFPaperdollConstants$PriorityLevels.ROBE);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels LEGS_NAKED = new SFPaperdollConstants$MaterialPriorityLevels("LEGS_NAKED", 14, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels LEGS_CLOTHING = new SFPaperdollConstants$MaterialPriorityLevels("LEGS_CLOTHING", 15, SFPaperdollConstants$PriorityLevels.CLOTHING);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels LEGS_SMALL_ARMOR = new SFPaperdollConstants$MaterialPriorityLevels("LEGS_SMALL_ARMOR", 16, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$MaterialPriorityLevels LEGS_ROBE = new SFPaperdollConstants$MaterialPriorityLevels("LEGS_ROBE", 17, SFPaperdollConstants$PriorityLevels.ROBE);
    private final SFPaperdollConstants$PriorityLevels qpo;
    private static final /* synthetic */ SFPaperdollConstants$MaterialPriorityLevels[] qpp;

    public static SFPaperdollConstants$MaterialPriorityLevels[] values() {
        return (SFPaperdollConstants$MaterialPriorityLevels[])qpp.clone();
    }

    public static SFPaperdollConstants$MaterialPriorityLevels valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$MaterialPriorityLevels.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$MaterialPriorityLevels() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.qpo = var3_1;
    }

    public static SFPaperdollConstants$MaterialPriorityLevels getMaterialPriorityLevel(String string) {
        if (string == null) {
            nhv.aav(5, "MaterialPriorityLevels", "getMaterialPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$MaterialPriorityLevels[] sFPaperdollConstants$MaterialPriorityLevelsArray = SFPaperdollConstants$MaterialPriorityLevels.values();
        int n = sFPaperdollConstants$MaterialPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$MaterialPriorityLevelsArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$MaterialPriorityLevelsArray[i];
        }
        nhv.aav(5, "MaterialPriorityLevels", "getMaterialPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$MaterialPriorityLevels[] sFPaperdollConstants$MaterialPriorityLevelsArray = SFPaperdollConstants$MaterialPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$MaterialPriorityLevelsArray.length];
        int n = sFPaperdollConstants$MaterialPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFPaperdollConstants$MaterialPriorityLevelsArray[i].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.qpo.getValue();
    }

    private static /* synthetic */ SFPaperdollConstants$MaterialPriorityLevels[] gsb() {
        return new SFPaperdollConstants$MaterialPriorityLevels[]{HEAD_NAKED, HEAD_FEATURE_UNDER_HELMET, HEAD_FEATURE_WITH_HALF_HELMET, HEAD_HALF_HELMET, HEAD_FULL_HELMET, TORSO_NAKED, TORSO_CLOTHING, TORSO_SMALL_ARMOR, TORSO_LARGE_ARMOR, TORSO_ROBE, ARMS_NAKED, ARMS_CLOTHING, ARMS_SMALL_ARMOR, ARMS_ROBE, LEGS_NAKED, LEGS_CLOTHING, LEGS_SMALL_ARMOR, LEGS_ROBE};
    }

    static {
        qpp = SFPaperdollConstants$MaterialPriorityLevels.gsb();
    }
}

