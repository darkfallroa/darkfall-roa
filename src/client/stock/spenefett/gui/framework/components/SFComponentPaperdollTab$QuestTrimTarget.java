// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentPaperdollTab$QuestTrimTarget
extends Enum {
    public static final /* enum */ SFComponentPaperdollTab$QuestTrimTarget MOUNT = new SFComponentPaperdollTab$QuestTrimTarget("MOUNT", 0);
    public static final /* enum */ SFComponentPaperdollTab$QuestTrimTarget WEAPON_BAR = new SFComponentPaperdollTab$QuestTrimTarget("WEAPON_BAR", 1);
    public static final /* enum */ SFComponentPaperdollTab$QuestTrimTarget LOOT_BAG = new SFComponentPaperdollTab$QuestTrimTarget("LOOT_BAG", 2);
    public static final /* enum */ SFComponentPaperdollTab$QuestTrimTarget TALISMAN = new SFComponentPaperdollTab$QuestTrimTarget("TALISMAN", 3);
    private static final /* synthetic */ SFComponentPaperdollTab$QuestTrimTarget[] cwzq;

    public static SFComponentPaperdollTab$QuestTrimTarget[] values() {
        return (SFComponentPaperdollTab$QuestTrimTarget[])cwzq.clone();
    }

    public static SFComponentPaperdollTab$QuestTrimTarget valueOf(String string) {
        return Enum.valueOf(SFComponentPaperdollTab$QuestTrimTarget.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentPaperdollTab$QuestTrimTarget() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentPaperdollTab$QuestTrimTarget[] yql() {
        return new SFComponentPaperdollTab$QuestTrimTarget[]{MOUNT, WEAPON_BAR, LOOT_BAG, TALISMAN};
    }

    static {
        cwzq = SFComponentPaperdollTab$QuestTrimTarget.yql();
    }
}

