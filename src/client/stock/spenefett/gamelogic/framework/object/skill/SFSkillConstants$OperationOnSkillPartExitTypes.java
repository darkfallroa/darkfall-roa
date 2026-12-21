// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$OperationOnSkillPartExitTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$OperationOnSkillPartExitTypes DO_NOTHING = new SFSkillConstants$OperationOnSkillPartExitTypes("DO_NOTHING", 0);
    public static final /* enum */ SFSkillConstants$OperationOnSkillPartExitTypes STOP_PARTIAL_ANIMATION = new SFSkillConstants$OperationOnSkillPartExitTypes("STOP_PARTIAL_ANIMATION", 1);
    public static final /* enum */ SFSkillConstants$OperationOnSkillPartExitTypes STOP_PRIMARY_ANIMATION = new SFSkillConstants$OperationOnSkillPartExitTypes("STOP_PRIMARY_ANIMATION", 2);
    private static final /* synthetic */ SFSkillConstants$OperationOnSkillPartExitTypes[] wqy;

    public static SFSkillConstants$OperationOnSkillPartExitTypes[] values() {
        return (SFSkillConstants$OperationOnSkillPartExitTypes[])wqy.clone();
    }

    public static SFSkillConstants$OperationOnSkillPartExitTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$OperationOnSkillPartExitTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$OperationOnSkillPartExitTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$OperationOnSkillPartExitTypes getOperationOnSkillPartExitType(String string) {
        if (string == null) {
            nhv.aav(5, "OperationOnSkillPartExitTypes", "getOperationOnSkillPartExitType() OperationOnSkillPartExitName is null.");
            return null;
        }
        SFSkillConstants$OperationOnSkillPartExitTypes[] sFSkillConstants$OperationOnSkillPartExitTypesArray = (SFSkillConstants$OperationOnSkillPartExitTypes[])SFSkillConstants$OperationOnSkillPartExitTypes.class.getEnumConstants();
        int n = sFSkillConstants$OperationOnSkillPartExitTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$OperationOnSkillPartExitTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$OperationOnSkillPartExitTypesArray[i];
        }
        nhv.aav(5, "OperationOnSkillPartExitTypes", "getOperationOnSkillPartExitType() OperationOnSkillPartExitName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$OperationOnSkillPartExitTypes[] ipo() {
        return new SFSkillConstants$OperationOnSkillPartExitTypes[]{DO_NOTHING, STOP_PARTIAL_ANIMATION, STOP_PRIMARY_ANIMATION};
    }

    static {
        wqy = SFSkillConstants$OperationOnSkillPartExitTypes.ipo();
    }
}

