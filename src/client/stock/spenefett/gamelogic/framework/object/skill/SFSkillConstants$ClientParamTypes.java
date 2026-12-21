// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$ClientParamTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$ClientParamTypes NO_PARAMS = new SFSkillConstants$ClientParamTypes("NO_PARAMS", 0);
    public static final /* enum */ SFSkillConstants$ClientParamTypes GUN_POSITIONAL_INFO = new SFSkillConstants$ClientParamTypes("GUN_POSITIONAL_INFO", 1);
    public static final /* enum */ SFSkillConstants$ClientParamTypes TARGETING_CONSTRAINT_DATA = new SFSkillConstants$ClientParamTypes("TARGETING_CONSTRAINT_DATA", 2);
    public static final /* enum */ SFSkillConstants$ClientParamTypes VIEW_DATA = new SFSkillConstants$ClientParamTypes("VIEW_DATA", 3);
    private static final /* synthetic */ SFSkillConstants$ClientParamTypes[] wqs;

    public static SFSkillConstants$ClientParamTypes[] values() {
        return (SFSkillConstants$ClientParamTypes[])wqs.clone();
    }

    public static SFSkillConstants$ClientParamTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$ClientParamTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$ClientParamTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$ClientParamTypes getClientParamType(String string) {
        if (string == null) {
            nhv.aav(5, "ClientParamTypes", "getClientParamType() ClientParamName is null.");
            return null;
        }
        SFSkillConstants$ClientParamTypes[] sFSkillConstants$ClientParamTypesArray = SFSkillConstants$ClientParamTypes.values();
        int n = sFSkillConstants$ClientParamTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$ClientParamTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ClientParamTypesArray[i];
        }
        nhv.aav(5, "ClientParamTypes", "getClientParamType() ClientParamName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$ClientParamTypes[] ipj() {
        return new SFSkillConstants$ClientParamTypes[]{NO_PARAMS, GUN_POSITIONAL_INFO, TARGETING_CONSTRAINT_DATA, VIEW_DATA};
    }

    static {
        wqs = SFSkillConstants$ClientParamTypes.ipj();
    }
}

