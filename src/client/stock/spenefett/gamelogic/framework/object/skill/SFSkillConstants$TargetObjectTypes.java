// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$TargetObjectTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_NONE = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_NONE", 0);
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_FIRSTPERSON_HANDS = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_FIRSTPERSON_HANDS", 1);
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_MESH_EYE_POSITION = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_MESH_EYE_POSITION", 2);
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_MESH_POSITION = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_MESH_POSITION", 3);
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_MOUNT = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_MOUNT", 4);
    public static final /* enum */ SFSkillConstants$TargetObjectTypes TARGETOBJECT_SKILL_TARGET = new SFSkillConstants$TargetObjectTypes("TARGETOBJECT_SKILL_TARGET", 5);
    private static final /* synthetic */ SFSkillConstants$TargetObjectTypes[] wrl;

    public static SFSkillConstants$TargetObjectTypes[] values() {
        return (SFSkillConstants$TargetObjectTypes[])wrl.clone();
    }

    public static SFSkillConstants$TargetObjectTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$TargetObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$TargetObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$TargetObjectTypes getTargetObjectType(String string) {
        if (string == null) {
            nhv.aav(5, "TargetObjectTypes", "getTargetObjectType() TargetObjectName is null.");
            return null;
        }
        SFSkillConstants$TargetObjectTypes[] sFSkillConstants$TargetObjectTypesArray = SFSkillConstants$TargetObjectTypes.values();
        int n = sFSkillConstants$TargetObjectTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$TargetObjectTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TargetObjectTypesArray[i];
        }
        nhv.aav(5, "TargetObjectTypes", "getTargetObjectType() TargetObjectName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$TargetObjectTypes[] ipy() {
        return new SFSkillConstants$TargetObjectTypes[]{TARGETOBJECT_NONE, TARGETOBJECT_FIRSTPERSON_HANDS, TARGETOBJECT_MESH_EYE_POSITION, TARGETOBJECT_MESH_POSITION, TARGETOBJECT_MOUNT, TARGETOBJECT_SKILL_TARGET};
    }

    static {
        wrl = SFSkillConstants$TargetObjectTypes.ipy();
    }
}

