// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public enum SFSkillController$ControllerOperationTypes {
    CONTROLLER_OPERATION_IGNORE,
    CONTROLLER_OPERATION_START_CHARGING,
    CONTROLLER_OPERATION_START_SKILL,
    CONTROLLER_OPERATION_STOP_SKILL;


    public static SFSkillController$ControllerOperationTypes getControllerOperationType(String string) {
        if (string == null) {
            return null;
        }
        SFSkillController$ControllerOperationTypes[] sFSkillController$ControllerOperationTypesArray = SFSkillController$ControllerOperationTypes.values();
        for (int i2 = 0; i2 < sFSkillController$ControllerOperationTypesArray.length; ++i2) {
            if (!sFSkillController$ControllerOperationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillController$ControllerOperationTypesArray[i2];
        }
        return null;
    }
}

