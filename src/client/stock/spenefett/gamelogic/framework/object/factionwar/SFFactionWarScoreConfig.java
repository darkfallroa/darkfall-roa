// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.factionwar;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.Arrays;

@XStreamAlias(value="Config")
public class SFFactionWarScoreConfig {
    private boolean Enabled = false;
    private int KillPoints = 100;
    private int AssistPoints = 40;
    private float CapitalTileMultiplier = 1.0f;
    private boolean ScoreKillsOnLawlessTiles = false;
    private int RepeatVictimWindowSeconds = 3600;
    private float RepeatVictimDecay = 0.5f;
    private int RepeatVictimMaxScoredKills = 4;
    private int VictimDecayWindowSeconds = 1800;
    private float VictimDecay = 0.75f;
    private int VictimMaxScoredDeaths = 6;
    private int VictimDecayExcludeRecentSeconds = 5;
    private int SiegeCapturePool = 5000;
    private float SiegeCaptureDamageShare = 0.5f;
    private int SiegeCapturePerPlayerCap = 1000;
    private int SiegeDefendPoolTowers = 1000;
    private int SiegeDefendPoolCountdown = 2000;
    private int SiegeDefendPoolStone = 3000;
    private int SiegeDefendPerPlayerCap = 500;
    private int GlyphCapturePoints = 150;
    private int GlyphDefendPoints = 150;
    private int GlyphScoredOutcomesPerAlliancePerDay = 2;
    private int GlyphHarvestPoints = 200;
    private int PointsConversionRate = 10;
    private int[] RankThresholds = new int[]{500, 1500, 3500, 7000, 12000, 20000, 32000, 50000, 75000, 110000};
    private String[] AlfarRankTitles = new String[]{"the Nagast Initiate", "the Shade", "the Nightblade", "the Veiled Knife", "the Scourgebearer", "the Dread Herald", "the Hand of Nagast", "the Nightlord", "the Voice of Nagast", "the Scourge Eternal"};
    private String[] WolfRankTitles = new String[]{"the Raider Whelp", "the Plunderer", "the Blooded", "the Skullsplitter", "the Warhowl", "the Pack Reaver", "the Bloodchief", "the Warbringer", "the Great Ravager", "the Savage Eternal"};
    private String[] HumanRankTitles = new String[]{"the Trinity Recruit", "the Sworn", "the Shieldbearer", "the Lawbringer", "the Oathkeeper", "the Knight of the Trinity", "the Justicar", "the Champion of the Trinity", "the Warden of the Trinity", "the Righteous Eternal"};
    private int RankCheckIntervalSeconds = 300;

