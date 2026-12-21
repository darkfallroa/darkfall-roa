// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Threshold")
public class SFMonsterKillProsperityRewardThresholdConfig {
    private float MinimumHp = 1.0f;
    private float ProsperityReward = 1.0f;

    public float getMinimumHp() {
        return this.MinimumHp;
    }

    public float getProsperityReward() {
        return this.ProsperityReward;
    }

    public SFMonsterKillProsperityRewardThresholdConfig copy() {
        SFMonsterKillProsperityRewardThresholdConfig sFMonsterKillProsperityRewardThresholdConfig = new SFMonsterKillProsperityRewardThresholdConfig();
        sFMonsterKillProsperityRewardThresholdConfig.MinimumHp = this.MinimumHp;
        sFMonsterKillProsperityRewardThresholdConfig.ProsperityReward = this.ProsperityReward;
        return sFMonsterKillProsperityRewardThresholdConfig;
    }
}

