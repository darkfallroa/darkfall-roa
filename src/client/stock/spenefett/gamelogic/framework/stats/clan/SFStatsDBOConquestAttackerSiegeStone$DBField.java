// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

public final class SFStatsDBOConquestAttackerSiegeStone$DBField
extends Enum {
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField AttackerKey = new SFStatsDBOConquestAttackerSiegeStone$DBField("AttackerKey", 0, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField Position = new SFStatsDBOConquestAttackerSiegeStone$DBField("Position", 1, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField ResourceType = new SFStatsDBOConquestAttackerSiegeStone$DBField("ResourceType", 2, 0, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField Name = new SFStatsDBOConquestAttackerSiegeStone$DBField("Name", 3, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField PlacerGUID = new SFStatsDBOConquestAttackerSiegeStone$DBField("PlacerGUID", 4, 2, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField PlacerName = new SFStatsDBOConquestAttackerSiegeStone$DBField("PlacerName", 5, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField PlacedTime = new SFStatsDBOConquestAttackerSiegeStone$DBField("PlacedTime", 6, 6, false);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField DestroyedTime = new SFStatsDBOConquestAttackerSiegeStone$DBField("DestroyedTime", 7, 6, true);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField DestroyerGUID = new SFStatsDBOConquestAttackerSiegeStone$DBField("DestroyerGUID", 8, 2, true);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField DestroyerName = new SFStatsDBOConquestAttackerSiegeStone$DBField("DestroyerName", 9, 6, true);
    public static final /* enum */ SFStatsDBOConquestAttackerSiegeStone$DBField WagerReward = new SFStatsDBOConquestAttackerSiegeStone$DBField("WagerReward", 10, 0, true);
    private int jnu = -1;
    private boolean kuf = false;
    private static final /* synthetic */ SFStatsDBOConquestAttackerSiegeStone$DBField[] aasw;

    public static SFStatsDBOConquestAttackerSiegeStone$DBField[] values() {
        return (SFStatsDBOConquestAttackerSiegeStone$DBField[])aasw.clone();
    }

    public static SFStatsDBOConquestAttackerSiegeStone$DBField valueOf(String string) {
        return Enum.valueOf(SFStatsDBOConquestAttackerSiegeStone$DBField.class, string);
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
    private SFStatsDBOConquestAttackerSiegeStone$DBField() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.jnu = var3_1;
        this.kuf = var4_2;
    }

    public static SFStatsDBOConquestAttackerSiegeStone$DBField getValueByName(String string) {
        if (string == null) {
            return null;
        }
        for (SFStatsDBOConquestAttackerSiegeStone$DBField sFStatsDBOConquestAttackerSiegeStone$DBField : SFStatsDBOConquestAttackerSiegeStone$DBField.values()) {
            if (sFStatsDBOConquestAttackerSiegeStone$DBField.name().compareToIgnoreCase(string) != 0) continue;
            return sFStatsDBOConquestAttackerSiegeStone$DBField;
        }
        return null;
    }

    public static String getSQLFieldList(String string) {
        boolean bl = string != null;
        String string2 = string + ".";
        SFStatsDBOConquestAttackerSiegeStone$DBField[] sFStatsDBOConquestAttackerSiegeStone$DBFieldArray = SFStatsDBOConquestAttackerSiegeStone$DBField.values();
        String string3 = (String)(bl ? string2 : "") + sFStatsDBOConquestAttackerSiegeStone$DBFieldArray[0].name();
        for (int i = 1; i < sFStatsDBOConquestAttackerSiegeStone$DBFieldArray.length; ++i) {
            string3 = string3 + ", " + (String)(bl ? string2 : "") + sFStatsDBOConquestAttackerSiegeStone$DBFieldArray[i].name();
        }
        return string3;
    }

    private static /* synthetic */ SFStatsDBOConquestAttackerSiegeStone$DBField[] kgg() {
        return new SFStatsDBOConquestAttackerSiegeStone$DBField[]{AttackerKey, Position, ResourceType, Name, PlacerGUID, PlacerName, PlacedTime, DestroyedTime, DestroyerGUID, DestroyerName, WagerReward};
    }

    static {
        aasw = SFStatsDBOConquestAttackerSiegeStone$DBField.kgg();
    }
}

