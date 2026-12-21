// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public final class SFPaperdollConstants$AttachedMeshPriorityLevels
extends Enum {
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels HEAD_FEATURE_UNDER_HELMET = new SFPaperdollConstants$AttachedMeshPriorityLevels("HEAD_FEATURE_UNDER_HELMET", 0, SFPaperdollConstants$PriorityLevels.VISUAL_FEATURE_UNDER_HELMET);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels HEAD_HALF_HELMET = new SFPaperdollConstants$AttachedMeshPriorityLevels("HEAD_HALF_HELMET", 1, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels HEAD_ROBE_HOOD = new SFPaperdollConstants$AttachedMeshPriorityLevels("HEAD_ROBE_HOOD", 2, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels TORSO_ARMOR_GEAR = new SFPaperdollConstants$AttachedMeshPriorityLevels("TORSO_ARMOR_GEAR", 3, SFPaperdollConstants$PriorityLevels.LARGE_ARMOR);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels ARMS_ARMOR_GEAR = new SFPaperdollConstants$AttachedMeshPriorityLevels("ARMS_ARMOR_GEAR", 4, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels ARMS_ROBE_GEAR = new SFPaperdollConstants$AttachedMeshPriorityLevels("ARMS_ROBE_GEAR", 5, SFPaperdollConstants$PriorityLevels.ROBE);
    public static final /* enum */ SFPaperdollConstants$AttachedMeshPriorityLevels LEGS_ARMOR_GEAR = new SFPaperdollConstants$AttachedMeshPriorityLevels("LEGS_ARMOR_GEAR", 6, SFPaperdollConstants$PriorityLevels.SMALL_ARMOR);
    private final SFPaperdollConstants$PriorityLevels qpd;
    private static final /* synthetic */ SFPaperdollConstants$AttachedMeshPriorityLevels[] qpe;

    public static SFPaperdollConstants$AttachedMeshPriorityLevels[] values() {
        return (SFPaperdollConstants$AttachedMeshPriorityLevels[])qpe.clone();
    }

    public static SFPaperdollConstants$AttachedMeshPriorityLevels valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$AttachedMeshPriorityLevels.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$AttachedMeshPriorityLevels() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.qpd = var3_1;
    }

    public static SFPaperdollConstants$AttachedMeshPriorityLevels getAttachedMeshPriorityLevel(String string) {
        if (string == null) {
            nhv.aav(5, "AttachedMeshPriorityLevels", "getAttachedMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels[] sFPaperdollConstants$AttachedMeshPriorityLevelsArray = SFPaperdollConstants$AttachedMeshPriorityLevels.values();
        int n = sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i];
        }
        nhv.aav(5, "AttachedMeshPriorityLevels", "getAttachedMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$AttachedMeshPriorityLevels[] sFPaperdollConstants$AttachedMeshPriorityLevelsArray = SFPaperdollConstants$AttachedMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length];
        int n = sFPaperdollConstants$AttachedMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFPaperdollConstants$AttachedMeshPriorityLevelsArray[i].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.qpd.getValue();
    }

    private static /* synthetic */ SFPaperdollConstants$AttachedMeshPriorityLevels[] gry() {
        return new SFPaperdollConstants$AttachedMeshPriorityLevels[]{HEAD_FEATURE_UNDER_HELMET, HEAD_HALF_HELMET, HEAD_ROBE_HOOD, TORSO_ARMOR_GEAR, ARMS_ARMOR_GEAR, ARMS_ROBE_GEAR, LEGS_ARMOR_GEAR};
    }

    static {
        qpe = SFPaperdollConstants$AttachedMeshPriorityLevels.gry();
    }
}

