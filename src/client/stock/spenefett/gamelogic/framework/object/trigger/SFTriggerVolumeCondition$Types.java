// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

public final class SFTriggerVolumeCondition$Types
extends Enum {
    public static final /* enum */ SFTriggerVolumeCondition$Types HAS_ACTIVE_QUEST = new SFTriggerVolumeCondition$Types("HAS_ACTIVE_QUEST", 0);
    public static final /* enum */ SFTriggerVolumeCondition$Types HAS_SOLVED_QUEST = new SFTriggerVolumeCondition$Types("HAS_SOLVED_QUEST", 1);
    public static final /* enum */ SFTriggerVolumeCondition$Types LACKS_SOLVED_QUEST = new SFTriggerVolumeCondition$Types("LACKS_SOLVED_QUEST", 2);
    public static final /* enum */ SFTriggerVolumeCondition$Types HAS_ITEM = new SFTriggerVolumeCondition$Types("HAS_ITEM", 3);
    private static final /* synthetic */ SFTriggerVolumeCondition$Types[] cqlb;

    public static SFTriggerVolumeCondition$Types[] values() {
        return (SFTriggerVolumeCondition$Types[])cqlb.clone();
    }

    public static SFTriggerVolumeCondition$Types valueOf(String string) {
        return Enum.valueOf(SFTriggerVolumeCondition$Types.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTriggerVolumeCondition$Types() {
        void var2_-1;
        void var1_-1;
    }

    public static SFTriggerVolumeCondition$Types fromString(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        for (SFTriggerVolumeCondition$Types sFTriggerVolumeCondition$Types : (SFTriggerVolumeCondition$Types[])SFTriggerVolumeCondition$Types.class.getEnumConstants()) {
            if (!sFTriggerVolumeCondition$Types.name().equalsIgnoreCase(string2)) continue;
            return sFTriggerVolumeCondition$Types;
        }
        return null;
    }

    private static /* synthetic */ SFTriggerVolumeCondition$Types[] xql() {
        return new SFTriggerVolumeCondition$Types[]{HAS_ACTIVE_QUEST, HAS_SOLVED_QUEST, LACKS_SOLVED_QUEST, HAS_ITEM};
    }

    static {
        cqlb = SFTriggerVolumeCondition$Types.xql();
    }
}

