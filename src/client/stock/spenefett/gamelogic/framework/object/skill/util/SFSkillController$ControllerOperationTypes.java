// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public final class SFSkillController$ControllerOperationTypes
extends Enum {
    public static final /* enum */ SFSkillController$ControllerOperationTypes CONTROLLER_OPERATION_IGNORE = new SFSkillController$ControllerOperationTypes("CONTROLLER_OPERATION_IGNORE", 0);
    public static final /* enum */ SFSkillController$ControllerOperationTypes CONTROLLER_OPERATION_START_CHARGING = new SFSkillController$ControllerOperationTypes("CONTROLLER_OPERATION_START_CHARGING", 1);
    public static final /* enum */ SFSkillController$ControllerOperationTypes CONTROLLER_OPERATION_START_SKILL = new SFSkillController$ControllerOperationTypes("CONTROLLER_OPERATION_START_SKILL", 2);
    public static final /* enum */ SFSkillController$ControllerOperationTypes CONTROLLER_OPERATION_STOP_SKILL = new SFSkillController$ControllerOperationTypes("CONTROLLER_OPERATION_STOP_SKILL", 3);
    private static final /* synthetic */ SFSkillController$ControllerOperationTypes[] xqj;

    public static SFSkillController$ControllerOperationTypes[] values() {
        return (SFSkillController$ControllerOperationTypes[])xqj.clone();
    }

    public static SFSkillController$ControllerOperationTypes valueOf(String string) {
        return Enum.valueOf(SFSkillController$ControllerOperationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillController$ControllerOperationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillController$ControllerOperationTypes getControllerOperationType(String string) {
        if (string == null) {
            return null;
        }
        SFSkillController$ControllerOperationTypes[] sFSkillController$ControllerOperationTypesArray = SFSkillController$ControllerOperationTypes.values();
        for (int i = 0; i < sFSkillController$ControllerOperationTypesArray.length; ++i) {
            if (!sFSkillController$ControllerOperationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillController$ControllerOperationTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFSkillController$ControllerOperationTypes[] izx() {
        return new SFSkillController$ControllerOperationTypes[]{CONTROLLER_OPERATION_IGNORE, CONTROLLER_OPERATION_START_CHARGING, CONTROLLER_OPERATION_START_SKILL, CONTROLLER_OPERATION_STOP_SKILL};
    }

    static {
        xqj = SFSkillController$ControllerOperationTypes.izx();
    }
}

