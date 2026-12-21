// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public enum SFClanConquestSpecialEffectTypes {
    NO_SFX,
    se_cq_CityChallenged,
    se_cq_CityNewOwner,
    se_cq_ConquestDefenderLost,
    se_cq_ConquestAttackerLost,
    se_cq_ConquestTimedOut,
    se_cq_ChallengedCityVulnerable,
    se_cq_ConquestWin,
    se_cq_RabbitKilled;

    private static SFClanConquestSpecialEffectTypes[] cZx;

    public static final int getValueCount() {
        return cZx.length;
    }

    public static final SFClanConquestSpecialEffectTypes getValueByOrdinal(int n2) {
        return cZx[n2];
    }

    static {
        cZx = (SFClanConquestSpecialEffectTypes[])SFClanConquestSpecialEffectTypes.class.getEnumConstants();
    }
}

