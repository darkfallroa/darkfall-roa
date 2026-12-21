// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$SkillConsumeTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$SkillConsumeTypes ATTRIBUTE_VALUE = new SFSkillConstants$SkillConsumeTypes("ATTRIBUTE_VALUE", 0);
    public static final /* enum */ SFSkillConstants$SkillConsumeTypes RESOURCE_QUANTITY = new SFSkillConstants$SkillConsumeTypes("RESOURCE_QUANTITY", 1);
    private static final /* synthetic */ SFSkillConstants$SkillConsumeTypes[] wrg;

    public static SFSkillConstants$SkillConsumeTypes[] values() {
        return (SFSkillConstants$SkillConsumeTypes[])wrg.clone();
    }

    public static SFSkillConstants$SkillConsumeTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$SkillConsumeTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$SkillConsumeTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSkillConstants$SkillConsumeTypes[] ipt() {
        return new SFSkillConstants$SkillConsumeTypes[]{ATTRIBUTE_VALUE, RESOURCE_QUANTITY};
    }

    static {
        wrg = SFSkillConstants$SkillConsumeTypes.ipt();
    }
}

