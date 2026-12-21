// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$TargetObjectTypes {
    TARGETOBJECT_NONE,
    TARGETOBJECT_FIRSTPERSON_HANDS,
    TARGETOBJECT_MESH_EYE_POSITION,
    TARGETOBJECT_MESH_POSITION,
    TARGETOBJECT_MOUNT,
    TARGETOBJECT_SKILL_TARGET;


    public static SFSkillConstants$TargetObjectTypes getTargetObjectType(String string) {
        if (string == null) {
            dkh.c(5, "TargetObjectTypes", "getTargetObjectType() TargetObjectName is null.");
            return null;
        }
        SFSkillConstants$TargetObjectTypes[] sFSkillConstants$TargetObjectTypesArray = SFSkillConstants$TargetObjectTypes.values();
        int n2 = sFSkillConstants$TargetObjectTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$TargetObjectTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TargetObjectTypesArray[i2];
        }
        dkh.c(5, "TargetObjectTypes", "getTargetObjectType() TargetObjectName '" + string + "' is invalid.");
        return null;
    }
}

