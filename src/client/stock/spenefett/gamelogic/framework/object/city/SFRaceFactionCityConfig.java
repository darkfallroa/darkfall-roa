// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFMonsterKillProsperityRewardThresholdConfig;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

@XStreamAlias(value="Config")
public class SFRaceFactionCityConfig {
    private boolean MasteryCraftingAllowed = false;
    private boolean PortalChambersAllowed = false;
    private boolean MarketAllowed = true;
    private boolean ResourceNodesAllowed = false;
    private int UseBankAlignmentRequirement = 100;
    private int UseMarketAlignmentRequirement = 250;
    private int BindToBindStoneAlignmentRequirement = 250;
    private int OpenGateAlignmentRequirement = 200;
    private int CloseGateAlignmentRequirement = 200;
    private int PlaceObeliskAlignmentRequirement = 1000;
    private float CityTowerRegeneration = 0.0f;
    private float HamletTowerRegeneration = 0.0f;
    private int BindStoneVulnerabilityCountdown = 0;
    private int TowerRestorationCountdown = 0;
    private boolean HealBindStoneOnGuardTowersRestored = false;
    private int TowerDamageNotificationCooldownSeconds = 60;
    @XStreamAlias(value="TowerDamageNotificationThresholds")
    private List TowerDamageNotificationThresholds = ner.rzj();
    @XStreamAlias(value="VulnerableTimeRanges")
    private List VulnerableTimeRanges;
    private long PostTakeOverProtectionPeriodSeconds = 0L;
    private int ChallengeDamageEventExpirationThresholdSeconds = 60;
    private int ChallengeDamageLogEndGracePeriodSeconds = 10;
    private int ProsperityRange = 10;
    private float ProsperityChanceForHarvesting = 0.0f;
    private float ProsperityGainedForHarvesting = 1.0f;
    private float MinimumUnspentProsperityForBuildingCheck = 10.0f;
    private float ProsperityCostMultiplier = 1.0f;
    private float ProsperityMilestoneInterval = 100.0f;
    private boolean AnnounceProsperityMilestones = true;
    private boolean AnnounceStructuresBuilt = true;
    private float ProsperityLossForGuardTowerDisable = 1.0f;
    private float FactionStoneBindLostRelocateCampPositionRange = 500.0f;
    @XStreamAlias(value="MonsterKillProsperityRewardThresholds")
    private List MonsterKillProsperityRewardThresholds = ner.rzj();

    public static Class[] getSubclasses() {
        return new Class[]{SFTimeRangeConfig.class, SFMonsterKillProsperityRewardThresholdConfig.class};
    }