    public void copy(SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        this.Enabled = sFFactionWarScoreConfig.Enabled;
        this.KillPoints = sFFactionWarScoreConfig.KillPoints;
        this.AssistPoints = sFFactionWarScoreConfig.AssistPoints;
        this.CapitalTileMultiplier = sFFactionWarScoreConfig.CapitalTileMultiplier;
        this.ScoreKillsOnLawlessTiles = sFFactionWarScoreConfig.ScoreKillsOnLawlessTiles;
        this.RepeatVictimWindowSeconds = sFFactionWarScoreConfig.RepeatVictimWindowSeconds;
        this.RepeatVictimDecay = sFFactionWarScoreConfig.RepeatVictimDecay;
        this.RepeatVictimMaxScoredKills = sFFactionWarScoreConfig.RepeatVictimMaxScoredKills;
        this.VictimDecayWindowSeconds = sFFactionWarScoreConfig.VictimDecayWindowSeconds;
        this.VictimDecay = sFFactionWarScoreConfig.VictimDecay;
        this.VictimMaxScoredDeaths = sFFactionWarScoreConfig.VictimMaxScoredDeaths;
        this.VictimDecayExcludeRecentSeconds = sFFactionWarScoreConfig.VictimDecayExcludeRecentSeconds;
        this.SiegeCapturePool = sFFactionWarScoreConfig.SiegeCapturePool;
        this.SiegeCaptureDamageShare = sFFactionWarScoreConfig.SiegeCaptureDamageShare;
        this.SiegeCapturePerPlayerCap = sFFactionWarScoreConfig.SiegeCapturePerPlayerCap;
        this.SiegeDefendPoolTowers = sFFactionWarScoreConfig.SiegeDefendPoolTowers;
        this.SiegeDefendPoolCountdown = sFFactionWarScoreConfig.SiegeDefendPoolCountdown;
        this.SiegeDefendPoolStone = sFFactionWarScoreConfig.SiegeDefendPoolStone;
        this.SiegeDefendPerPlayerCap = sFFactionWarScoreConfig.SiegeDefendPerPlayerCap;
        this.GlyphCapturePoints = sFFactionWarScoreConfig.GlyphCapturePoints;
        this.GlyphDefendPoints = sFFactionWarScoreConfig.GlyphDefendPoints;
        this.GlyphScoredOutcomesPerAlliancePerDay = sFFactionWarScoreConfig.GlyphScoredOutcomesPerAlliancePerDay;
        this.GlyphHarvestPoints = sFFactionWarScoreConfig.GlyphHarvestPoints;
        this.PointsConversionRate = sFFactionWarScoreConfig.PointsConversionRate;
        this.RankThresholds = sFFactionWarScoreConfig.RankThresholds == null ? null : (int[])sFFactionWarScoreConfig.RankThresholds.clone();
        this.AlfarRankTitles = sFFactionWarScoreConfig.AlfarRankTitles == null ? null : (String[])sFFactionWarScoreConfig.AlfarRankTitles.clone();
        this.WolfRankTitles = sFFactionWarScoreConfig.WolfRankTitles == null ? null : (String[])sFFactionWarScoreConfig.WolfRankTitles.clone();
        this.HumanRankTitles = sFFactionWarScoreConfig.HumanRankTitles == null ? null : (String[])sFFactionWarScoreConfig.HumanRankTitles.clone();
        this.RankCheckIntervalSeconds = sFFactionWarScoreConfig.RankCheckIntervalSeconds;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public int getKillPoints() {
        return this.KillPoints;
    }

    public int getAssistPoints() {
        return this.AssistPoints;
    }

    public float getCapitalTileMultiplier() {
        return this.CapitalTileMultiplier;
    }

    public boolean isScoreKillsOnLawlessTiles() {
        return this.ScoreKillsOnLawlessTiles;
    }

    public int getRepeatVictimWindowSeconds() {
        return this.RepeatVictimWindowSeconds;
    }

    public float getRepeatVictimDecay() {
        return this.RepeatVictimDecay;
    }

    public int getRepeatVictimMaxScoredKills() {
        return this.RepeatVictimMaxScoredKills;
    }

    public int getVictimDecayWindowSeconds() {
        return this.VictimDecayWindowSeconds;
    }

    public float getVictimDecay() {
        return this.VictimDecay;
    }

    public int getVictimMaxScoredDeaths() {
        return this.VictimMaxScoredDeaths;
    }

    public int getVictimDecayExcludeRecentSeconds() {
        return this.VictimDecayExcludeRecentSeconds;
    }

    public int getSiegeCapturePool() {
        return this.SiegeCapturePool;
    }

    public float getSiegeCaptureDamageShare() {
        return this.SiegeCaptureDamageShare;
    }

    public int getSiegeCapturePerPlayerCap() {
        return this.SiegeCapturePerPlayerCap;
    }

    public int getSiegeDefendPoolTowers() {
        return this.SiegeDefendPoolTowers;
    }

    public int getSiegeDefendPoolCountdown() {
        return this.SiegeDefendPoolCountdown;
    }

    public int getSiegeDefendPoolStone() {
        return this.SiegeDefendPoolStone;
    }

    public int getSiegeDefendPerPlayerCap() {
        return this.SiegeDefendPerPlayerCap;
    }

    public int getGlyphCapturePoints() {
        return this.GlyphCapturePoints;
    }

    public int getGlyphDefendPoints() {
        return this.GlyphDefendPoints;
    }

    public int getGlyphScoredOutcomesPerAlliancePerDay() {
        return this.GlyphScoredOutcomesPerAlliancePerDay;
    }

    public int getGlyphHarvestPoints() {
        return this.GlyphHarvestPoints;
    }

    public int getPointsConversionRate() {
        return this.PointsConversionRate;
    }

    public int[] getRankThresholds() {
        return this.RankThresholds;
    }

    public String[] getAlfarRankTitles() {
        return this.AlfarRankTitles;
    }

    public String[] getWolfRankTitles() {
        return this.WolfRankTitles;
    }

    public String[] getHumanRankTitles() {
        return this.HumanRankTitles;
    }

    public int getRankCheckIntervalSeconds() {
        return this.RankCheckIntervalSeconds;
    }

    public String toString() {
        return "SFFactionWarScoreConfig{Enabled=" + this.Enabled + ", KillPoints=" + this.KillPoints + ", AssistPoints=" + this.AssistPoints + ", CapitalTileMultiplier=" + this.CapitalTileMultiplier + ", ScoreKillsOnLawlessTiles=" + this.ScoreKillsOnLawlessTiles + ", RepeatVictimWindowSeconds=" + this.RepeatVictimWindowSeconds + ", RepeatVictimDecay=" + this.RepeatVictimDecay + ", RepeatVictimMaxScoredKills=" + this.RepeatVictimMaxScoredKills + ", VictimDecayWindowSeconds=" + this.VictimDecayWindowSeconds + ", VictimDecay=" + this.VictimDecay + ", VictimMaxScoredDeaths=" + this.VictimMaxScoredDeaths + ", VictimDecayExcludeRecentSeconds=" + this.VictimDecayExcludeRecentSeconds + ", SiegeCapturePool=" + this.SiegeCapturePool + ", SiegeCaptureDamageShare=" + this.SiegeCaptureDamageShare + ", SiegeCapturePerPlayerCap=" + this.SiegeCapturePerPlayerCap + ", SiegeDefendPoolTowers=" + this.SiegeDefendPoolTowers + ", SiegeDefendPoolCountdown=" + this.SiegeDefendPoolCountdown + ", SiegeDefendPoolStone=" + this.SiegeDefendPoolStone + ", SiegeDefendPerPlayerCap=" + this.SiegeDefendPerPlayerCap + ", GlyphCapturePoints=" + this.GlyphCapturePoints + ", GlyphDefendPoints=" + this.GlyphDefendPoints + ", GlyphScoredOutcomesPerAlliancePerDay=" + this.GlyphScoredOutcomesPerAlliancePerDay + ", GlyphHarvestPoints=" + this.GlyphHarvestPoints + ", PointsConversionRate=" + this.PointsConversionRate + ", RankThresholds=" + Arrays.toString(this.RankThresholds) + ", AlfarRankTitles=" + Arrays.toString(this.AlfarRankTitles) + ", WolfRankTitles=" + Arrays.toString(this.WolfRankTitles) + ", HumanRankTitles=" + Arrays.toString(this.HumanRankTitles) + ", RankCheckIntervalSeconds=" + this.RankCheckIntervalSeconds + "}";
    }
}

