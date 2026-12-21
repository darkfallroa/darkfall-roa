// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;

public final class SFClanConquestConfig$SFClanConquestAttackerLossCondition
extends Enum {
    public static final /* enum */ SFClanConquestConfig$SFClanConquestAttackerLossCondition ALL_CITIES_ONLY = new SFClanConquestConfig$SFClanConquestAttackerLossCondition("ALL_CITIES_ONLY", 0);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestAttackerLossCondition ALL_CITIES_OR_SIEGE_STONES = new SFClanConquestConfig$SFClanConquestAttackerLossCondition("ALL_CITIES_OR_SIEGE_STONES", 1);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestAttackerLossCondition CITIES_OF_EQUAL_OR_GREATER_POWER_ONLY = new SFClanConquestConfig$SFClanConquestAttackerLossCondition("CITIES_OF_EQUAL_OR_GREATER_POWER_ONLY", 2);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestAttackerLossCondition CITIES_OF_EQUAL_OR_GREATER_POWER_OR_SIEGE_STONES = new SFClanConquestConfig$SFClanConquestAttackerLossCondition("CITIES_OF_EQUAL_OR_GREATER_POWER_OR_SIEGE_STONES", 3);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestAttackerLossCondition SIEGE_STONES_ONLY = new SFClanConquestConfig$SFClanConquestAttackerLossCondition("SIEGE_STONES_ONLY", 4);
    private static final /* synthetic */ SFClanConquestConfig$SFClanConquestAttackerLossCondition[] ltl;

    public static SFClanConquestConfig$SFClanConquestAttackerLossCondition[] values() {
        return (SFClanConquestConfig$SFClanConquestAttackerLossCondition[])ltl.clone();
    }

    public static SFClanConquestConfig$SFClanConquestAttackerLossCondition valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$SFClanConquestAttackerLossCondition.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$SFClanConquestAttackerLossCondition() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isSiegeStonePlacementRequired(boolean bl) {
        switch (this.ordinal()) {
            case 0: 
            case 2: {
                return false;
            }
            case 1: 
            case 3: {
                return !bl;
            }
        }
        return true;
    }

    public boolean canAttackerJoin(boolean bl) {
        switch (this.ordinal()) {
            case 0: 
            case 2: {
                return bl;
            }
        }
        return true;
    }

    public boolean attackersCitiesBecomeVulnerable() {
        switch (this.ordinal()) {
            case 0: 
            case 2: {
                return true;
            }
        }
        return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKERS_CITIES_BECOME_VULNERABLE);
    }

    public boolean isPowerPointsBased() {
        switch (this.ordinal()) {
            case 2: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    public static SFClanConquestConfig$SFClanConquestAttackerLossCondition getLossConditionByName(String string) {
        if (string == null || string.isEmpty()) {
            return null;
        }
        for (SFClanConquestConfig$SFClanConquestAttackerLossCondition sFClanConquestConfig$SFClanConquestAttackerLossCondition : SFClanConquestConfig$SFClanConquestAttackerLossCondition.values()) {
            if (sFClanConquestConfig$SFClanConquestAttackerLossCondition.name().compareToIgnoreCase(string) != 0) continue;
            return sFClanConquestConfig$SFClanConquestAttackerLossCondition;
        }
        return null;
    }

    private static /* synthetic */ SFClanConquestConfig$SFClanConquestAttackerLossCondition[] eoa() {
        return new SFClanConquestConfig$SFClanConquestAttackerLossCondition[]{ALL_CITIES_ONLY, ALL_CITIES_OR_SIEGE_STONES, CITIES_OF_EQUAL_OR_GREATER_POWER_ONLY, CITIES_OF_EQUAL_OR_GREATER_POWER_OR_SIEGE_STONES, SIEGE_STONES_ONLY};
    }

    static {
        ltl = SFClanConquestConfig$SFClanConquestAttackerLossCondition.eoa();
    }
}