    public void copy(SFRaceFactionCityConfig sFRaceFactionCityConfig) {
        this.MasteryCraftingAllowed = sFRaceFactionCityConfig.isMasteryCraftingAllowed();
        this.PortalChambersAllowed = sFRaceFactionCityConfig.isPortalChambersAllowed();
        this.MarketAllowed = sFRaceFactionCityConfig.isMarketAllowed();
        this.ResourceNodesAllowed = sFRaceFactionCityConfig.isResourceNodesAllowed();
        this.UseBankAlignmentRequirement = sFRaceFactionCityConfig.getUseBankAlignmentRequirement();
        this.UseMarketAlignmentRequirement = sFRaceFactionCityConfig.getUseMarketAlignmentRequirement();
        this.BindToBindStoneAlignmentRequirement = sFRaceFactionCityConfig.getBindToBindStoneAlignmentRequirement();
        this.OpenGateAlignmentRequirement = sFRaceFactionCityConfig.getOpenGateAlignmentRequirement();
        this.CloseGateAlignmentRequirement = sFRaceFactionCityConfig.getCloseGateAlignmentRequirement();
        this.PlaceObeliskAlignmentRequirement = sFRaceFactionCityConfig.getPlaceObeliskAlignmentRequirement();
        this.CityTowerRegeneration = sFRaceFactionCityConfig.getCityTowerRegeneration();
        this.HamletTowerRegeneration = sFRaceFactionCityConfig.getHamletTowerRegeneration();
        this.BindStoneVulnerabilityCountdown = sFRaceFactionCityConfig.getBindStoneVulnerabilityCountdown();
        this.TowerRestorationCountdown = sFRaceFactionCityConfig.getTowerRestorationCountdown();
        this.HealBindStoneOnGuardTowersRestored = sFRaceFactionCityConfig.isHealBindStoneOnGuardTowersRestored();
        this.VulnerableTimeRanges = ner.dwb(sFRaceFactionCityConfig.getVulnerableTimeRangeConfigs().size());
        for (Object object : sFRaceFactionCityConfig.getVulnerableTimeRangeConfigs()) {
            SFTimeRangeConfig sFTimeRangeConfig = new SFTimeRangeConfig();
            sFTimeRangeConfig.copy((SFTimeRangeConfig)object);
            this.VulnerableTimeRanges.add(sFTimeRangeConfig);
        }
        Collections.sort(this.VulnerableTimeRanges, new bmt(this));
        this.PostTakeOverProtectionPeriodSeconds = sFRaceFactionCityConfig.PostTakeOverProtectionPeriodSeconds;
        this.TowerDamageNotificationCooldownSeconds = sFRaceFactionCityConfig.TowerDamageNotificationCooldownSeconds;
        this.TowerDamageNotificationThresholds = new ArrayList(sFRaceFactionCityConfig.TowerDamageNotificationThresholds);
        this.ChallengeDamageEventExpirationThresholdSeconds = sFRaceFactionCityConfig.ChallengeDamageEventExpirationThresholdSeconds;
        this.ChallengeDamageLogEndGracePeriodSeconds = sFRaceFactionCityConfig.ChallengeDamageLogEndGracePeriodSeconds;
        this.ProsperityRange = sFRaceFactionCityConfig.ProsperityRange;
        this.ProsperityChanceForHarvesting = sFRaceFactionCityConfig.ProsperityChanceForHarvesting;
        this.ProsperityGainedForHarvesting = sFRaceFactionCityConfig.ProsperityGainedForHarvesting;
        this.MinimumUnspentProsperityForBuildingCheck = sFRaceFactionCityConfig.MinimumUnspentProsperityForBuildingCheck;
        this.ProsperityCostMultiplier = sFRaceFactionCityConfig.ProsperityCostMultiplier;
        this.ProsperityMilestoneInterval = sFRaceFactionCityConfig.ProsperityMilestoneInterval;
        this.AnnounceProsperityMilestones = sFRaceFactionCityConfig.AnnounceProsperityMilestones;
        this.AnnounceStructuresBuilt = sFRaceFactionCityConfig.AnnounceStructuresBuilt;
        this.ProsperityLossForGuardTowerDisable = sFRaceFactionCityConfig.ProsperityLossForGuardTowerDisable;
        this.MonsterKillProsperityRewardThresholds = ner.dwb(sFRaceFactionCityConfig.MonsterKillProsperityRewardThresholds.size());
        for (Object object : sFRaceFactionCityConfig.MonsterKillProsperityRewardThresholds) {
            this.MonsterKillProsperityRewardThresholds.add(((SFMonsterKillProsperityRewardThresholdConfig)object).copy());
        }
        Collections.sort(this.MonsterKillProsperityRewardThresholds, new bmu(this));
        this.FactionStoneBindLostRelocateCampPositionRange = sFRaceFactionCityConfig.FactionStoneBindLostRelocateCampPositionRange;
    }

    public boolean isMasteryCraftingAllowed() {
        return this.MasteryCraftingAllowed;
    }

    public boolean isPortalChambersAllowed() {
        return this.PortalChambersAllowed;
    }

    public boolean isMarketAllowed() {
        return this.MarketAllowed;
    }

    public boolean isResourceNodesAllowed() {
        return this.ResourceNodesAllowed;
    }

    public int getUseBankAlignmentRequirement() {
        return this.UseBankAlignmentRequirement;
    }

