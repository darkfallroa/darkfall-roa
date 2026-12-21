// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public final class SFClanConquestSpecialEffectTypes
extends Enum {
    public static final /* enum */ SFClanConquestSpecialEffectTypes NO_SFX = new SFClanConquestSpecialEffectTypes("NO_SFX", 0);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_CityChallenged = new SFClanConquestSpecialEffectTypes("se_cq_CityChallenged", 1);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_CityNewOwner = new SFClanConquestSpecialEffectTypes("se_cq_CityNewOwner", 2);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_ConquestDefenderLost = new SFClanConquestSpecialEffectTypes("se_cq_ConquestDefenderLost", 3);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_ConquestAttackerLost = new SFClanConquestSpecialEffectTypes("se_cq_ConquestAttackerLost", 4);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_ConquestTimedOut = new SFClanConquestSpecialEffectTypes("se_cq_ConquestTimedOut", 5);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_ChallengedCityVulnerable = new SFClanConquestSpecialEffectTypes("se_cq_ChallengedCityVulnerable", 6);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_ConquestWin = new SFClanConquestSpecialEffectTypes("se_cq_ConquestWin", 7);
    public static final /* enum */ SFClanConquestSpecialEffectTypes se_cq_RabbitKilled = new SFClanConquestSpecialEffectTypes("se_cq_RabbitKilled", 8);
    private static SFClanConquestSpecialEffectTypes[] lyi;
    private static final /* synthetic */ SFClanConquestSpecialEffectTypes[] lyj;

    public static SFClanConquestSpecialEffectTypes[] values() {
        return (SFClanConquestSpecialEffectTypes[])lyj.clone();
    }

    public static SFClanConquestSpecialEffectTypes valueOf(String string) {
        return Enum.valueOf(SFClanConquestSpecialEffectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestSpecialEffectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return lyi.length;
    }

    public static final SFClanConquestSpecialEffectTypes getValueByOrdinal(int n) {
        return lyi[n];
    }

    private static /* synthetic */ SFClanConquestSpecialEffectTypes[] eql() {
        return new SFClanConquestSpecialEffectTypes[]{NO_SFX, se_cq_CityChallenged, se_cq_CityNewOwner, se_cq_ConquestDefenderLost, se_cq_ConquestAttackerLost, se_cq_ConquestTimedOut, se_cq_ChallengedCityVulnerable, se_cq_ConquestWin, se_cq_RabbitKilled};
    }

    static {
        lyj = SFClanConquestSpecialEffectTypes.eql();
        lyi = (SFClanConquestSpecialEffectTypes[])SFClanConquestSpecialEffectTypes.class.getEnumConstants();
    }
}

