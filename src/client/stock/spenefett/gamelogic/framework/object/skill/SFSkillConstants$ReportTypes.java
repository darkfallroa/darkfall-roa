// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$ReportTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$ReportTypes REPORT_NOTHING = new SFSkillConstants$ReportTypes("REPORT_NOTHING", 0);
    public static final /* enum */ SFSkillConstants$ReportTypes REPORT_SKILL_FAILURE = new SFSkillConstants$ReportTypes("REPORT_SKILL_FAILURE", 1);
    public static final /* enum */ SFSkillConstants$ReportTypes REPORT_SKILL_FAILURE_AND_SUCCESS = new SFSkillConstants$ReportTypes("REPORT_SKILL_FAILURE_AND_SUCCESS", 2);
    private static final /* synthetic */ SFSkillConstants$ReportTypes[] wrc;

    public static SFSkillConstants$ReportTypes[] values() {
        return (SFSkillConstants$ReportTypes[])wrc.clone();
    }

    public static SFSkillConstants$ReportTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$ReportTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$ReportTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$ReportTypes getReportType(String string) {
        if (string == null) {
            nhv.aav(5, "ReportTypes", "getReportType() ReportName is null.");
            return null;
        }
        SFSkillConstants$ReportTypes[] sFSkillConstants$ReportTypesArray = SFSkillConstants$ReportTypes.values();
        int n = sFSkillConstants$ReportTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$ReportTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ReportTypesArray[i];
        }
        nhv.aav(5, "ReportTypes", "getReportType() ReportName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$ReportTypes[] ips() {
        return new SFSkillConstants$ReportTypes[]{REPORT_NOTHING, REPORT_SKILL_FAILURE, REPORT_SKILL_FAILURE_AND_SUCCESS};
    }

    static {
        wrc = SFSkillConstants$ReportTypes.ips();
    }
}

