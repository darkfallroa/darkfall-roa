// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$PriorityLevels;

public final class SFPaperdollConstants$DummyMeshPriorityLevels
extends Enum {
    public static final /* enum */ SFPaperdollConstants$DummyMeshPriorityLevels VISUAL_FEATURE = new SFPaperdollConstants$DummyMeshPriorityLevels("VISUAL_FEATURE", 0, SFPaperdollConstants$PriorityLevels.NAKED);
    private final SFPaperdollConstants$PriorityLevels qpf;
    private static final /* synthetic */ SFPaperdollConstants$DummyMeshPriorityLevels[] qpg;

    public static SFPaperdollConstants$DummyMeshPriorityLevels[] values() {
        return (SFPaperdollConstants$DummyMeshPriorityLevels[])qpg.clone();
    }

    public static SFPaperdollConstants$DummyMeshPriorityLevels valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$DummyMeshPriorityLevels.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$DummyMeshPriorityLevels() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.qpf = var3_1;
    }

    public static SFPaperdollConstants$DummyMeshPriorityLevels getDummyMeshPriorityLevel(String string) {
        if (string == null) {
            nhv.aav(5, "DummyMeshPriorityLevels", "getDummyMeshPriorityLevel() PriorityLevelName is null.");
            return null;
        }
        SFPaperdollConstants$DummyMeshPriorityLevels[] sFPaperdollConstants$DummyMeshPriorityLevelsArray = SFPaperdollConstants$DummyMeshPriorityLevels.values();
        int n = sFPaperdollConstants$DummyMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$DummyMeshPriorityLevelsArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$DummyMeshPriorityLevelsArray[i];
        }
        nhv.aav(5, "DummyMeshPriorityLevels", "getDummyMeshPriorityLevel() PriorityLevelName '" + string + "' is invalid.");
        return null;
    }

    public static String[] getPriorityLevelNames() {
        SFPaperdollConstants$DummyMeshPriorityLevels[] sFPaperdollConstants$DummyMeshPriorityLevelsArray = SFPaperdollConstants$DummyMeshPriorityLevels.values();
        String[] stringArray = new String[sFPaperdollConstants$DummyMeshPriorityLevelsArray.length];
        int n = sFPaperdollConstants$DummyMeshPriorityLevelsArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFPaperdollConstants$DummyMeshPriorityLevelsArray[i].name();
        }
        return stringArray;
    }

    public int getValue() {
        return this.qpf.getValue();
    }

    private static /* synthetic */ SFPaperdollConstants$DummyMeshPriorityLevels[] grz() {
        return new SFPaperdollConstants$DummyMeshPriorityLevels[]{VISUAL_FEATURE};
    }

    static {
        qpg = SFPaperdollConstants$DummyMeshPriorityLevels.grz();
    }
}

