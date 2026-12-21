// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

public final class SFTriggerVolumeAction$Types
extends Enum {
    public static final /* enum */ SFTriggerVolumeAction$Types SPECIAL_EFFECT = new SFTriggerVolumeAction$Types("SPECIAL_EFFECT", 0);
    public static final /* enum */ SFTriggerVolumeAction$Types COMPLETE_QUEST_STEP = new SFTriggerVolumeAction$Types("COMPLETE_QUEST_STEP", 1);
    public static final /* enum */ SFTriggerVolumeAction$Types SPAWN_MONSTERS = new SFTriggerVolumeAction$Types("SPAWN_MONSTERS", 2);
    public static final /* enum */ SFTriggerVolumeAction$Types NOTIFY = new SFTriggerVolumeAction$Types("NOTIFY", 3);
    public static final /* enum */ SFTriggerVolumeAction$Types BALLISTIC_LAUNCH = new SFTriggerVolumeAction$Types("BALLISTIC_LAUNCH", 4);
    public static final /* enum */ SFTriggerVolumeAction$Types DISSIPATE_BEACON = new SFTriggerVolumeAction$Types("DISSIPATE_BEACON", 5);
    public static final /* enum */ SFTriggerVolumeAction$Types MOVE_OBJECT = new SFTriggerVolumeAction$Types("MOVE_OBJECT", 6);
    private static final /* synthetic */ SFTriggerVolumeAction$Types[] cqky;

    public static SFTriggerVolumeAction$Types[] values() {
        return (SFTriggerVolumeAction$Types[])cqky.clone();
    }

    public static SFTriggerVolumeAction$Types valueOf(String string) {
        return Enum.valueOf(SFTriggerVolumeAction$Types.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTriggerVolumeAction$Types() {
        void var2_-1;
        void var1_-1;
    }

    public static SFTriggerVolumeAction$Types fromString(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        for (SFTriggerVolumeAction$Types sFTriggerVolumeAction$Types : (SFTriggerVolumeAction$Types[])SFTriggerVolumeAction$Types.class.getEnumConstants()) {
            if (!sFTriggerVolumeAction$Types.name().equalsIgnoreCase(string2)) continue;
            return sFTriggerVolumeAction$Types;
        }
        return null;
    }

    private static /* synthetic */ SFTriggerVolumeAction$Types[] xqk() {
        return new SFTriggerVolumeAction$Types[]{SPECIAL_EFFECT, COMPLETE_QUEST_STEP, SPAWN_MONSTERS, NOTIFY, BALLISTIC_LAUNCH, DISSIPATE_BEACON, MOVE_OBJECT};
    }

    static {
        cqky = SFTriggerVolumeAction$Types.xqk();
    }
}

