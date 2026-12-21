// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillPowerConstants$RadiusTypes
extends Enum {
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes TINY = new SFSkillPowerConstants$RadiusTypes("TINY", 0);
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes SMALL = new SFSkillPowerConstants$RadiusTypes("SMALL", 1);
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes MEDIUM = new SFSkillPowerConstants$RadiusTypes("MEDIUM", 2);
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes LARGE = new SFSkillPowerConstants$RadiusTypes("LARGE", 3);
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes HUGE = new SFSkillPowerConstants$RadiusTypes("HUGE", 4);
    public static final /* enum */ SFSkillPowerConstants$RadiusTypes COLOSSAL = new SFSkillPowerConstants$RadiusTypes("COLOSSAL", 5);
    private static final /* synthetic */ SFSkillPowerConstants$RadiusTypes[] wxg;

    public static SFSkillPowerConstants$RadiusTypes[] values() {
        return (SFSkillPowerConstants$RadiusTypes[])wxg.clone();
    }

    public static SFSkillPowerConstants$RadiusTypes valueOf(String string) {
        return Enum.valueOf(SFSkillPowerConstants$RadiusTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillPowerConstants$RadiusTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillPowerConstants$RadiusTypes getRadiusType(int n) {
        SFSkillPowerConstants$RadiusTypes[] sFSkillPowerConstants$RadiusTypesArray = SFSkillPowerConstants$RadiusTypes.values();
        if (n < 0 || n >= sFSkillPowerConstants$RadiusTypesArray.length) {
            nhv.aav(5, "RadiusTypes", "getRadiusType() Ordinal is invalid.");
            return null;
        }
        return sFSkillPowerConstants$RadiusTypesArray[n];
    }

    public static SFSkillPowerConstants$RadiusTypes getRadiusType(String string) {
        if (string == null) {
            nhv.aav(5, "RadiusTypes", "getRadiusType() RadiusName is null.");
            return null;
        }
        SFSkillPowerConstants$RadiusTypes[] sFSkillPowerConstants$RadiusTypesArray = SFSkillPowerConstants$RadiusTypes.values();
        int n = sFSkillPowerConstants$RadiusTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillPowerConstants$RadiusTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillPowerConstants$RadiusTypesArray[i];
        }
        nhv.aav(5, "RadiusTypes", "getRadiusType() RadiusName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillPowerConstants$RadiusTypes[] iqj() {
        return new SFSkillPowerConstants$RadiusTypes[]{TINY, SMALL, MEDIUM, LARGE, HUGE, COLOSSAL};
    }

    static {
        wxg = SFSkillPowerConstants$RadiusTypes.iqj();
    }
}

