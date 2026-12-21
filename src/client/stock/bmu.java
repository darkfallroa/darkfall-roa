// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.city.SFMonsterKillProsperityRewardThresholdConfig;
import spenefett.gamelogic.framework.object.city.SFRaceFactionCityConfig;

public class bmu
implements Comparator {
    public bmu(SFRaceFactionCityConfig sFRaceFactionCityConfig) {
    }

    public int aaa(SFMonsterKillProsperityRewardThresholdConfig sFMonsterKillProsperityRewardThresholdConfig, SFMonsterKillProsperityRewardThresholdConfig sFMonsterKillProsperityRewardThresholdConfig2) {
        return (int)(sFMonsterKillProsperityRewardThresholdConfig2.getMinimumHp() - sFMonsterKillProsperityRewardThresholdConfig.getMinimumHp());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFMonsterKillProsperityRewardThresholdConfig)object, (SFMonsterKillProsperityRewardThresholdConfig)object2);
    }
}

