// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

public final class SFStatsDBOConquestAttacker$DBField
extends Enum {
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField AttackerKey = new SFStatsDBOConquestAttacker$DBField("AttackerKey", 0, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField ChallengeKey = new SFStatsDBOConquestAttacker$DBField("ChallengeKey", 1, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField AttackerGUID = new SFStatsDBOConquestAttacker$DBField("AttackerGUID", 2, 2, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField AttackerName = new SFStatsDBOConquestAttacker$DBField("AttackerName", 3, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField AttackChallengeID = new SFStatsDBOConquestAttacker$DBField("AttackChallengeID", 4, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField InitiatorGUID = new SFStatsDBOConquestAttacker$DBField("InitiatorGUID", 5, 2, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField InitiatorName = new SFStatsDBOConquestAttacker$DBField("InitiatorName", 6, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField JoinedTime = new SFStatsDBOConquestAttacker$DBField("JoinedTime", 7, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField GoldCost = new SFStatsDBOConquestAttacker$DBField("GoldCost", 8, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField Wager = new SFStatsDBOConquestAttacker$DBField("Wager", 9, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField EndTime = new SFStatsDBOConquestAttacker$DBField("EndTime", 10, 6, true);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField Status = new SFStatsDBOConquestAttacker$DBField("Status", 11, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttacker$DBField WagerWon = new SFStatsDBOConquestAttacker$DBField("WagerWon", 12, 0, true);
    private int jnu = -1;
    private boolean kuf = false;
    private static final /* synthetic */ SFStatsDBOConquestAttacker$DBField[] aasp;

    public static SFStatsDBOConquestAttacker$DBField[] values() {
        return (SFStatsDBOConquestAttacker$DBField[])aasp.clone();
    }

    public static SFStatsDBOConquestAttacker$DBField valueOf(String string) {
        return Enum.valueOf(SFStatsDBOConquestAttacker$DBField.class, string);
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
    private SFStatsDBOConquestAttacker$DBField() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.jnu = var3_1;
        this.kuf = var4_2;
    }

    public static SFStatsDBOConquestAttacker$DBField getValueByName(String string) {
        if (string == null) {
            return null;
        }
        for (SFStatsDBOConquestAttacker$DBField sFStatsDBOConquestAttacker$DBField : SFStatsDBOConquestAttacker$DBField.values()) {
            if (sFStatsDBOConquestAttacker$DBField.name().compareToIgnoreCase(string) != 0) continue;
            return sFStatsDBOConquestAttacker$DBField;
        }
        return null;
    }

    public static String getSQLFieldList(String string) {
        boolean bl = string != null;
        String string2 = string + ".";
        SFStatsDBOConquestAttacker$DBField[] sFStatsDBOConquestAttacker$DBFieldArray = SFStatsDBOConquestAttacker$DBField.values();
        String string3 = (String)(bl ? string2 : "") + sFStatsDBOConquestAttacker$DBFieldArray[0].name();
        for (int i = 1; i < sFStatsDBOConquestAttacker$DBFieldArray.length; ++i) {
            string3 = string3 + ", " + (String)(bl ? string2 : "") + sFStatsDBOConquestAttacker$DBFieldArray[i].name();
        }
        return string3;
    }

    private static /* synthetic */ SFStatsDBOConquestAttacker$DBField[] kfz() {
        return new SFStatsDBOConquestAttacker$DBField[]{AttackerKey, ChallengeKey, AttackerGUID, AttackerName, AttackChallengeID, InitiatorGUID, InitiatorName, JoinedTime, GoldCost, Wager, EndTime, Status, WagerWon};
    }

    static {
        aasp = SFStatsDBOConquestAttacker$DBField.kfz();
    }
}

