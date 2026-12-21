// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$OperationOnSkillPartExitTypes {
    DO_NOTHING,
    STOP_PARTIAL_ANIMATION,
    STOP_PRIMARY_ANIMATION;


    public static SFSkillConstants$OperationOnSkillPartExitTypes getOperationOnSkillPartExitType(String string) {
        if (string == null) {
            dkh.c(5, "OperationOnSkillPartExitTypes", "getOperationOnSkillPartExitType() OperationOnSkillPartExitName is null.");
            return null;
        }
        SFSkillConstants$OperationOnSkillPartExitTypes[] sFSkillConstants$OperationOnSkillPartExitTypesArray = (SFSkillConstants$OperationOnSkillPartExitTypes[])SFSkillConstants$OperationOnSkillPartExitTypes.class.getEnumConstants();
        int n2 = sFSkillConstants$OperationOnSkillPartExitTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$OperationOnSkillPartExitTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$OperationOnSkillPartExitTypesArray[i2];
        }
        dkh.c(5, "OperationOnSkillPartExitTypes", "getOperationOnSkillPartExitType() OperationOnSkillPartExitName '" + string + "' is invalid.");
        return null;
    }
}

