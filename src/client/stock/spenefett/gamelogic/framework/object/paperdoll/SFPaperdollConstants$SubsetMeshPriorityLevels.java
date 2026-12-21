// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public final class SFPaperdollConstants$SubsetMeshPriorityLevels
extends Enum {
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels HEAD_BODY = new SFPaperdollConstants$SubsetMeshPriorityLevels("HEAD_BODY", 0, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels HEAD_FULL_HELMET = new SFPaperdollConstants$SubsetMeshPriorityLevels("HEAD_FULL_HELMET", 1, SFPaperdollConstants$PriorityLevels.LARGE_ARMOR);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels TORSO_BODY = new SFPaperdollConstants$SubsetMeshPriorityLevels("TORSO_BODY", 2, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels TORSO_LARGE_ARMOR = new SFPaperdollConstants$SubsetMeshPriorityLevels("TORSO_LARGE_ARMOR", 3, SFPaperdollConstants$PriorityLevels.LARGE_ARMOR);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels TORSO_ROBE = new SFPaperdollConstants$SubsetMeshPriorityLevels("TORSO_ROBE", 4, SFPaperdollConstants$PriorityLevels.ROBE);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels ARMS_BODY = new SFPaperdollConstants$SubsetMeshPriorityLevels("ARMS_BODY", 5, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels LEGS_BODY = new SFPaperdollConstants$SubsetMeshPriorityLevels("LEGS_BODY", 6, SFPaperdollConstants$PriorityLevels.NAKED);
    public static final /* enum */ SFPaperdollConstants$SubsetMeshPriorityLevels LEGS_ROBE = new SFPaperdollConstants$SubsetMeshPriorityLevels("LEGS_ROBE", 7, SFPaperdollConstants$PriorityLevels.ROBE);
    private final SFPaperdollConstants$PriorityLevels qpt;
    private static final /* synthetic */ SFPaperdollConstants$SubsetMeshPriorityLevels[] qpu;

    public static SFPaperdollConstants$SubsetMeshPriorityLevels[] values() {
        return (SFPaperdollConstants$SubsetMeshPriorityLevels[])qpu.clone();
    }

    public static SFPaperdollConstants$SubsetMeshPriorityLevels valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$SubsetMeshPriorityLevels.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$SubsetMeshPriorityLevels() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.qpt = var3_1;
    }

    public static SFPaperdollConstants$SubsetMeshPriorityLevels getSubsetMeshPriorityLevel(String string) {
        if (string == null) {
            nhv.aav(5, "SubsetMeshPriorityLevels", "getSubsetMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$SubsetMeshPriorityLevels[] sFPaperdollConstants$SubsetMeshPriorityLevelsArray = SFPaperdollConstants$SubsetMeshPriorityLevels.values();
        int n = sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i];
        }
        nhv.aav(5, "SubsetMeshPriorityLevels", "getSubsetMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$SubsetMeshPriorityLevels[] sFPaperdollConstants$SubsetMeshPriorityLevelsArray = SFPaperdollConstants$SubsetMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length];
        int n = sFPaperdollConstants$SubsetMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFPaperdollConstants$SubsetMeshPriorityLevelsArray[i].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.qpt.getValue();
    }

    private static /* synthetic */ SFPaperdollConstants$SubsetMeshPriorityLevels[] gse() {
        return new SFPaperdollConstants$SubsetMeshPriorityLevels[]{HEAD_BODY, HEAD_FULL_HELMET, TORSO_BODY, TORSO_LARGE_ARMOR, TORSO_ROBE, ARMS_BODY, LEGS_BODY, LEGS_ROBE};
    }

    static {
        qpu = SFPaperdollConstants$SubsetMeshPriorityLevels.gse();
    }
}

