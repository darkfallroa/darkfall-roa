// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

public final class SFStatsDBOConquestChallenge$DBField
extends Enum {
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField ChallengeKey = new SFStatsDBOConquestChallenge$DBField("ChallengeKey", 0, 0, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField DefenderGUID = new SFStatsDBOConquestChallenge$DBField("DefenderGUID", 1, 2, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField DefenderName = new SFStatsDBOConquestChallenge$DBField("DefenderName", 2, 6, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField DefenceChallengeID = new SFStatsDBOConquestChallenge$DBField("DefenceChallengeID", 3, 0, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField CityGUID = new SFStatsDBOConquestChallenge$DBField("CityGUID", 4, 2, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField CityName = new SFStatsDBOConquestChallenge$DBField("CityName", 5, 6, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField StartTime = new SFStatsDBOConquestChallenge$DBField("StartTime", 6, 6, false);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField EndTime = new SFStatsDBOConquestChallenge$DBField("EndTime", 7, 6, true);
    public static final /* enum */ SFStatsDBOConquestChallenge$DBField Status = new SFStatsDBOConquestChallenge$DBField("Status", 8, 0, false);
    private int jnu = -1;
    private boolean kuf = false;
    private static final /* synthetic */ SFStatsDBOConquestChallenge$DBField[] aatf;

    public static SFStatsDBOConquestChallenge$DBField[] values() {
        return (SFStatsDBOConquestChallenge$DBField[])aatf.clone();
    }

    public static SFStatsDBOConquestChallenge$DBField valueOf(String string) {
        return Enum.valueOf(SFStatsDBOConquestChallenge$DBField.class, string);
    }

    public int getType() {
        return this.jnu;
    }

    public boolean canBeNull() {
        return this.kuf;
    }

    /*
     * WARNING - void declaration
     */
    private SFStatsDBOConquestChallenge$DBField() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.jnu = var3_1;
        this.kuf = var4_2;
    }

    public static SFStatsDBOConquestChallenge$DBField getValueByName(String string) {
        if (string == null) {
            return null;
        }
        for (SFStatsDBOConquestChallenge$DBField sFStatsDBOConquestChallenge$DBField : SFStatsDBOConquestChallenge$DBField.values()) {
            if (sFStatsDBOConquestChallenge$DBField.name().compareToIgnoreCase(string) != 0) continue;
            return sFStatsDBOConquestChallenge$DBField;
        }
        return null;
    }

    public static String getSQLFieldList(String string) {
        boolean bl = string != null;
        String string2 = string + ".";
        SFStatsDBOConquestChallenge$DBField[] sFStatsDBOConquestChallenge$DBFieldArray = SFStatsDBOConquestChallenge$DBField.values();
        String string3 = (String)(bl ? string2 : "") + sFStatsDBOConquestChallenge$DBFieldArray[0].name();
        for (int i = 1; i < sFStatsDBOConquestChallenge$DBFieldArray.length; ++i) {
            string3 = string3 + ", " + (String)(bl ? string2 : "") + sFStatsDBOConquestChallenge$DBFieldArray[i].name();
        }
        return string3;
    }

    private static /* synthetic */ SFStatsDBOConquestChallenge$DBField[] kgq() {
        return new SFStatsDBOConquestChallenge$DBField[]{ChallengeKey, DefenderGUID, DefenderName, DefenceChallengeID, CityGUID, CityName, StartTime, EndTime, Status};
    }

    static {
        aatf = SFStatsDBOConquestChallenge$DBField.kgq();
    }
}