    public int getUseMarketAlignmentRequirement() {
        return this.UseMarketAlignmentRequirement;
    }

    public int getBindToBindStoneAlignmentRequirement() {
        return this.BindToBindStoneAlignmentRequirement;
    }

    public int getOpenGateAlignmentRequirement() {
        return this.OpenGateAlignmentRequirement;
    }

    public int getCloseGateAlignmentRequirement() {
        return this.CloseGateAlignmentRequirement;
    }

    public int getPlaceObeliskAlignmentRequirement() {
        return this.PlaceObeliskAlignmentRequirement;
    }

    public float getCityTowerRegeneration() {
        return this.CityTowerRegeneration;
    }

    public float getHamletTowerRegeneration() {
        return this.HamletTowerRegeneration;
    }

    public int getBindStoneVulnerabilityCountdown() {
        return this.BindStoneVulnerabilityCountdown;
    }

    public int getTowerRestorationCountdown() {
        return this.TowerRestorationCountdown;
    }

    public boolean isHealBindStoneOnGuardTowersRestored() {
        return this.HealBindStoneOnGuardTowersRestored;
    }

    public List getVulnerableTimeRangeConfigs() {
        return this.VulnerableTimeRanges;
    }

    public long getPostTakeOverProtectionPeriodSeconds() {
        return this.PostTakeOverProtectionPeriodSeconds;
    }

    public int getTowerDamageNotificationCooldownSeconds() {
        return this.TowerDamageNotificationCooldownSeconds;
    }

    public List getTowerDamageNotificationThresholds() {
        return this.TowerDamageNotificationThresholds;
    }

    public int getChallengeDamageEventExpirationThresholdSeconds() {
        return this.ChallengeDamageEventExpirationThresholdSeconds;
    }

    public int getChallengeDamageLogEndGracePeriodSeconds() {
        return this.ChallengeDamageLogEndGracePeriodSeconds;
    }

    public int getProsperityRange() {
        return this.ProsperityRange;
    }

    public float getProsperityChanceForHarvesting() {
        return this.ProsperityChanceForHarvesting;
    }

    public float getProsperityGainedForHarvesting() {
        return this.ProsperityGainedForHarvesting;
    }

    public float getMinimumUnspentProsperityForBuildingCheck() {
        return this.MinimumUnspentProsperityForBuildingCheck;
    }

    public float getProsperityMilestoneInterval() {
        return this.ProsperityMilestoneInterval;
    }

    public boolean isAnnounceProsperityMilestones() {
        return this.AnnounceProsperityMilestones;
    }

    public boolean isAnnounceStructuresBuilt() {
        return this.AnnounceStructuresBuilt;
    }

    public float getProsperityCostMultiplier() {
        return this.ProsperityCostMultiplier;
    }

    public float getProsperityLossForGuardTowerDisable() {
        return this.ProsperityLossForGuardTowerDisable;
    }

    public float getFactionStoneBindLostRelocateCampPositionRange() {
        return this.FactionStoneBindLostRelocateCampPositionRange;
    }

