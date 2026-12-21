// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$SynchronizedObjectTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$SynchronizedObjectTypes SYNCHRONIZED_ANIMATION_DYNAMIC = new SFSkillConstants$SynchronizedObjectTypes("SYNCHRONIZED_ANIMATION_DYNAMIC", 0);
    public static final /* enum */ SFSkillConstants$SynchronizedObjectTypes SYNCHRONIZED_ANIMATION_SIMPLE = new SFSkillConstants$SynchronizedObjectTypes("SYNCHRONIZED_ANIMATION_SIMPLE", 1);
    public static final /* enum */ SFSkillConstants$SynchronizedObjectTypes SYNCHRONIZED_SPECIALEFFECT = new SFSkillConstants$SynchronizedObjectTypes("SYNCHRONIZED_SPECIALEFFECT", 2);
    public static final /* enum */ SFSkillConstants$SynchronizedObjectTypes SYNCHRONIZED_STATECHANGE = new SFSkillConstants$SynchronizedObjectTypes("SYNCHRONIZED_STATECHANGE", 3);
    private static final /* synthetic */ SFSkillConstants$SynchronizedObjectTypes[] wrj;

    public static SFSkillConstants$SynchronizedObjectTypes[] values() {
        return (SFSkillConstants$SynchronizedObjectTypes[])wrj.clone();
    }

    public static SFSkillConstants$SynchronizedObjectTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$SynchronizedObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$SynchronizedObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$SynchronizedObjectTypes getSynchronizedObjectType(String string) {
        if (string == null) {
            nhv.aav(5, "SynchronizedObjectTypes", "getSynchronizedObjectType() SynchronizedObjectName is null.");
            return null;
        }
        SFSkillConstants$SynchronizedObjectTypes[] sFSkillConstants$SynchronizedObjectTypesArray = SFSkillConstants$SynchronizedObjectTypes.values();
        int n = sFSkillConstants$SynchronizedObjectTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$SynchronizedObjectTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$SynchronizedObjectTypesArray[i];
        }
        nhv.aav(5, "SynchronizedObjectTypes", "getSynchronizedObjectType() SynchronizedObjectName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$SynchronizedObjectTypes[] ipw() {
        return new SFSkillConstants$SynchronizedObjectTypes[]{SYNCHRONIZED_ANIMATION_DYNAMIC, SYNCHRONIZED_ANIMATION_SIMPLE, SYNCHRONIZED_SPECIALEFFECT, SYNCHRONIZED_STATECHANGE};
    }

    static {
        wrj = SFSkillConstants$SynchronizedObjectTypes.ipw();
    }
}

