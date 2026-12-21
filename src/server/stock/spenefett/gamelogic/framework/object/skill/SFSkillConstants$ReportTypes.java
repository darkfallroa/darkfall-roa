// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$ReportTypes {
    REPORT_NOTHING,
    REPORT_SKILL_FAILURE,
    REPORT_SKILL_FAILURE_AND_SUCCESS;


    public static SFSkillConstants$ReportTypes getReportType(String string) {
        if (string == null) {
            dkh.c(5, "ReportTypes", "getReportType() ReportName is null.");
            return null;
        }
        SFSkillConstants$ReportTypes[] sFSkillConstants$ReportTypesArray = SFSkillConstants$ReportTypes.values();
        int n2 = sFSkillConstants$ReportTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$ReportTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ReportTypesArray[i2];
        }
        dkh.c(5, "ReportTypes", "getReportType() ReportName '" + string + "' is invalid.");
        return null;
    }
}

