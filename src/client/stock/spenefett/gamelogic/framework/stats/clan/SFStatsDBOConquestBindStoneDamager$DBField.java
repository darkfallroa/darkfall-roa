// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

public final class SFStatsDBOConquestBindStoneDamager$DBField
extends Enum {
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField ChallengeKey = new SFStatsDBOConquestBindStoneDamager$DBField("ChallengeKey", 0, 0, false);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField DamagerGUID = new SFStatsDBOConquestBindStoneDamager$DBField("DamagerGUID", 1, 2, false);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField DamagerName = new SFStatsDBOConquestBindStoneDamager$DBField("DamagerName", 2, 6, false);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField ClanGUID = new SFStatsDBOConquestBindStoneDamager$DBField("ClanGUID", 3, 2, true);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField ClanName = new SFStatsDBOConquestBindStoneDamager$DBField("ClanName", 4, 6, true);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField DamageDone = new SFStatsDBOConquestBindStoneDamager$DBField("DamageDone", 5, 0, false);
    public static final /* enum */ SFStatsDBOConquestBindStoneDamager$DBField CriticalHitter = new SFStatsDBOConquestBindStoneDamager$DBField("CriticalHitter", 6, 0, false);
    private int jnu = -1;
    private boolean kuf = false;
    private static final /* synthetic */ SFStatsDBOConquestBindStoneDamager$DBField[] aata;

    public static SFStatsDBOConquestBindStoneDamager$DBField[] values() {
        return (SFStatsDBOConquestBindStoneDamager$DBField[])aata.clone();
    }

    public static SFStatsDBOConquestBindStoneDamager$DBField valueOf(String string) {
        return Enum.valueOf(SFStatsDBOConquestBindStoneDamager$DBField.class, string);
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
    private SFStatsDBOConquestBindStoneDamager$DBField() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.jnu = var3_1;
        this.kuf = var4_2;
    }

    public static SFStatsDBOConquestBindStoneDamager$DBField getValueByName(String string) {
        if (string == null) {
            return null;
        }
        for (SFStatsDBOConquestBindStoneDamager$DBField sFStatsDBOConquestBindStoneDamager$DBField : SFStatsDBOConquestBindStoneDamager$DBField.values()) {
            if (sFStatsDBOConquestBindStoneDamager$DBField.name().compareToIgnoreCase(string) != 0) continue;
            return sFStatsDBOConquestBindStoneDamager$DBField;
        }
        return null;
    }

    public static String getSQLFieldList(String string) {
        boolean bl = string != null;
        String string2 = string + ".";
        SFStatsDBOConquestBindStoneDamager$DBField[] sFStatsDBOConquestBindStoneDamager$DBFieldArray = SFStatsDBOConquestBindStoneDamager$DBField.values();
        String string3 = (String)(bl ? string2 : "") + sFStatsDBOConquestBindStoneDamager$DBFieldArray[0].name();
        for (int i = 1; i < sFStatsDBOConquestBindStoneDamager$DBFieldArray.length; ++i) {
            string3 = string3 + ", " + (String)(bl ? string2 : "") + sFStatsDBOConquestBindStoneDamager$DBFieldArray[i].name();
        }
        return string3;
    }

    private static /* synthetic */ SFStatsDBOConquestBindStoneDamager$DBField[] kgk() {
        return new SFStatsDBOConquestBindStoneDamager$DBField[]{ChallengeKey, DamagerGUID, DamagerName, ClanGUID, ClanName, DamageDone, CriticalHitter};
    }

    static {
        aata = SFStatsDBOConquestBindStoneDamager$DBField.kgk();
    }
}