    public String toString() {
        return "SFRaceFactionCityConfig{MasteryCraftingAllowed=" + this.MasteryCraftingAllowed + ", PortalChambersAllowed=" + this.PortalChambersAllowed + ", MarketAllowed=" + this.MarketAllowed + ", ResourceNodesAllowed=" + this.ResourceNodesAllowed + ", UseBankAlignmentRequirement=" + this.UseBankAlignmentRequirement + ", UseMarketAlignmentRequirement=" + this.UseMarketAlignmentRequirement + ", BindToBindStoneAlignmentRequirement=" + this.BindToBindStoneAlignmentRequirement + ", OpenGateAlignmentRequirement=" + this.OpenGateAlignmentRequirement + ", CloseGateAlignmentRequirement=" + this.CloseGateAlignmentRequirement + ", PlaceObeliskAlignmentRequirement=" + this.PlaceObeliskAlignmentRequirement + ", CityTowerRegeneration=" + this.CityTowerRegeneration + ", HamletTowerRegeneration=" + this.HamletTowerRegeneration + ", BindStoneVulnerabilityCountdown=" + this.BindStoneVulnerabilityCountdown + ", TowerRestorationCountdown=" + this.TowerRestorationCountdown + ", HealBindStoneOnGuardTowersRestored=" + this.HealBindStoneOnGuardTowersRestored + ", TowerDamageNotificationCooldownSeconds=" + this.TowerDamageNotificationCooldownSeconds + ", TowerDamageNotificationThresholds=" + String.valueOf(this.TowerDamageNotificationThresholds) + ", VulnerableTimeRanges=" + String.valueOf(this.VulnerableTimeRanges) + ", PostTakeOverProtectionPeriodSeconds=" + this.PostTakeOverProtectionPeriodSeconds + ", ChallengeDamageEventExpirationThresholdSeconds=" + this.ChallengeDamageEventExpirationThresholdSeconds + ", ChallengeDamageLogEndGracePeriodSeconds=" + this.ChallengeDamageLogEndGracePeriodSeconds + ", ProsperityRange=" + this.ProsperityRange + ", ProsperityChanceForHarvesting=" + this.ProsperityChanceForHarvesting + ", ProsperityGainedForHarvesting=" + this.ProsperityGainedForHarvesting + ", MinimumUnspentProsperityForBuildingCheck=" + this.MinimumUnspentProsperityForBuildingCheck + ", ProsperityCostMultiplier=" + this.ProsperityCostMultiplier + ", ProsperityMilestoneInterval=" + this.ProsperityMilestoneInterval + ", AnnounceProsperityMilestones=" + this.AnnounceProsperityMilestones + ", AnnounceStructuresBuilt=" + this.AnnounceStructuresBuilt + ", ProsperityLossForGuardTowerDisable=" + this.ProsperityLossForGuardTowerDisable + ", MonsterKillProsperityRewardThresholds=" + this.monsterKillProsperityRewardThresholdsToString() + ", FactionStoneBindLostRelocateCampPositionRange=" + this.FactionStoneBindLostRelocateCampPositionRange + "}";
    }

    private String monsterKillProsperityRewardThresholdsToString() {
        StringBuilder stringBuilder = new StringBuilder("");
        for (SFMonsterKillProsperityRewardThresholdConfig sFMonsterKillProsperityRewardThresholdConfig : this.MonsterKillProsperityRewardThresholds) {
            stringBuilder.append("\n[Minimum HP: ");
            stringBuilder.append(sFMonsterKillProsperityRewardThresholdConfig.getMinimumHp());
            stringBuilder.append(" Reward: ");
            stringBuilder.append(sFMonsterKillProsperityRewardThresholdConfig.getProsperityReward());
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }

    public List buildSortedVulnerableTimeRanges() {
        ArrayList arrayList = ner.dwb(this.getVulnerableTimeRangeConfigs().size() + 1);
        bmw bmw2 = null;
        for (SFTimeRangeConfig sFTimeRangeConfig : this.getVulnerableTimeRangeConfigs()) {
            bmw bmw3 = sFTimeRangeConfig.buildTimeRange();
            if (bmw3.eco()) {
                bmw3 = bmw3.ecp();
            } else if (bmw3.ecn()) {
                bmw2 = bmw3;
            }
            arrayList.add(bmw3);
        }
        if (bmw2 != null) {
            arrayList.add(bmw2.ecp());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public float getProsperityRewardForMonsterByHp(float f) {
        for (SFMonsterKillProsperityRewardThresholdConfig sFMonsterKillProsperityRewardThresholdConfig : this.MonsterKillProsperityRewardThresholds) {
            if (!(f >= sFMonsterKillProsperityRewardThresholdConfig.getMinimumHp())) continue;
            return sFMonsterKillProsperityRewardThresholdConfig.getProsperityReward();
        }
        return 0.0f;
    }
}

