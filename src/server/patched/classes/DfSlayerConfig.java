// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class DfSlayerConfig {
    private boolean SystemEnabled = false;
    private boolean DevFeedback = false;
    private String XpTable = "";
    private float SlayerPointsPerHp = 0.01f;
    public static final boolean POINTS_BY_KILL_HEALTH = true;
    private String PointsByTier = "4,14,32,58,100";
    private String TurnInMasteryMpByTier = "2000,10000,35000,90000,250000";
    private String CacheResourceByTier = "";
    private String ContractResourceByTier = "";
    private String CacheRollsByTier = "3,4,5,6,8";
    private String TalismanOddsByTier = "0.10:900,90,10,0,0;0.25:780,190,29,1,0;0.45:600,320,76,4,0;0.70:420,400,165,15,0;1.0:220,460,280,38,2";
    private float StreakCacheBonusPerCompletion = 0.0f;
    private float StreakCacheBonusCap = 0.0f;
    private int ChampionCacheEveryStreak = 0;
    private float StreakMilestonePointBonus = 0.0f;
    private int CacheKeyPointCost = 10000;
    private int MasteryOrbPointCost = 3000;
    private int AncientOrbPointCost = 12000;
    private String SlotPointCosts = "1500,5000";
    private String TalismanSlotPointCosts = "6000,15000";
    private String TalismanSlotLevels = "50,75";
    private String TalismanStackWeights = "1,0.5,0.25";
    private String TalismanStackCapMultiplier = "1.5";
    private String AnywherePointsBonus = "0.3";
    public static final String DEFAULT_CONTRACT_RARITY_ODDS_BY_RANK = "10,4,0.5;12,5,0.75;14,6.5,1;16,8,1.5;18,10,2";
    public static final String DEFAULT_CONTRACT_RARITY_KILL_MULTIPLIERS = "1,1.15,1.25,1.5";
    public static final String DEFAULT_CONTRACT_RARITY_XP_MULTIPLIERS = "1,1.5,2,3.5";
    public static final String DEFAULT_CONTRACT_RARITY_POINTS_MULTIPLIERS = "1,1.5,2,3.5";
    public static final String DEFAULT_CONTRACT_RARITY_TALISMAN_BAND_SHIFT = "0,0,1,2";
    public static final String DEFAULT_CONTRACT_RARITY_TALISMAN_ROLLS = "1,2,2,2";
    public static final String DEFAULT_CONTRACT_RARITY_SINGLE_KILLS_AT_OR_BELOW = "2";
    public static final String DEFAULT_CONTRACT_IMMACULATE_CHANCE_BY_BAND = "0,0,0,0;0,0,0,0;0,0,0,0;0,0.5,2,10;0.2,1,5,100";
    private String ContractRarityEnabled = "false";
    private String ContractRarityOddsByRank = "10,4,0.5;12,5,0.75;14,6.5,1;16,8,1.5;18,10,2";
    private String ContractRarityKillMultipliers = "1,1.15,1.25,1.5";
    private String ContractRarityXpMultipliers = "1,1.5,2,3.5";
    private String ContractRarityPointsMultipliers = "1,1.5,2,3.5";
    private String ContractRarityTalismanBandShift = "0,0,1,2";
    private String ContractRarityTalismanRolls = "1,2,2,2";
    private String ContractImmaculateChanceByBand = "0,0,0,0;0,0,0,0;0,0,0,0;0,0.5,2,10;0.2,1,5,100";
    private String ContractRaritySingleKillsAtOrBelow = "2";
    private transient float[][] ParsedRarityOdds = null;
    private transient float[] ParsedRarityKillMult = null;
    private transient float[] ParsedRarityXpMult = null;
    private transient float[] ParsedRarityPointsMult = null;
    private transient float[] ParsedRarityBandShift = null;
    private transient float[] ParsedRarityTalismanRolls = null;
    private transient float[][] ParsedImmaculateChance = null;
    private transient Integer ParsedRaritySingleKills = null;
    public static final String DEFAULT_CONTRACT_STAGE_KILLS = "10,25,50,100";
    public static final String DEFAULT_CONTRACT_STAGE_PAY = "1,2.5,5,10";
    public static final String DEFAULT_CONTRACT_SINGLE_HAND_IN = "89,27,120,133";
    public static final String DEFAULT_CONTRACT_STAGE_LADDERS = "";
    public static final int MAX_LADDER_STAGES = 4;
    public static final String DEFAULT_CONTRACT_RARITY_STAGED_MULTIPLIERS = "1,1.3,1.6,2.33";
    public static final String DEFAULT_CONTRACT_STAGE_REWARDS_FROM_STAGE = "2";
    private String ContractStagesEnabled = "false";
    private String ContractStageKills = "10,25,50,100";
    private String ContractStagePay = "1,2.5,5,10";
    private String ContractSingleHandIn = "89,27,120,133";
    private String ContractStageLadders = "";
    private String ContractRarityStagedMultipliers = "1,1.3,1.6,2.33";
    private String ContractStageRewardsFromStage = "2";
    private transient DfSlayerRNU ParsedStages = null;
    private transient Map ParsedStageLadders = null;
    private transient Set ParsedSingleHandIn = null;
    private transient float[] ParsedRarityStagedMult = null;
    private transient Integer ParsedStageRewardsFrom = null;
    public static final String DEFAULT_CONTRACT_HANDIN_XP_STAGE_BONUS = "1,1,1,1";
    public static final String DEFAULT_CONTRACT_HANDIN_XP_SINGLE_BONUS = "1.0";
    public static final String DEFAULT_CONTRACT_HANDIN_XP_RARITY_STAGED = "1,1.2,1.4,1.54";
    public static final String DEFAULT_CONTRACT_HANDIN_XP_RARITY_SINGLE = "1,1.3,1.6,2.0";
    public static final String DEFAULT_CONTRACT_HANDIN_XP_CAP = "2.0";
    public static final String DEFAULT_CONTRACT_HANDIN_XP_BAND_CEILING = "1500,3000,5000,8000,12600";
    private String ContractHandinXpStageBonus = "1,1,1,1";
    private String ContractHandinXpSingleBonus = "1.0";
    private String ContractHandinXpRarityStaged = "1,1.2,1.4,1.54";
    private String ContractHandinXpRaritySingle = "1,1.3,1.6,2.0";
    private String ContractHandinXpCap = "2.0";
    private String ContractHandinXpBandCeiling = "1500,3000,5000,8000,12600";
    private String ContractHandinXpLiveRate = null;
    private transient Map ParsedHandinXpLiveRate = null;
    private transient boolean ParsedHandinXpLiveRateDone = false;
    private transient float[] ParsedHandinXpStageBonus = null;
    private transient float[] ParsedHandinXpSingleBonus = null;
    private transient float[] ParsedHandinXpRarityStaged = null;
    private transient float[] ParsedHandinXpRaritySingle = null;
    private transient float[] ParsedHandinXpCap = null;
    private transient int[] ParsedHandinXpBandCeiling = null;
    private String GuideEnabled = "true";
    private String GuideTaskId = "1";
    private String GuideKills = "15";
    private String GuideTalismanTier = "1";
    private String GuideRewardPoints = "500";
    private String TalismanStackCaps = "0|25;2|25;12|5;15|54;17|3;18|5;19|6;20|54;23|2;24|54;26|4;27|5;29|54;60|15;61|8;62|27";
    private String TalismanUniqueStats = "15;16;17;19;23;24;26;27;29";
    public static final String DEFAULT_SLAYER_XP_PER_HP = "0.02";
    public static final String DEFAULT_CONTRACT_XP_BY_LEDGER = "40,105,360,1150,1620";
    private String SlayerXpPerHp = "0.02";
    private String ContractXpByLedger = "40,105,360,1150,1620";
    private transient float ParsedSlayerXpPerHp = -1.0f;
    private transient int[] ParsedContractXpByLedger = null;
    private float AssistKillCredit = 0.5f;
    private float CancelCooldownMinutes = 30.0f;
    private int CancelGoldFee = 0;
    private String Tasks = "";
    private String RewardRows = "";
    private String LevelBonuses = "";
    private String TalismanBands = "";
    private String TalismanStatRules = "";
    private String ChestTalismanOdds = "";
    private String ChestTalismanTiers = "4,5";
    private String CampReach = "";
    private transient Map ParsedCamps = null;
    private String BoardReach = "";
    private transient Map ParsedBoards = null;
    public static final String BOARD_KEY_PREFIX = "city-";
    private String QuarrySpawns = "";
    private transient DfSlayerROD ParsedQuarryRoutes = null;
    private transient int[] ParsedXpTable = null;
    private transient int[] ParsedPointsByTier = null;
    private transient int[] ParsedTurnInMpByTier = null;
    private transient String[] ParsedCacheByTier = null;
    private transient String[] ParsedContractByTier = null;
    private transient int[] ParsedCacheRollsByTier = null;
    private transient DfSlayerROF[] ParsedTasks = null;
    private transient float[][] ParsedLevelBonusTotals = null;
    private transient float[][][] ParsedTalismanBands = null;
    private transient int[][] ParsedTalismanStatRules = null;
    private transient float[] ParsedStackWeights = null;
    private transient float[] ParsedStackCaps = null;
    private transient boolean[] ParsedUniqueStats = null;
    public static final int STAGE_TALISMAN_TOTAL = 1000;
    private static final float SWIFT_REACH_PERCENT = 100.0f;
    private transient Map CountedHealthMax = null;
    public static final float[] SLAYER_BAND_HEALTH_MAX = new float[]{150.0f, 300.0f, 400.0f, 1000.0f};
    private transient Map PricingHealth = null;

    public void copy(DfSlayerConfig dfSlayerConfig) {
        this.SystemEnabled = dfSlayerConfig.SystemEnabled;
        this.DevFeedback = dfSlayerConfig.DevFeedback;
        this.XpTable = dfSlayerConfig.XpTable;
        this.PointsByTier = dfSlayerConfig.PointsByTier;
        this.SlayerPointsPerHp = dfSlayerConfig.SlayerPointsPerHp;
        this.PricingHealth = null;
        this.CountedHealthMax = null;
        this.TurnInMasteryMpByTier = dfSlayerConfig.TurnInMasteryMpByTier;
        this.CacheResourceByTier = dfSlayerConfig.CacheResourceByTier;
        this.ContractResourceByTier = dfSlayerConfig.ContractResourceByTier;
        this.CacheRollsByTier = dfSlayerConfig.CacheRollsByTier;
        this.TalismanOddsByTier = dfSlayerConfig.TalismanOddsByTier;
        this.StreakCacheBonusPerCompletion = dfSlayerConfig.StreakCacheBonusPerCompletion;
        this.StreakCacheBonusCap = dfSlayerConfig.StreakCacheBonusCap;
        this.ChampionCacheEveryStreak = dfSlayerConfig.ChampionCacheEveryStreak;
        this.StreakMilestonePointBonus = dfSlayerConfig.StreakMilestonePointBonus;
        this.CacheKeyPointCost = dfSlayerConfig.CacheKeyPointCost;
        this.MasteryOrbPointCost = dfSlayerConfig.MasteryOrbPointCost;
        this.AncientOrbPointCost = dfSlayerConfig.AncientOrbPointCost;
        this.SlotPointCosts = dfSlayerConfig.SlotPointCosts;
        this.TalismanSlotPointCosts = dfSlayerConfig.TalismanSlotPointCosts;
        this.TalismanSlotLevels = dfSlayerConfig.TalismanSlotLevels;
        this.TalismanStackWeights = dfSlayerConfig.TalismanStackWeights;
        this.TalismanStackCapMultiplier = dfSlayerConfig.TalismanStackCapMultiplier;
        this.AnywherePointsBonus = dfSlayerConfig.AnywherePointsBonus;
        this.ContractRarityEnabled = dfSlayerConfig.ContractRarityEnabled;
        this.ContractRarityOddsByRank = dfSlayerConfig.ContractRarityOddsByRank;
        this.ContractRarityKillMultipliers = dfSlayerConfig.ContractRarityKillMultipliers;
        this.ContractRarityXpMultipliers = dfSlayerConfig.ContractRarityXpMultipliers;
        this.ContractRarityPointsMultipliers = dfSlayerConfig.ContractRarityPointsMultipliers;
        this.ContractRarityTalismanBandShift = dfSlayerConfig.ContractRarityTalismanBandShift;
        this.ContractRarityTalismanRolls = dfSlayerConfig.ContractRarityTalismanRolls;
        this.ContractImmaculateChanceByBand = dfSlayerConfig.ContractImmaculateChanceByBand;
        this.ContractRaritySingleKillsAtOrBelow = dfSlayerConfig.ContractRaritySingleKillsAtOrBelow;
        this.ParsedRarityOdds = null;
        this.ParsedRarityKillMult = null;
        this.ParsedRarityXpMult = null;
        this.ParsedRarityPointsMult = null;
        this.ParsedRarityBandShift = null;
        this.ParsedRarityTalismanRolls = null;
        this.ParsedImmaculateChance = null;
        this.ParsedRaritySingleKills = null;
        this.ContractStagesEnabled = dfSlayerConfig.ContractStagesEnabled;
        this.ContractStageKills = dfSlayerConfig.ContractStageKills;
        this.ContractStagePay = dfSlayerConfig.ContractStagePay;
        this.ContractSingleHandIn = dfSlayerConfig.ContractSingleHandIn;
        this.ContractStageLadders = dfSlayerConfig.ContractStageLadders;
        this.ContractRarityStagedMultipliers = dfSlayerConfig.ContractRarityStagedMultipliers;
        this.ContractStageRewardsFromStage = dfSlayerConfig.ContractStageRewardsFromStage;
        this.ParsedStages = null;
        this.ParsedStageLadders = null;
        this.ParsedSingleHandIn = null;
        this.ParsedRarityStagedMult = null;
        this.ParsedStageRewardsFrom = null;
        this.ContractHandinXpStageBonus = dfSlayerConfig.ContractHandinXpStageBonus;
        this.ContractHandinXpSingleBonus = dfSlayerConfig.ContractHandinXpSingleBonus;
        this.ContractHandinXpRarityStaged = dfSlayerConfig.ContractHandinXpRarityStaged;
        this.ContractHandinXpRaritySingle = dfSlayerConfig.ContractHandinXpRaritySingle;
        this.ContractHandinXpCap = dfSlayerConfig.ContractHandinXpCap;
        this.ContractHandinXpBandCeiling = dfSlayerConfig.ContractHandinXpBandCeiling;
        this.ContractHandinXpLiveRate = dfSlayerConfig.ContractHandinXpLiveRate;
        this.ParsedHandinXpLiveRate = null;
        this.ParsedHandinXpLiveRateDone = false;
        this.ParsedHandinXpStageBonus = null;
        this.ParsedHandinXpSingleBonus = null;
        this.ParsedHandinXpRarityStaged = null;
        this.ParsedHandinXpRaritySingle = null;
        this.ParsedHandinXpCap = null;
        this.ParsedHandinXpBandCeiling = null;
        this.TalismanStackCaps = dfSlayerConfig.TalismanStackCaps;
        this.TalismanUniqueStats = dfSlayerConfig.TalismanUniqueStats;
        this.ParsedUniqueStats = null;
        this.GuideEnabled = dfSlayerConfig.GuideEnabled;
        this.GuideTaskId = dfSlayerConfig.GuideTaskId;
        this.GuideKills = dfSlayerConfig.GuideKills;
        this.GuideTalismanTier = dfSlayerConfig.GuideTalismanTier;
        this.GuideRewardPoints = dfSlayerConfig.GuideRewardPoints;
        this.SlayerXpPerHp = dfSlayerConfig.SlayerXpPerHp;
        this.ContractXpByLedger = dfSlayerConfig.ContractXpByLedger;
        this.ParsedSlayerXpPerHp = -1.0f;
        this.ParsedContractXpByLedger = null;
        this.ParsedStackWeights = null;
        this.ParsedStackCaps = null;
        this.CampReach = dfSlayerConfig.CampReach;
        this.ParsedCamps = null;
        this.BoardReach = dfSlayerConfig.BoardReach;
        this.ParsedBoards = null;
        this.QuarrySpawns = dfSlayerConfig.QuarrySpawns;
        this.ParsedQuarryRoutes = null;
        this.AssistKillCredit = dfSlayerConfig.AssistKillCredit;
        this.CancelCooldownMinutes = dfSlayerConfig.CancelCooldownMinutes;
        this.CancelGoldFee = dfSlayerConfig.CancelGoldFee;
        this.Tasks = dfSlayerConfig.Tasks;
        this.RewardRows = dfSlayerConfig.RewardRows;
        this.LevelBonuses = dfSlayerConfig.LevelBonuses;
        this.TalismanBands = dfSlayerConfig.TalismanBands;
        this.TalismanStatRules = dfSlayerConfig.TalismanStatRules;
        this.ChestTalismanTiers = dfSlayerConfig.ChestTalismanTiers;
        this.ChestTalismanOdds = dfSlayerConfig.ChestTalismanOdds;
        this.ParsedXpTable = null;
        this.ParsedPointsByTier = null;
        this.ParsedTurnInMpByTier = null;
        this.ParsedCacheByTier = null;
        this.ParsedContractByTier = null;
        this.ParsedCacheRollsByTier = null;
        this.ParsedTasks = null;
        this.ParsedLevelBonusTotals = null;
        this.ParsedTalismanBands = null;
        this.ParsedTalismanStatRules = null;
    }

    public boolean isSystemEnabled() {
        return this.SystemEnabled;
    }

    public boolean isDevFeedback() {
        return this.DevFeedback;
    }

    public int getCacheKeyPointCost() {
        return this.CacheKeyPointCost;
    }

    public int getMasteryOrbPointCost() {
        return this.MasteryOrbPointCost;
    }

    public int getAncientOrbPointCost() {
        return this.AncientOrbPointCost;
    }

    public static int getSlayerBuyKind(int n) {
        if (n <= 0) {
            return -1;
        }
        if (n == DfSlayerResources.conk) {
            return 1;
        }
        if (n == DfSlayerResources.conl) {
            return 2;
        }
        if (n == DfSlayerResources.conm) {
            return 0;
        }
        if (n == DfSlayerResources.conn) {
            return 3;
        }
        if (n == DfSlayerResources.cono) {
            return 5;
        }
        if (n == DfSlayerResources.conp) {
            return -1;
        }
        return -1;
    }

    public static boolean isSoldForPoints(int n) {
        return DfSlayerConfig.getSlayerBuyKind(n) != -1;
    }

    public static boolean isUnlockToken(int n) {
        return n == 3 || n == 4 || n == 5;
    }

    public int getPointCost(int n, int n2, int n3, int n4) {
        switch (n) {
            case 1: {
                return Math.max(0, this.MasteryOrbPointCost);
            }
            case 2: {
                return Math.max(0, this.AncientOrbPointCost);
            }
            case 0: {
                return Math.max(0, this.CacheKeyPointCost);
            }
            case 3: {
                return this.getSlotPointCost(1 + Math.max(0, n2));
            }
            case 5: {
                return this.getTalismanSlotPointCost(n4);
            }
            case 4: {
                return (n3 & 1) != 0 ? 0 : 750;
            }
        }
        return 0;
    }

    public int getSlotPointCost(int n) {
        int[] nArray = DfSlayerConfig.parseIntCsv(this.SlotPointCosts);
        int n2 = n - 1;
        if (n2 < 0 || n2 >= nArray.length) {
            return 0;
        }
        return nArray[n2];
    }

    public float getAnywherePointsBonus() {
        try {
            return Math.max(0.0f, Float.parseFloat(this.AnywherePointsBonus == null ? "0" : this.AnywherePointsBonus.trim()));
        }
        catch (NumberFormatException numberFormatException) {
            return 0.0f;
        }
    }

    public boolean isContractRarityEnabled() {
        return this.ContractRarityEnabled != null && this.ContractRarityEnabled.trim().equalsIgnoreCase("true");
    }

    public float[] getContractRarityOdds(int n) {
        float[][] fArray = this.ParsedRarityOdds;
        if (fArray == null) {
            this.ParsedRarityOdds = fArray = DfSlayerConfig.parseFloatRows(this.ContractRarityOddsByRank, DEFAULT_CONTRACT_RARITY_ODDS_BY_RANK, 5, 3, 0.0f, "ContractRarityOddsByRank");
        }
        return fArray[Math.max(0, Math.min(fArray.length - 1, n))];
    }

    public int rollContractRarity(double d, int n) {
        double d2;
        double d3;
        if (!this.isContractRarityEnabled()) {
            return 0;
        }
        double d4 = d * 100.0;
        float[] fArray = this.getContractRarityOdds(DfSlayerRNV.ffd(n));
        double d5 = fArray[2];
        if (d4 < d5) {
            return 3;
        }
        d5 += (double)fArray[1];
        if (d4 < d3) {
            return 2;
        }
        d5 += (double)fArray[0];
        if (d4 < d2) {
            return 1;
        }
        return 0;
    }

    public float getContractRarityKillMultiplier(int n) {
        float[] fArray = this.ParsedRarityKillMult;
        if (fArray == null) {
            this.ParsedRarityKillMult = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityKillMultipliers, DEFAULT_CONTRACT_RARITY_KILL_MULTIPLIERS, 4, 0.0f, "ContractRarityKillMultipliers");
        }
        return fArray[DfSlayerRNV.ffe(n)];
    }

    public float getContractRarityXpMultiplier(int n) {
        float[] fArray = this.ParsedRarityXpMult;
        if (fArray == null) {
            this.ParsedRarityXpMult = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityXpMultipliers, "1,1.5,2,3.5", 4, 0.0f, "ContractRarityXpMultipliers");
        }
        return fArray[DfSlayerRNV.ffe(n)];
    }

    public float getContractRarityPointsMultiplier(int n) {
        float[] fArray = this.ParsedRarityPointsMult;
        if (fArray == null) {
            this.ParsedRarityPointsMult = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityPointsMultipliers, "1,1.5,2,3.5", 4, 0.0f, "ContractRarityPointsMultipliers");
        }
        return fArray[DfSlayerRNV.ffe(n)];
    }

    public int getContractKills(int n, int n2) {
        float f = this.getContractRarityKillMultiplier(n2);
        if (f == 1.0f) {
            return Math.max(1, n);
        }
        int n3 = (int)Math.ceil((double)n * (double)f - 1.0E-4);
        if (f > 1.0f) {
            n3 = Math.max(n + 1, n3);
        }
        return Math.max(1, n3);
    }

    public int getContractRaritySingleKillsAtOrBelow() {
        Integer n = this.ParsedRaritySingleKills;
        if (n == null) {
            int n2 = Integer.parseInt("2");
            String string = this.ContractRaritySingleKillsAtOrBelow;
            if (string != null && string.trim().length() > 0) {
                try {
                    n2 = Math.max(0, Integer.parseInt(string.trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractRaritySingleKillsAtOrBelow '" + string + "' is not a whole number - using " + n2));
                }
            }
            this.ParsedRaritySingleKills = n = Integer.valueOf(n2);
        }
        return n;
    }

    public boolean isSingleTurnIn(DfSlayerROF dfSlayerROF) {
        return dfSlayerROF != null && dfSlayerROF.cpar <= this.getContractRaritySingleKillsAtOrBelow();
    }

    public int getContractKills(DfSlayerROF dfSlayerROF, int n, int n2) {
        return this.isSingleTurnIn(dfSlayerROF) ? Math.max(1, n) : this.getContractKills(n, n2);
    }

    public static int applySwift(int n, float f) {
        if (f > 0.0f) {
            n = Math.round((float)n * Math.max(0.25f, 1.0f - f / 100.0f));
        }
        return Math.max(1, n);
    }

    public int contractKills(DfSlayerROF dfSlayerROF, int n, int n2, float f) {
        int n3 = DfSlayerConfig.applySwift(n, f);
        return this.getContractKills(dfSlayerROF, n3, n2);
    }

    public int getCommonKills(DfSlayerROF dfSlayerROF, int n, int n2) {
        if (DfSlayerRNV.ffe(n2) == 0) {
            return n;
        }
        int n3 = 1;
        int n4 = 1;
        while (n4 <= n) {
            int n5 = this.getContractKills(dfSlayerROF, n4, n2);
            if (n5 == n) {
                return n4;
            }
            if (n5 > n) break;
            n3 = n4++;
        }
        return n3;
    }

    public int applyContractRarityToPoints(int n, int n2) {
        float f = this.getContractRarityPointsMultiplier(n2);
        return f == 1.0f ? n : Math.round((float)n * f);
    }

    public int getContractTalismanBand(int n, int n2) {
        float[] fArray = this.ParsedRarityBandShift;
        if (fArray == null) {
            this.ParsedRarityBandShift = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityTalismanBandShift, DEFAULT_CONTRACT_RARITY_TALISMAN_BAND_SHIFT, 4, 0.0f, "ContractRarityTalismanBandShift");
        }
        return Math.max(1, Math.min(5, n + Math.round(fArray[DfSlayerRNV.ffe(n2)])));
    }

    public int getContractTalismanRolls(int n) {
        float[] fArray = this.ParsedRarityTalismanRolls;
        if (fArray == null) {
            this.ParsedRarityTalismanRolls = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityTalismanRolls, DEFAULT_CONTRACT_RARITY_TALISMAN_ROLLS, 4, 1.0f, "ContractRarityTalismanRolls");
        }
        return Math.max(1, Math.min(8, Math.round(fArray[DfSlayerRNV.ffe(n)])));
    }

    public float getContractImmaculateChance(int n, int n2) {
        float[][] fArray = this.ParsedImmaculateChance;
        if (fArray == null) {
            this.ParsedImmaculateChance = fArray = DfSlayerConfig.parseFloatRows(this.ContractImmaculateChanceByBand, DEFAULT_CONTRACT_IMMACULATE_CHANCE_BY_BAND, 5, 4, 0.0f, "ContractImmaculateChanceByBand");
        }
        if (n < 1 || n > fArray.length) {
            return 0.0f;
        }
        return Math.min(100.0f, fArray[n - 1][DfSlayerRNV.ffe(n2)]);
    }

    public float getHandInImmaculateChance(int n, int n2, int n3, float f) {
        if (n3 <= 0) {
            return this.getContractImmaculateChance(n, n2);
        }
        if (n != 5 || !(f > 0.0f)) {
            return 0.0f;
        }
        return this.getContractImmaculateChance(n, n2) * Math.min(1.0f, f);
    }

    public float getContractImmaculateShare(int n, int n2, int n3, boolean bl) {
        if (n3 <= 0) {
            return 1.0f;
        }
        int[] nArray = this.pricedLadder((int)n, (int)n2, (boolean)bl).cose;
        int n4 = nArray[nArray.length - 1];
        return n4 > 0 ? (float)nArray[Math.min(n3, nArray.length) - 1] / (float)n4 : 1.0f;
    }

    public boolean isTopBonusStage(int n) {
        return n >= 1 && n >= this.stages().cosg.length;
    }

    public int[] getTalismanBandWeights(int n) {
        String string = this.TalismanOddsByTier == null ? DEFAULT_CONTRACT_STAGE_LADDERS : this.TalismanOddsByTier;
        String[] stringArray = string.split(";");
        if (n < 1 || n > stringArray.length) {
            return null;
        }
        String[] stringArray2 = stringArray[n - 1].split(":");
        if (stringArray2.length != 2) {
            return null;
        }
        String[] stringArray3 = stringArray2[1].split(",");
        int[] nArray = new int[DfSlayerRNV.cosx.length - 1];
        for (int i = 0; i < nArray.length && i < stringArray3.length; ++i) {
            try {
                nArray[i] = Math.max(0, Integer.parseInt(stringArray3[i].trim()));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i] = 0;
            }
        }
        return nArray;
    }

    private double[] contractQualityWeights(int n, int n2, int n3, float f, int n4) {
        int[] nArray = this.getTalismanBandWeights(this.getContractTalismanBand(n, n2));
        if (nArray == null) {
            return null;
        }
        nArray[nArray.length - 1] = 0;
        if (n3 > 0) {
            return DfSlayerConfig.fillQualityWeights(nArray, f, n4);
        }
        double[] dArray = new double[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            dArray[i] = nArray[i];
        }
        return dArray;
    }

    public int rollContractTalismanTier(int n, int n2, boolean bl, DfSlayerRNS dfSlayerRNS) {
        return this.rollContractTalismanTier(n, n2, bl, 0, 1.0f, 1.0f, dfSlayerRNS);
    }

    public int rollContractTalismanTier(int n, int n2, boolean bl, int n3, float f, float f2, DfSlayerRNS dfSlayerRNS) {
        int n4;
        int n5;
        float f3 = this.getHandInImmaculateChance(n, n2, n3, f2) / 100.0f;
        int n6 = bl ? 2 : 1;
        for (n5 = 0; n5 < n6; ++n5) {
            if (!(f3 >= 1.0f || f3 > 0.0f && dfSlayerRNS.xha() < f3)) continue;
            return DfSlayerRNV.cosx.length - 1;
        }
        n5 = this.getContractTalismanRolls(n2) + (bl ? 1 : 0);
        double[] dArray = this.contractQualityWeights(n, n2, n3, f, n5);
        double d = 0.0;
        for (n4 = 0; dArray != null && n4 < dArray.length; ++n4) {
            d += dArray[n4];
        }
        if (!(d > 0.0)) {
            return 0;
        }
        if (n3 > 0) {
            n5 = 1;
        }
        n4 = 0;
        for (int i = 0; i < n5; ++i) {
            double d2 = (double)dfSlayerRNS.xha() * d;
            int n7 = 0;
            for (int j = 0; j < dArray.length; ++j) {
                double d3;
                if (!(dArray[j] > 0.0)) continue;
                n7 = j + 1;
                d2 -= dArray[j];
                if (d3 < 0.0) break;
            }
            n4 = Math.max(n4, n7);
        }
        return n4;
    }

    public int rollHandInTalismanTier(int n, int n2, boolean bl, int n3, int n4, int n5, boolean bl2, DfSlayerRNS dfSlayerRNS) {
        return this.rollContractTalismanTier(n, n2, bl, this.getContractBonusStage(n3, n4, n5), this.getContractTalismanKillFactor(n3, n4, n5, bl2), this.getContractImmaculateShare(n3, n4, n5, bl2), dfSlayerRNS);
    }

    public float[] getContractTalismanOdds(int n, int n2) {
        return this.getContractTalismanOdds(n, n2, 0, 1.0f, 1.0f);
    }

    public float[] getContractTalismanOdds(int n, int n2, int n3, float f, float f2) {
        int n4 = DfSlayerRNV.cosx.length - 1;
        float[] fArray = new float[n4];
        double d = Math.min(1.0, (double)this.getHandInImmaculateChance(n, n2, n3, f2) / 100.0);
        fArray[n4 - 1] = (float)d;
        int n5 = this.getContractTalismanRolls(n2);
        double[] dArray = this.contractQualityWeights(n, n2, n3, f, n5);
        double d2 = 0.0;
        for (int i = 0; dArray != null && i < dArray.length; ++i) {
            d2 += dArray[i];
        }
        if (!(d2 > 0.0)) {
            return fArray;
        }
        if (n3 > 0) {
            n5 = 1;
        }
        double d3 = 0.0;
        double d4 = 0.0;
        for (int i = 0; i < n4 - 1; ++i) {
            double d5 = Math.pow(Math.min(1.0, d4 += dArray[i] / d2), n5);
            fArray[i] = (float)((1.0 - d) * (d5 - d3));
            d3 = d5;
        }
        return fArray;
    }

    public float[] getHandInTalismanOdds(int n, int n2, int n3, int n4, int n5, boolean bl) {
        return this.getContractTalismanOdds(n, n2, this.getContractBonusStage(n3, n4, n5), this.getContractTalismanKillFactor(n3, n4, n5, bl), this.getContractImmaculateShare(n3, n4, n5, bl));
    }

    public boolean isContractStagesEnabled() {
        return this.ContractStagesEnabled != null && this.ContractStagesEnabled.trim().equalsIgnoreCase("true");
    }

    private DfSlayerRNU stages() {
        DfSlayerRNU dfSlayerRNU = this.ParsedStages;
        if (dfSlayerRNU == null) {
            String string;
            String string2 = this.ContractStageKills == null ? DEFAULT_CONTRACT_STAGE_KILLS : this.ContractStageKills;
            dfSlayerRNU = DfSlayerConfig.parseStageTable(string2, string = this.ContractStagePay == null ? DEFAULT_CONTRACT_STAGE_PAY : this.ContractStagePay);
            if (dfSlayerRNU == null) {
                dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractStageKills '" + string2 + "' and ContractStagePay '" + string + "' are not one valid set - using the defaults 10,25,50,100 / 1,2.5,5,10"));
                dfSlayerRNU = DfSlayerConfig.parseStageTable(DEFAULT_CONTRACT_STAGE_KILLS, DEFAULT_CONTRACT_STAGE_PAY);
            }
            this.ParsedStages = dfSlayerRNU;
        }
        return dfSlayerRNU;
    }

    private static DfSlayerRNU parseStageTable(String string, String string2) {
        String[] stringArray = string.split(",");
        String[] stringArray2 = string2.split(",");
        if (stringArray.length == 0 || stringArray.length != stringArray2.length) {
            return null;
        }
        int[] nArray = new int[stringArray.length];
        float[] fArray = new float[stringArray.length];
        try {
            for (int i = 0; i < stringArray.length; ++i) {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
                fArray[i] = Float.parseFloat(stringArray2[i].trim());
                if (nArray[i] >= 1 && (i <= 0 || nArray[i] > nArray[i - 1]) && fArray[i] > 0.0f && !Float.isInfinite(fArray[i])) continue;
                return null;
            }
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        return new DfSlayerRNU(nArray, fArray);
    }

    private DfSlayerRNT defaultLadder() {
        DfSlayerRNU dfSlayerRNU = this.stages();
        return new DfSlayerRNT(dfSlayerRNU.cosg, dfSlayerRNU.cosh);
    }

    private Map stageLadders() {
        Map map2 = this.ParsedStageLadders;
        if (map2 == null) {
            this.ParsedStageLadders = map2 = DfSlayerConfig.parseStageLadders(this.ContractStageLadders, this.stages(), true);
        }
        return map2;
    }

    private static Map parseStageLadders(String string, DfSlayerRNU dfSlayerRNU, boolean bl) {
        HashMap<Integer, DfSlayerRNT> hashMap = new HashMap<Integer, DfSlayerRNT>();
        if (string == null || string.trim().length() == 0) {
            return hashMap;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        int n = Math.min(4, dfSlayerRNU.cosg.length);
        for (String string2 : string.split(";")) {
            String string3 = string2.trim();
            if (string3.length() == 0) continue;
            String string4 = null;
            Integer n2 = null;
            int[] nArray = null;
            int n3 = string3.indexOf(58);
            if (n3 <= 0) {
                string4 = "is not id:kills";
            } else {
                try {
                    n2 = Integer.valueOf(string3.substring(0, n3).trim());
                    String[] stringArray = string3.substring(n3 + 1).split(",");
                    if (stringArray.length < 2 || stringArray.length > n) {
                        string4 = "names " + stringArray.length + " stages, not 2 to " + n;
                    } else {
                        nArray = new int[stringArray.length];
                        for (int i = 0; string4 == null && i < stringArray.length; ++i) {
                            nArray[i] = Integer.parseInt(stringArray[i].trim());
                            if (nArray[i] < 1) {
                                string4 = "has a kill count below 1";
                                continue;
                            }
                            if (i <= 0 || nArray[i] > nArray[i - 1]) continue;
                            string4 = "does not rise (" + nArray[i] + " after " + nArray[i - 1] + ")";
                        }
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    string4 = "is not whole numbers";
                }
            }
            if (string4 == null && (hashMap.containsKey(n2) || hashSet.contains(n2))) {
                hashMap.remove(n2);
                hashSet.add(n2);
                string4 = "names contract " + n2 + " twice - both skipped";
            }
            if (string4 != null) {
                if (!bl) continue;
                dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractStageLadders entry '" + string3 + "' " + string4 + " - that contract hands in on the default ladder"));
                continue;
            }
            hashMap.put(n2, new DfSlayerRNT(nArray, DfSlayerConfig.ladderPay(nArray, dfSlayerRNU.cosg, dfSlayerRNU.cosh)));
        }
        return hashMap;
    }

    private static float[] ladderPay(int[] nArray, int[] nArray2, float[] fArray) {
        float[] fArray2 = new float[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            int n = DfSlayerConfig.bonusStage(nArray.length, i + 1, nArray2.length) - 1;
            fArray2[i] = (long)nArray[i] * (long)nArray2[0] == (long)nArray2[n] * (long)nArray[0] ? fArray[n] : (float)((double)nArray[i] / (double)nArray[0] * (double)fArray[n] * (double)nArray2[0] / (double)nArray2[n]);
        }
        return fArray2;
    }

    public static int bonusStage(int n, int n2, int n3) {
        return n2 >= 1 && n2 == n ? Math.max(n2, n3) : n2;
    }

    public int getContractBonusStage(int n, int n2, int n3) {
        return DfSlayerConfig.bonusStage(this.getContractStageCount(n, n2), n3, this.stages().cosg.length);
    }

    private DfSlayerRNT postingLadder(int n) {
        DfSlayerRNT dfSlayerRNT = (DfSlayerRNT)this.stageLadders().get(n);
        return dfSlayerRNT != null ? dfSlayerRNT : this.defaultLadder();
    }

    private DfSlayerRNT heldLadder(int n, int n2) {
        DfSlayerRNT dfSlayerRNT = (DfSlayerRNT)this.stageLadders().get(n);
        if (dfSlayerRNT == null || n2 > 0 && n2 > dfSlayerRNT.cose[dfSlayerRNT.cose.length - 1]) {
            return this.defaultLadder();
        }
        return dfSlayerRNT;
    }

    private DfSlayerRNT pricedLadder(int n, int n2, boolean bl) {
        DfSlayerRNT dfSlayerRNT = this.heldLadder(n, n2);
        if (n2 <= 0) {
            return dfSlayerRNT;
        }
        int[] nArray = dfSlayerRNT.cose;
        if (bl && n2 <= nArray[nArray.length - 1] && n2 >= DfSlayerConfig.stagedTotal(nArray, 100.0f)) {
            return dfSlayerRNT;
        }
        int[] nArray2 = DfSlayerConfig.stageThresholds(nArray, n2);
        if (Arrays.equals(nArray2, nArray)) {
            return dfSlayerRNT;
        }
        DfSlayerRNU dfSlayerRNU = this.stages();
        return new DfSlayerRNT(nArray2, DfSlayerConfig.ladderPay(nArray2, dfSlayerRNU.cosg, dfSlayerRNU.cosh));
    }

    public int[] getContractStageKills() {
        return (int[])this.stages().cosg.clone();
    }

    public int[] getContractStageKills(int n) {
        return (int[])this.postingLadder((int)n).cose.clone();
    }

    public int getContractStageCount(int n, int n2) {
        return this.heldLadder((int)n, (int)n2).cose.length;
    }

    public float getContractStagePay(int n, int n2, int n3) {
        float[] fArray = this.heldLadder((int)n, (int)n2).cosf;
        return n3 >= 1 && n3 <= fArray.length ? fArray[n3 - 1] : 1.0f;
    }

    public float getContractTalismanKillFactor(int n, int n2, int n3, boolean bl) {
        if (n3 <= 0) {
            return 1.0f;
        }
        int[] nArray = this.pricedLadder((int)n, (int)n2, (boolean)bl).cose;
        int n4 = Math.min(n3, nArray.length);
        return nArray[0] > 0 ? (float)nArray[n4 - 1] / (float)nArray[0] : 1.0f;
    }

    public float getContractRarityStagedMultiplier(int n) {
        float[] fArray = this.ParsedRarityStagedMult;
        if (fArray == null) {
            this.ParsedRarityStagedMult = fArray = DfSlayerConfig.parseFloatList(this.ContractRarityStagedMultipliers, DEFAULT_CONTRACT_RARITY_STAGED_MULTIPLIERS, 4, 0.0f, "ContractRarityStagedMultipliers");
        }
        return fArray[DfSlayerRNV.ffe(n)];
    }

    public int applyContractRarityToStagedPay(int n, int n2) {
        float f = this.getContractRarityStagedMultiplier(n2);
        return f == 1.0f ? n : Math.round((float)n * f);
    }

    public int getContractHandInXp(DfSlayerROF dfSlayerROF, int n, int n2, int n3) {
        return this.getContractHandInXp(dfSlayerROF, n, n2, n3, 0, 0);
    }

    public int getContractHandInXp(DfSlayerROF dfSlayerROF, int n, int n2, int n3, int n4, int n5) {
        return this.getContractHandInXp(dfSlayerROF, n, n2, n3, n4, n5, 1.0f);
    }

    public int getContractHandInXp(DfSlayerROF dfSlayerROF, int n, int n2, int n3, int n4, int n5, float f) {
        if (dfSlayerROF == null || n <= 0) {
            return 0;
        }
        float f2 = this.getContractHandInXpBonus(n2, n3);
        double d = this.getHandInKillXp(dfSlayerROF, n, n4, n5);
        double d2 = f >= 1.0f ? (double)f : 1.0;
        long l = Math.round((double)this.getContractHandInXpCeiling(DfSlayerConfig.ceilingLedger(dfSlayerROF)) * d2);
        long l2 = Math.min(Math.max(0L, Math.round(d * (double)f2)), l);
        long l3 = Math.max(0L, Math.round((double)this.getContractHandInXpLiveRate(dfSlayerROF) * (double)n * (double)f2));
        if (n2 <= 0 && dfSlayerROF.jrv == this.getGuideTaskId()) {
            l3 = Math.max(l3, Math.round((double)this.getContractXp(dfSlayerROF) * (double)f2));
        }
        return (int)Math.min(Integer.MAX_VALUE, Math.max(l2, l3));
    }

    public float getContractHandInXpLiveRate(DfSlayerROF dfSlayerROF) {
        if (dfSlayerROF == null) {
            return 0.0f;
        }
        Map map2 = this.handinXpLiveRates();
        if (map2 == null) {
            return dfSlayerROF.cpaq > 0 ? (float)this.getContractXp(dfSlayerROF) / (float)dfSlayerROF.cpaq : 0.0f;
        }
        Float f = (Float)map2.get(dfSlayerROF.jrv);
        return f == null ? 0.0f : f.floatValue();
    }

    private Map handinXpLiveRates() {
        if (this.ParsedHandinXpLiveRateDone) {
            return this.ParsedHandinXpLiveRate;
        }
        HashMap<Integer, Float> hashMap = null;
        String string = this.ContractHandinXpLiveRate;
        if (string != null) {
            hashMap = new HashMap<Integer, Float>();
            for (String string2 : string.split(";")) {
                if (string2.trim().length() == 0) continue;
                String[] stringArray = string2.split(":");
                try {
                    if (stringArray.length != 2) {
                        throw new NumberFormatException("not id:rate");
                    }
                    float f = Float.parseFloat(stringArray[1].trim());
                    if (!(f >= 0.0f) || Float.isInfinite(f)) {
                        throw new NumberFormatException("not a rate of 0 or more");
                    }
                    hashMap.put(Integer.parseInt(stringArray[0].trim()), Float.valueOf(f));
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractHandinXpLiveRate entry '" + string2.trim() + "' is not id:rate (" + numberFormatException.getMessage() + ") - skipped, that contract has no old rate"));
                }
            }
        }
        this.ParsedHandinXpLiveRate = hashMap;
        this.ParsedHandinXpLiveRateDone = true;
        return hashMap;
    }

    private static int ceilingLedger(DfSlayerROF dfSlayerROF) {
        return dfSlayerROF.cpau == 0 ? dfSlayerROF.cpam : dfSlayerROF.cpau;
    }

    public int getContractHandInXpCeiling(int n) {
        int[] nArray = this.ParsedHandinXpBandCeiling;
        if (nArray == null) {
            this.ParsedHandinXpBandCeiling = nArray = DfSlayerConfig.parseBandCeiling(this.ContractHandinXpBandCeiling);
        }
        int n2 = Math.max(1, Math.min(5, n));
        return nArray[n2 - 1];
    }

    private static int[] parseBandCeiling(String string) {
        String[] stringArray = DEFAULT_CONTRACT_HANDIN_XP_BAND_CEILING.split(",");
        int n = 5;
        int[] nArray = new int[n];
        for (int i = 0; i < n; ++i) {
            nArray[i] = Integer.parseInt(stringArray[i].trim());
        }
        if (string == null || string.trim().length() == 0) {
            return nArray;
        }
        String[] stringArray2 = string.split(",");
        int[] nArray2 = new int[n];
        String string2 = stringArray2.length == n ? null : stringArray2.length + " entries, not " + n;
        for (int i = 0; string2 == null && i < n; ++i) {
            try {
                nArray2[i] = Integer.parseInt(stringArray2[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                string2 = "entry " + (i + 1) + " '" + stringArray2[i].trim() + "' is not a whole number";
                break;
            }
            if (nArray2[i] <= 0) {
                string2 = "entry " + (i + 1) + " is not above 0";
                continue;
            }
            if (i <= 0 || nArray2[i] > nArray2[i - 1]) continue;
            string2 = "it does not rise (entry " + (i + 1) + " " + nArray2[i] + " after " + nArray2[i - 1] + ")";
        }
        if (string2 == null) {
            return nArray2;
        }
        dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractHandinXpBandCeiling '" + string + "': " + string2 + " - using 1500,3000,5000,8000,12600"));
        return nArray;
    }

    public double getHandInKillXp(DfSlayerROF dfSlayerROF, int n, int n2, int n3) {
        if (dfSlayerROF == null || n <= 0) {
            return 0.0;
        }
        double d = this.getSlayerXpPerHp();
        double d2 = (double)this.getTargetPricingHealth(dfSlayerROF.cpap) * (double)n * d;
        if (n3 <= 0 || n2 <= 0) {
            return d2;
        }
        return Math.max(d2, (double)n3 * d * (double)n / (double)n2);
    }

    public int getStagedHandInXp(DfSlayerROF dfSlayerROF, int[] nArray, int n, int n2) {
        return this.getStagedHandInXp(dfSlayerROF, nArray, n, n2, 0, 0);
    }

    public int getStagedHandInXp(DfSlayerROF dfSlayerROF, int[] nArray, int n, int n2, int n3, int n4) {
        if (nArray == null || nArray.length == 0) {
            return 0;
        }
        int n5 = Math.max(1, Math.min(nArray.length, n));
        float f = nArray[0] > 0 ? (float)nArray[n5 - 1] / (float)nArray[0] : 1.0f;
        return this.getContractHandInXp(dfSlayerROF, nArray[n5 - 1], DfSlayerConfig.bonusStage(nArray.length, n5, this.stages().cosg.length), n2, n3, n4, f);
    }

    public float getContractHandInXpBonus(int n, int n2) {
        float f;
        float f2;
        int n3 = DfSlayerRNV.ffe(n2);
        if (n > 0) {
            float[] fArray = this.handinXpList(0);
            f2 = fArray[Math.min(n, fArray.length) - 1];
            f = this.handinXpList(2)[n3];
        } else {
            f2 = this.handinXpList(1)[0];
            f = this.handinXpList(3)[n3];
        }
        float f3 = this.handinXpList(4)[0];
        return Math.max(0.0f, Math.min(f3, f2 * f));
    }

    private float[] handinXpList(int n) {
        switch (n) {
            case 0: {
                float[] fArray = this.ParsedHandinXpStageBonus;
                if (fArray == null) {
                    int n2 = Math.max(DEFAULT_CONTRACT_HANDIN_XP_STAGE_BONUS.split(",").length, this.ContractHandinXpStageBonus == null ? 0 : this.ContractHandinXpStageBonus.split(",").length);
                    this.ParsedHandinXpStageBonus = fArray = DfSlayerConfig.parseFloatList(this.ContractHandinXpStageBonus, DEFAULT_CONTRACT_HANDIN_XP_STAGE_BONUS, n2, 0.0f, "ContractHandinXpStageBonus");
                }
                return fArray;
            }
            case 1: {
                float[] fArray = this.ParsedHandinXpSingleBonus;
                if (fArray == null) {
                    this.ParsedHandinXpSingleBonus = fArray = DfSlayerConfig.parseFloatList(this.ContractHandinXpSingleBonus, DEFAULT_CONTRACT_HANDIN_XP_SINGLE_BONUS, 1, 0.0f, "ContractHandinXpSingleBonus");
                }
                return fArray;
            }
            case 2: {
                float[] fArray = this.ParsedHandinXpRarityStaged;
                if (fArray == null) {
                    this.ParsedHandinXpRarityStaged = fArray = DfSlayerConfig.parseFloatList(this.ContractHandinXpRarityStaged, DEFAULT_CONTRACT_HANDIN_XP_RARITY_STAGED, 4, 0.0f, "ContractHandinXpRarityStaged");
                }
                return fArray;
            }
            case 3: {
                float[] fArray = this.ParsedHandinXpRaritySingle;
                if (fArray == null) {
                    this.ParsedHandinXpRaritySingle = fArray = DfSlayerConfig.parseFloatList(this.ContractHandinXpRaritySingle, DEFAULT_CONTRACT_HANDIN_XP_RARITY_SINGLE, 4, 0.0f, "ContractHandinXpRaritySingle");
                }
                return fArray;
            }
        }
        float[] fArray = this.ParsedHandinXpCap;
        if (fArray == null) {
            this.ParsedHandinXpCap = fArray = DfSlayerConfig.parseFloatList(this.ContractHandinXpCap, DEFAULT_CONTRACT_HANDIN_XP_CAP, 1, 0.0f, "ContractHandinXpCap");
        }
        return fArray;
    }

    public int getContractStageRewardsFromStage() {
        Integer n = this.ParsedStageRewardsFrom;
        if (n == null) {
            int n2 = Integer.parseInt("2");
            String string = this.ContractStageRewardsFromStage;
            if (string != null && string.trim().length() > 0) {
                try {
                    n2 = Math.max(1, Integer.parseInt(string.trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractStageRewardsFromStage '" + string + "' is not a whole number - using " + n2));
                }
            }
            this.ParsedStageRewardsFrom = n = Integer.valueOf(n2);
        }
        return n;
    }

    public boolean isContractStageFullReward(int n, int n2, int n3) {
        return n3 <= 0 || n3 >= this.getContractStageCount(n, n2) || n3 >= this.getContractStageRewardsFromStage();
    }

    public boolean isSingleHandInListed(int n) {
        HashSet<Integer> hashSet = this.ParsedSingleHandIn;
        if (hashSet == null) {
            hashSet = new HashSet<Integer>();
            String string = this.ContractSingleHandIn == null ? DEFAULT_CONTRACT_SINGLE_HAND_IN : this.ContractSingleHandIn;
            for (String string2 : string.split(",")) {
                if (string2.trim().length() == 0) continue;
                try {
                    hashSet.add(Integer.valueOf(string2.trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("ContractSingleHandIn entry '" + string2 + "' is not a contract id - skipped"));
                }
            }
            this.ParsedSingleHandIn = hashSet;
        }
        return hashSet.contains(n);
    }

    public boolean isStagedContract(DfSlayerROF dfSlayerROF) {
        return dfSlayerROF != null && this.isContractStagesEnabled() && dfSlayerROF.cpau != 0 && !this.isSingleHandInListed(dfSlayerROF.jrv);
    }

    public int getStagedContractKills(int n, float f) {
        return DfSlayerConfig.stagedTotal(this.postingLadder((int)n).cose, f);
    }

    public static int stagedTotal(int[] nArray, float f) {
        return Math.max(nArray.length, DfSlayerConfig.applySwift(nArray[nArray.length - 1], f));
    }

    public int[] getStageThresholds(int n, int n2) {
        return DfSlayerConfig.stageThresholds(this.heldLadder((int)n, (int)n2).cose, n2);
    }

    public static int[] stageThresholds(int[] nArray, int n) {
        int n2;
        int n3 = nArray.length;
        int n4 = nArray[n3 - 1];
        int[] nArray2 = new int[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            nArray2[n2] = n == n4 ? nArray[n2] : (int)Math.round((double)nArray[n2] * (double)n / (double)n4);
            nArray2[n2] = Math.max(n2 == 0 ? 1 : nArray2[n2 - 1] + 1, nArray2[n2]);
            if (n < n3) continue;
            nArray2[n2] = Math.min(nArray2[n2], n - (n3 - 1 - n2));
        }
        for (n2 = 0; n2 < n3; ++n2) {
            nArray2[n2] = Math.min(nArray2[n2], Math.max(1, n));
        }
        return nArray2;
    }

    public int getStageReached(int n, int n2, int n3) {
        return DfSlayerConfig.stageAt(this.getStageThresholds(n, n2), Math.max(0, n2 - n3));
    }

    public static int stageAt(int[] nArray, int n) {
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] > n) continue;
            n2 = i + 1;
        }
        return n2;
    }

    public int getContractStagePoints(float f, DfSlayerROF dfSlayerROF, int n, int n2, float f2) {
        return this.getContractStagePoints(f, dfSlayerROF, n, n2, f2, false);
    }

    public int getContractStagePoints(float f, DfSlayerROF dfSlayerROF, int n, int n2, float f2, boolean bl) {
        DfSlayerRNT dfSlayerRNT = this.pricedLadder(dfSlayerROF.jrv, n, bl);
        float f3 = n2 >= 1 && n2 <= dfSlayerRNT.cosf.length ? dfSlayerRNT.cosf[n2 - 1] : 1.0f;
        return Math.round(f * (float)dfSlayerRNT.cose[0] * this.getSlayerPointsPerHp() * dfSlayerROF.cpav * f3 * (1.0f + f2 / 100.0f));
    }

    public int getContractStagePoints(float f, DfSlayerROF dfSlayerROF, int n, int n2, float f2, int n3, int n4) {
        return this.getContractStagePoints(f, dfSlayerROF, n, n2, f2, n3, n4, false);
    }

    public int getContractStagePoints(float f, DfSlayerROF dfSlayerROF, int n, int n2, float f2, int n3, int n4, boolean bl) {
        int n5 = this.getContractStagePoints(f, dfSlayerROF, n, n2, f2, bl);
        DfSlayerRNT dfSlayerRNT = this.pricedLadder(dfSlayerROF.jrv, n, bl);
        if (n <= 0 || n2 < 1 || n2 > dfSlayerRNT.cose.length) {
            return n5;
        }
        int n6 = dfSlayerRNT.cose[n2 - 1];
        double d = DfSlayerConfig.getHandInKillHealth(n6, n3, n4);
        if (!(d > DfSlayerConfig.pricedKillHealth(f, n6))) {
            return n5;
        }
        double d2 = d / (double)n6 * (double)dfSlayerRNT.cose[0] * (double)this.getSlayerPointsPerHp() * (double)dfSlayerROF.cpav * (double)dfSlayerRNT.cosf[n2 - 1] * (1.0 + (double)f2 / 100.0);
        return (int)Math.max((long)n5, Math.min(Integer.MAX_VALUE, Math.round(d2)));
    }

    public int getContractSinglePoints(float f, DfSlayerROF dfSlayerROF, int n, float f2) {
        return Math.round(f * (float)n * this.getSlayerPointsPerHp() * dfSlayerROF.cpav * (1.0f + f2 / 100.0f));
    }

    public int getContractSinglePoints(float f, DfSlayerROF dfSlayerROF, int n, float f2, int n2, int n3) {
        int n4 = this.getContractSinglePoints(f, dfSlayerROF, n, f2);
        double d = DfSlayerConfig.getHandInKillHealth(n, n2, n3);
        if (!(d > DfSlayerConfig.pricedKillHealth(f, n))) {
            return n4;
        }
        double d2 = d * (double)this.getSlayerPointsPerHp() * (double)dfSlayerROF.cpav * (1.0 + (double)f2 / 100.0);
        return (int)Math.max((long)n4, Math.min(Integer.MAX_VALUE, Math.round(d2)));
    }

    public static double getHandInKillHealth(int n, int n2, int n3) {
        if (n <= 0 || n2 <= 0 || n3 <= 0) {
            return 0.0;
        }
        return (double)n3 * (double)n / (double)n2;
    }

    private static double pricedKillHealth(float f, int n) {
        return Math.max((double)f, (double)Math.round(f)) * (double)n;
    }

    public boolean canPayAbovePrice(DfSlayerROF dfSlayerROF) {
        if (dfSlayerROF == null) {
            return false;
        }
        float f = this.getTargetPricingHealth(dfSlayerROF.cpap);
        return (float)Math.round(this.getCountedHealthMax(dfSlayerROF)) > Math.max(f, (float)Math.round(f));
    }

    public float getCountedHealthMax(DfSlayerROF dfSlayerROF) {
        Float f;
        if (this.CountedHealthMax == null) {
            this.CountedHealthMax = new HashMap();
        }
        if ((f = (Float)this.CountedHealthMax.get(dfSlayerROF.jrv)) != null) {
            return f.floatValue();
        }
        dux dux2 = hsj.bvJ();
        float f2 = 0.0f;
        if (dux2 != null) {
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            for (String string : dfSlayerROF.xis()) {
                int n = string == null ? -1 : dux2.getType(string);
                int n2 = n;
                if (n <= 0) continue;
                arrayList.add(n);
                f2 = Math.max(f2, DfSlayerResources.bry(n));
            }
            block1: for (Object e : dux2.awd().values()) {
                fcv fcv2 = (fcv)e;
                if (fcv2 == null) continue;
                for (Integer n : arrayList) {
                    if (!dux2.isDescendant(fcv2.getType(), n)) continue;
                    f2 = Math.max(f2, DfSlayerResources.bry(fcv2.getType()));
                    continue block1;
                }
            }
        }
        this.CountedHealthMax.put(dfSlayerROF.jrv, Float.valueOf(f2));
        return f2;
    }

    public static int getSlayerBandForHealth(float f) {
        for (int i = 0; i < SLAYER_BAND_HEALTH_MAX.length; ++i) {
            if (!(f <= SLAYER_BAND_HEALTH_MAX[i])) continue;
            return 1 + i;
        }
        return 5;
    }

    public static int getContractBand(DfSlayerROF dfSlayerROF) {
        return Math.max(1, Math.min(5, DfSlayerConfig.ceilingLedger(dfSlayerROF)));
    }

    public static boolean[] pickCreditedContracts(int n, int[] nArray, boolean[] blArray) {
        int n2;
        boolean[] blArray2 = new boolean[blArray.length];
        boolean bl = false;
        for (n2 = 0; n2 < blArray.length; ++n2) {
            if (!blArray[n2] || nArray[n2] != n) continue;
            blArray2[n2] = true;
            bl = true;
        }
        if (bl) {
            return blArray2;
        }
        n2 = -1;
        for (int i = 0; i < blArray.length; ++i) {
            if (!blArray[i]) continue;
            if (n2 < 0) {
                n2 = i;
                continue;
            }
            if (nArray[n2] > n) {
                if (nArray[i] >= nArray[n2]) continue;
            } else if (nArray[i] >= n || nArray[i] <= nArray[n2]) continue;
            n2 = i;
        }
        if (n2 >= 0) {
            blArray2[n2] = true;
        }
        return blArray2;
    }

    public static double[] fillQualityWeights(int[] nArray, double d) {
        return DfSlayerConfig.fillQualityWeights(nArray, d, 1);
    }

    public static double[] fillQualityWeights(int[] nArray, double d, int n) {
        double[] dArray = new double[nArray.length];
        double d2 = d > 0.0 ? d : 0.0;
        int n2 = Math.max(1, n);
        double d3 = 0.0;
        double d4 = 0.0;
        for (int i = nArray.length - 1; i >= 1; --i) {
            double d5;
            double d6 = d3 += (double)Math.max(0, nArray[i]);
            if (n2 > 1) {
                d5 = Math.min(1.0, d3 / 1000.0);
                d6 = (1.0 - Math.pow(1.0 - d5, n2)) * 1000.0;
            }
            d5 = Math.min(1000.0, d6 * d2);
            dArray[i] = Math.max(0.0, d5 - d4);
            d4 = Math.max(d4, d5);
        }
        dArray[0] = 1000.0 - d4;
        return dArray;
    }

    private static float[] parseFloatList(String string, String string2, int n, float f, String string3) {
        float[] fArray = new float[n];
        String[] stringArray = string2.split(",");
        String[] stringArray2 = string == null ? new String[]{} : string.split(",");
        for (int i = 0; i < n; ++i) {
            fArray[i] = i < stringArray.length ? Float.parseFloat(stringArray[i].trim()) : 0.0f;
            float f2 = fArray[i];
            if (i >= stringArray2.length || stringArray2[i].trim().length() == 0) continue;
            try {
                float f3 = Float.parseFloat(stringArray2[i].trim());
                if (Float.isNaN(f3) || Float.isInfinite(f3)) {
                    throw new NumberFormatException("not finite");
                }
                fArray[i] = Math.max(f, f3);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c((int)5, (String)"DfSlayerConfig", (String)(string3 + " entry " + (i + 1) + " '" + stringArray2[i] + "' is not a number - using " + fArray[i]));
            }
        }
        return fArray;
    }

    private static float[][] parseFloatRows(String string, String string2, int n, int n2, float f, String string3) {
        float[][] fArrayArray = new float[n][];
        String[] stringArray = string2.split(";");
        String[] stringArray2 = string == null ? new String[]{} : string.split(";");
        for (int i = 0; i < n; ++i) {
            String string4 = i < stringArray.length ? stringArray[i] : DEFAULT_CONTRACT_STAGE_LADDERS;
            String string5 = i < stringArray2.length && stringArray2[i].trim().length() > 0 ? stringArray2[i] : string4;
            fArrayArray[i] = DfSlayerConfig.parseFloatList(string5, string4, n2, f, string3 + " row " + (i + 1));
        }
        return fArrayArray;
    }

    public int getMaxSlots() {
        return 1 + DfSlayerConfig.parseIntCsv(this.SlotPointCosts).length;
    }

    public int getBuyableSlots() {
        return Math.max(0, Math.min(3, this.getMaxSlots()) - 1);
    }

    public float stackTalismanStat(int n, float[] fArray) {
        if (fArray == null || fArray.length == 0) {
            return 0.0f;
        }
        float[] fArray2 = (float[])fArray.clone();
        Arrays.sort(fArray2);
        if (this.isTalismanStatUnique(n)) {
            return Math.max(0.0f, fArray2[fArray2.length - 1]);
        }
        float[] fArray3 = this.getStackWeights();
        float f = 0.0f;
        for (int i = 0; i < fArray2.length; ++i) {
            float f2 = fArray2[fArray2.length - 1 - i];
            if (f2 <= 0.0f) continue;
            f += f2 * (i < fArray3.length ? fArray3[i] : 0.0f);
        }
        f = DfSlayerRNV.feq(n) ? (float)Math.round(f) : (float)Math.round(f * 10.0f) / 10.0f;
        return Math.min(f, this.getTalismanStackCap(n));
    }

    public float getTalismanStackCap(int n) {
        if (this.ParsedStackCaps == null) {
            float[] fArray = new float[63];
            Arrays.fill(fArray, -1.0f);
            String[] stringArray = this.TalismanStackCaps == null ? new String[]{} : this.TalismanStackCaps.split(";");
            for (int i = 0; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i].trim().split("\\|");
                if (stringArray2.length != 2) continue;
                try {
                    int n2 = Integer.parseInt(stringArray2[0].trim());
                    if (n2 < 0 || n2 >= fArray.length) continue;
                    fArray[n2] = Float.parseFloat(stringArray2[1].trim());
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("getTalismanStackCap() bad row '" + stringArray[i] + "' - that line uses the multiplier"));
                }
            }
            this.ParsedStackCaps = fArray;
        }
        int n3 = Math.min(Math.max(n, 0), 62);
        float f = this.getTalismanBand(n3, 5)[1];
        float f2 = this.ParsedStackCaps[n3];
        if (f2 < 0.0f) {
            float f3 = 1.5f;
            try {
                f3 = Float.parseFloat(this.TalismanStackCapMultiplier.trim());
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            f2 = f * Math.max(1.0f, f3);
            f2 = DfSlayerRNV.feq(n3) ? (float)Math.floor(f2 + 1.0E-4f) : (float)Math.floor(f2 * 10.0f + 0.001f) / 10.0f;
        }
        return Math.max(f2, f);
    }

    public float getTalismanStackWeight(int n) {
        float[] fArray = this.getStackWeights();
        return n < 0 || n >= fArray.length ? 0.0f : fArray[n];
    }

    public float getTalismanStackWeight(int n, int n2) {
        if (this.isTalismanStatUnique(n)) {
            return n2 == 0 ? 1.0f : 0.0f;
        }
        return this.getTalismanStackWeight(n2);
    }

    public boolean isTalismanStatUnique(int n) {
        if (this.ParsedUniqueStats == null) {
            boolean[] blArray = new boolean[63];
            String[] stringArray = this.TalismanUniqueStats == null ? new String[]{} : this.TalismanUniqueStats.split(";");
            for (int i = 0; i < stringArray.length; ++i) {
                String string = stringArray[i].trim();
                if (string.isEmpty()) continue;
                try {
                    int n2 = Integer.parseInt(string);
                    if (n2 < 0 || n2 >= blArray.length) continue;
                    blArray[n2] = true;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("isTalismanStatUnique() bad entry '" + string + "' - that line stacks as normal"));
                }
            }
            this.ParsedUniqueStats = blArray;
        }
        return n >= 0 && n < this.ParsedUniqueStats.length && this.ParsedUniqueStats[n];
    }

    private float[] getStackWeights() {
        if (this.ParsedStackWeights == null) {
            float[] fArray;
            String[] stringArray = this.TalismanStackWeights == null ? new String[]{} : this.TalismanStackWeights.split(",");
            float[] fArray2 = new float[stringArray.length];
            int n = 0;
            for (int i = 0; i < stringArray.length; ++i) {
                try {
                    fArray2[n] = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(stringArray[i].trim())));
                    ++n;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            if (n == 0) {
                float[] fArray3 = new float[1];
                fArray = fArray3;
                fArray3[0] = 1.0f;
            } else {
                fArray = Arrays.copyOf(fArray2, n);
            }
            this.ParsedStackWeights = fArray;
        }
        return this.ParsedStackWeights;
    }

    public boolean isGuideEnabled() {
        return this.GuideEnabled == null || !this.GuideEnabled.trim().equalsIgnoreCase("false");
    }

    public int getGuideTaskId() {
        return DfSlayerConfig.parseIntOr(this.GuideTaskId, 1, 1);
    }

    public int getGuideKills() {
        return DfSlayerConfig.parseIntOr(this.GuideKills, 15, 1);
    }

    public int getGuideTalismanTier() {
        return Math.min(5, DfSlayerConfig.parseIntOr(this.GuideTalismanTier, 1, 1));
    }

    public int getGuideRewardPoints() {
        return DfSlayerConfig.parseIntOr(this.GuideRewardPoints, 500, 0);
    }

    private static int parseIntOr(String string, int n, int n2) {
        try {
            return Math.max(n2, Integer.parseInt(string.trim()));
        }
        catch (RuntimeException runtimeException) {
            return n;
        }
    }

    public int getBuyableTalismanSlots() {
        int n = Math.min(DfSlayerConfig.parseIntCsv(this.TalismanSlotPointCosts).length, DfSlayerConfig.parseIntCsv(this.TalismanSlotLevels).length);
        return Math.max(0, Math.min(2, n));
    }

    public int getTalismanSlotPointCost(int n) {
        if (n < 0 || n >= this.getBuyableTalismanSlots()) {
            return 0;
        }
        return Math.max(0, DfSlayerConfig.parseIntCsv(this.TalismanSlotPointCosts)[n]);
    }

    public int getTalismanSlotLevel(int n) {
        if (n < 0 || n >= this.getBuyableTalismanSlots()) {
            return 0;
        }
        return Math.max(0, DfSlayerConfig.parseIntCsv(this.TalismanSlotLevels)[n]);
    }

    public float getSlayerPointsPerHp() {
        return this.SlayerPointsPerHp;
    }

    public float getSlayerXpPerHp() {
        float f = this.ParsedSlayerXpPerHp;
        if (f < 0.0f) {
            block4: {
                String string = this.SlayerXpPerHp;
                try {
                    f = Float.parseFloat(string.trim());
                }
                catch (RuntimeException runtimeException) {
                    f = Float.parseFloat(DEFAULT_SLAYER_XP_PER_HP);
                    if (string == null) break block4;
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("getSlayerXpPerHp() '" + string + "' is not a number - using 0.02"));
                }
            }
            if (Float.isNaN(f) || Float.isInfinite(f) || f < 0.0f) {
                f = 0.0f;
            }
            this.ParsedSlayerXpPerHp = f;
        }
        return f;
    }

    public int getContractXp(DfSlayerROF dfSlayerROF) {
        if (dfSlayerROF == null) {
            return 0;
        }
        if (dfSlayerROF.cpax > 0) {
            return dfSlayerROF.cpax;
        }
        int[] nArray = this.ParsedContractXpByLedger;
        if (nArray == null) {
            int[] nArray2 = DfSlayerConfig.parseIntCsv(DEFAULT_CONTRACT_XP_BY_LEDGER);
            String string = this.ContractXpByLedger;
            String[] stringArray = string == null ? new String[]{} : string.split(",");
            nArray = new int[5];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = i < nArray2.length ? nArray2[i] : 0;
                int n = nArray[i];
                if (i >= stringArray.length) continue;
                try {
                    nArray[i] = Math.max(0, Integer.parseInt(stringArray[i].trim()));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("getContractXp() ContractXpByLedger entry " + (i + 1) + " '" + stringArray[i] + "' is not a whole number - using " + nArray[i]));
                }
            }
            this.ParsedContractXpByLedger = nArray;
        }
        int n = DfSlayerRNV.ffa(dfSlayerROF.cpau) ? dfSlayerROF.cpau : dfSlayerROF.cpam;
        n = Math.max(1, Math.min(nArray.length, n));
        return nArray[n - 1];
    }

    public float getTargetPricingHealth(String string) {
        Float f;
        if (string == null || string.length() == 0) {
            return 0.0f;
        }
        if (this.PricingHealth == null) {
            this.PricingHealth = new HashMap();
        }
        if ((f = (Float)this.PricingHealth.get(string)) != null) {
            return f.floatValue();
        }
        dux dux2 = hsj.bvJ();
        int n = dux2.getType(string);
        float f2 = 0.0f;
        if (n > 0) {
            float f3 = DfSlayerResources.bry(n);
            if (f3 > 0.0f) {
                f2 = f3;
            } else {
                float f4 = 0.0f;
                for (Object v : dux2.awd().values()) {
                    float f5;
                    fcv fcv2 = (fcv)v;
                    if (fcv2 == null || fcv2.getType() == n || !dux2.isDescendant(fcv2.getType(), n)) continue;
                    float f6 = DfSlayerResources.bry(fcv2.getType());
                    if (!(f5 > 0.0f) || f4 != 0.0f && !(f6 < f4)) continue;
                    f4 = f6;
                }
                f2 = f4;
            }
        }
        if (f2 <= 0.0f) {
            dkh.c((int)5, (String)"DfSlayerConfig", (String)("getTargetPricingHealth() '" + string + "' resolved no health - that contract pays 0 points."));
        }
        this.PricingHealth.put(string, Float.valueOf(f2));
        return f2;
    }

    public float getAssistKillCredit() {
        return this.AssistKillCredit;
    }

    public float getCancelCooldownMinutes() {
        return this.CancelCooldownMinutes;
    }

    public int getCancelGoldFee() {
        return this.CancelGoldFee;
    }

    public String getTalismanOddsByTier() {
        return this.TalismanOddsByTier;
    }

    public int[] getXpTable() {
        if (this.ParsedXpTable == null) {
            this.ParsedXpTable = DfSlayerConfig.parseIntCsv(this.XpTable);
        }
        return this.ParsedXpTable;
    }

    public int getLevelForXp(int n) {
        int[] nArray = this.getXpTable();
        int n2 = 0;
        for (int i = 0; i < nArray.length && n >= nArray[i]; ++i) {
            n2 = i + 1;
        }
        return Math.min(1 + n2, 100);
    }

    public float getDisplayLevelForXp(int n) {
        int n2 = this.getLevelForXp(n);
        int[] nArray = this.getXpTable();
        if (n2 < 1 || n2 >= 100 || n2 - 1 >= nArray.length) {
            return n2;
        }
        long l = n2 >= 2 ? (long)nArray[n2 - 2] : 0L;
        return DfSlayerRNB.aaa(n2, n, l, nArray[n2 - 1]);
    }

    public int getPointsForTier(int n) {
        return DfSlayerConfig.tierValue(this.getPointsByTierArray(), n);
    }

    public int getTurnInMpForTier(int n) {
        return DfSlayerConfig.tierValue(this.getTurnInMpByTierArray(), n);
    }

    public int getCacheRollsForTier(int n) {
        return Math.max(1, DfSlayerConfig.tierValue(this.getCacheRollsByTierArray(), n));
    }

    public String getCacheResourceForTier(int n) {
        if (this.ParsedCacheByTier == null) {
            this.ParsedCacheByTier = this.CacheResourceByTier.split(",");
        }
        return n >= 1 && n <= this.ParsedCacheByTier.length ? this.ParsedCacheByTier[n - 1].trim() : null;
    }

    public String getContractResourceForTier(int n) {
        if (this.ParsedContractByTier == null) {
            this.ParsedContractByTier = this.ContractResourceByTier.split(",");
        }
        return n >= 1 && n <= this.ParsedContractByTier.length ? this.ParsedContractByTier[n - 1].trim() : null;
    }

    public int getTierForContractResource(String string) {
        for (int i = 1; i <= 5; ++i) {
            String string2 = this.getContractResourceForTier(i);
            if (string2 == null || !string2.equalsIgnoreCase(string)) continue;
            return i;
        }
        return 0;
    }

    public int getTierForCacheResource(String string) {
        if (this.ParsedCacheByTier == null) {
            this.ParsedCacheByTier = this.CacheResourceByTier.split(",");
        }
        for (int i = 0; i < this.ParsedCacheByTier.length; ++i) {
            if (!this.ParsedCacheByTier[i].trim().equalsIgnoreCase(string)) continue;
            return i + 1;
        }
        return 0;
    }

    public DfSlayerROF[] getTasks() {
        if (this.ParsedTasks == null) {
            String[] stringArray = this.Tasks.split(";");
            ArrayList<DfSlayerROF> arrayList = new ArrayList<DfSlayerROF>();
            for (int i = 0; i < stringArray.length; ++i) {
                DfSlayerROF dfSlayerROF = DfSlayerROF.cmo(stringArray[i]);
                if (dfSlayerROF != null) {
                    arrayList.add(dfSlayerROF);
                    continue;
                }
                if (stringArray[i].trim().length() <= 0) continue;
                dkh.c((int)5, (String)"DfSlayerConfig", (String)("getTasks() Bad task row: " + stringArray[i]));
            }
            this.ParsedTasks = arrayList.toArray(new DfSlayerROF[arrayList.size()]);
        }
        return this.ParsedTasks;
    }

    public Map getCamps() {
        Map map2 = this.ParsedCamps;
        if (map2 == null) {
            this.ParsedCamps = map2 = DfSlayerConfig.parseReach(this.CampReach, DEFAULT_CONTRACT_STAGE_LADDERS, "CampReach");
        }
        return map2;
    }

    public Map getBoards() {
        Map map2 = this.ParsedBoards;
        if (map2 == null) {
            this.ParsedBoards = map2 = DfSlayerConfig.parseReach(this.BoardReach, BOARD_KEY_PREFIX, "BoardReach");
        }
        return map2;
    }

    private static Map parseReach(String string, String string2, String string3) {
        LinkedHashMap<String, DfSlayerRNR> linkedHashMap = new LinkedHashMap<String, DfSlayerRNR>();
        String[] stringArray = string == null || string.trim().length() == 0 ? new String[]{} : string.split(";");
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i].trim().split("\\|");
            if (stringArray2.length < 3) continue;
            try {
                DfSlayerRNR dfSlayerRNR = new DfSlayerRNR(string2 + stringArray2[0].trim(), Float.parseFloat(stringArray2[1].trim()), Float.parseFloat(stringArray2[2].trim()));
                if (stringArray2.length >= 4) {
                    String[] stringArray3 = stringArray2[3].split(",");
                    for (int j = 0; j < stringArray3.length; ++j) {
                        String[] stringArray4 = stringArray3[j].split(":");
                        if (stringArray4.length != 2) continue;
                        dfSlayerRNR.cosd.put(Integer.valueOf(stringArray4[0].trim()), Float.valueOf(stringArray4[1].trim()));
                    }
                }
                linkedHashMap.put(dfSlayerRNR.cosa, dfSlayerRNR);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c((int)5, (String)"DfSlayerConfig", (String)("parseReach() Bad " + string3 + " row: " + stringArray[i]));
            }
        }
        return linkedHashMap;
    }

    public String nearestDealPoint(float f, float f2) {
        String string = DfSlayerConfig.nearestIn(this.getCamps(), f, f2, null, Double.MAX_VALUE);
        double d = string == null ? Double.MAX_VALUE : DfSlayerConfig.sq((DfSlayerRNR)this.getCamps().get(string), f, f2);
        String string2 = DfSlayerConfig.nearestIn(this.getBoards(), f, f2, null, d);
        return string2 != null ? string2 : string;
    }

    private static String nearestIn(Map map2, float f, float f2, String string, double d) {
        for (Object v : map2.values()) {
            DfSlayerRNR dfSlayerRNR = (DfSlayerRNR)v;
            double d2 = DfSlayerConfig.sq(dfSlayerRNR, f, f2);
            if (!(d2 < d)) continue;
            d = d2;
            string = dfSlayerRNR.cosa;
        }
        return string;
    }

    private static double sq(DfSlayerRNR dfSlayerRNR, float f, float f2) {
        double d = dfSlayerRNR.cosb - f;
        double d2 = dfSlayerRNR.cosc - f2;
        return d * d + d2 * d2;
    }

    public String nearestCamp(float f, float f2) {
        String string = null;
        double d = Double.MAX_VALUE;
        for (Object v : this.getCamps().values()) {
            DfSlayerRNR dfSlayerRNR = (DfSlayerRNR)v;
            double d2 = dfSlayerRNR.cosb - f;
            double d3 = dfSlayerRNR.cosc - f2;
            double d4 = d2 * d2 + d3 * d3;
            if (!(d4 < d)) continue;
            d = d4;
            string = dfSlayerRNR.cosa;
        }
        return string;
    }

    public float getCampDistance(String string, int n) {
        DfSlayerRNR dfSlayerRNR = string == null ? null : (DfSlayerRNR)this.getCamps().get(string);
        DfSlayerRNR dfSlayerRNR2 = dfSlayerRNR;
        if (dfSlayerRNR == null && string != null && string.startsWith(BOARD_KEY_PREFIX)) {
            dfSlayerRNR = (DfSlayerRNR)this.getBoards().get(string);
        }
        if (dfSlayerRNR == null) {
            return -1.0f;
        }
        Float f = (Float)dfSlayerRNR.cosd.get(n);
        return f == null ? -1.0f : f.floatValue();
    }

    public boolean hasQuarrySpawns(int n) {
        return this.getQuarryRoutes().fgu(n);
    }

    public boolean hasLiveQuarry(int n) {
        DfSlayerROD dfSlayerROD = this.getQuarryRoutes();
        return dfSlayerROD.xir() == 0 || dfSlayerROD.fgu(n);
    }

    public DfSlayerROD getQuarryRoutes() {
        DfSlayerROD dfSlayerROD = this.ParsedQuarryRoutes;
        if (dfSlayerROD == null) {
            dfSlayerROD = DfSlayerROD.aam(this.QuarrySpawns, -1000.0f);
            if (dfSlayerROD.cpai > 0) {
                dkh.c((int)5, (String)"DfSlayerConfig", (String)("getQuarryRoutes() " + dfSlayerROD.cpai + " bad QuarrySpawns row(s), first: " + (dfSlayerROD.cpaj.length() > 60 ? dfSlayerROD.cpaj.substring(0, 60) + "..." : dfSlayerROD.cpaj) + " - re-run slayer_regional_survey.py --write"));
            }
            this.ParsedQuarryRoutes = dfSlayerROD;
        }
        return dfSlayerROD;
    }

    public DfSlayerROF getTaskById(int n) {
        DfSlayerROF[] dfSlayerROFArray = this.getTasks();
        for (int i = 0; i < dfSlayerROFArray.length; ++i) {
            if (dfSlayerROFArray[i].jrv != n) continue;
            return dfSlayerROFArray[i];
        }
        return null;
    }

    public String[] getRewardRows(String string) {
        String[] stringArray = this.RewardRows.split(";");
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i].trim();
            if (!string2.startsWith(string + "|")) continue;
            arrayList.add(string2);
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public float getLevelBonusTotal(int n, int n2) {
        int n3;
        if (this.ParsedLevelBonusTotals == null) {
            int n4;
            float[][] fArray = new float[101][63];
            String[] stringArray = this.LevelBonuses.split(";");
            for (n3 = 0; n3 < stringArray.length; ++n3) {
                String[] stringArray2 = stringArray[n3].trim().split("\\|");
                if (stringArray2.length != 3) continue;
                try {
                    int n5 = Integer.parseInt(stringArray2[0].trim());
                    n4 = Integer.parseInt(stringArray2[1].trim());
                    float f = Float.parseFloat(stringArray2[2].trim());
                    if (n5 < 1 || n5 > 100 || n4 < 0 || n4 >= 63) continue;
                    float[] fArray2 = fArray[n5];
                    int n6 = n4;
                    fArray2[n6] = fArray2[n6] + f;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            for (n3 = 1; n3 <= 100; ++n3) {
                for (int i = 0; i < 63; ++i) {
                    float[] fArray3 = fArray[n3];
                    n4 = i;
                    fArray3[n4] = fArray3[n4] + fArray[n3 - 1][i];
                }
            }
            this.ParsedLevelBonusTotals = fArray;
        }
        n3 = Math.min(Math.max(n2, 0), 100);
        int n7 = Math.min(Math.max(n, 0), 62);
        return this.ParsedLevelBonusTotals[n3][n7];
    }

    public String getChestTalismanOdds() {
        return this.ChestTalismanOdds;
    }

    public int[] getChestTalismanTiers() {
        String[] stringArray = this.ChestTalismanTiers.split(",");
        int[] nArray = new int[stringArray.length];
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                int n2 = Integer.parseInt(stringArray[i].trim());
                if (n2 < 1 || n2 > 5) continue;
                nArray[n++] = n2;
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (n == 0) {
            return new int[]{4, 5};
        }
        int[] nArray2 = new int[n];
        System.arraycopy(nArray, 0, nArray2, 0, n);
        return nArray2;
    }

    public int getStatMinTier(int n) {
        return this.talismanStatRule(n)[0];
    }

    public int getStatWeight(int n) {
        return this.talismanStatRule(n)[1];
    }

    public int getStatRollBias(int n) {
        return this.talismanStatRule(n)[2];
    }

    private int[] talismanStatRule(int n) {
        if (this.ParsedTalismanStatRules == null) {
            int[][] nArray = new int[63][3];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i][0] = 1;
                nArray[i][1] = 10;
                nArray[i][2] = 1;
            }
            String[] stringArray = this.TalismanStatRules == null ? new String[]{} : this.TalismanStatRules.split(";");
            for (int i = 0; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i].trim().split("\\|");
                if (stringArray2.length != 4) continue;
                try {
                    int n2 = Integer.parseInt(stringArray2[0].trim());
                    if (n2 < 0 || n2 >= 63) continue;
                    nArray[n2][0] = Math.min(Math.max(Integer.parseInt(stringArray2[1].trim()), 1), 5);
                    nArray[n2][1] = Math.max(Integer.parseInt(stringArray2[2].trim()), 0);
                    nArray[n2][2] = Math.min(Math.max(Integer.parseInt(stringArray2[3].trim()), 1), 10);
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c((int)5, (String)"DfSlayerConfig", (String)("talismanStatRule() row " + i + " is not 'stat|minTier|weight|bias': '" + stringArray[i] + "' - that line keeps the defaults"));
                }
            }
            this.ParsedTalismanStatRules = nArray;
        }
        int n3 = Math.min(Math.max(n, 0), 62);
        return this.ParsedTalismanStatRules[n3];
    }

    public float[] getTalismanBand(int n, int n2) {
        if (this.ParsedTalismanBands == null) {
            float[][][] fArray = new float[63][6][2];
            String[] stringArray = this.TalismanBands.split(";");
            for (int i = 0; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i].trim().split("\\|");
                if (stringArray2.length != 6) continue;
                try {
                    int n3 = Integer.parseInt(stringArray2[0].trim());
                    if (n3 < 0 || n3 >= 63) continue;
                    for (int j = 1; j <= 5; ++j) {
                        String[] stringArray3 = stringArray2[j].split(",");
                        if (stringArray3.length != 2) {
                            dkh.c((int)5, (String)"DfSlayerConfig", (String)("getTalismanBand() row " + i + " tier " + j + " is not 'min,max': '" + stringArray2[j] + "' - that band stays at zero"));
                            continue;
                        }
                        fArray[n3][j][0] = Float.parseFloat(stringArray3[0].trim());
                        fArray[n3][j][1] = Float.parseFloat(stringArray3[1].trim());
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.ParsedTalismanBands = fArray;
        }
        int n4 = Math.min(Math.max(n, 0), 62);
        int n5 = Math.min(Math.max(n2, 1), 5);
        return this.ParsedTalismanBands[n4][n5];
    }

    private int[] getPointsByTierArray() {
        if (this.ParsedPointsByTier == null) {
            this.ParsedPointsByTier = DfSlayerConfig.parseIntCsv(this.PointsByTier);
        }
        return this.ParsedPointsByTier;
    }

    private int[] getTurnInMpByTierArray() {
        if (this.ParsedTurnInMpByTier == null) {
            this.ParsedTurnInMpByTier = DfSlayerConfig.parseIntCsv(this.TurnInMasteryMpByTier);
        }
        return this.ParsedTurnInMpByTier;
    }

    private int[] getCacheRollsByTierArray() {
        if (this.ParsedCacheRollsByTier == null) {
            this.ParsedCacheRollsByTier = DfSlayerConfig.parseIntCsv(this.CacheRollsByTier);
        }
        return this.ParsedCacheRollsByTier;
    }

    private static int tierValue(int[] nArray, int n) {
        if (nArray.length == 0) {
            return 0;
        }
        int n2 = Math.min(Math.max(n, 1), nArray.length) - 1;
        return nArray[n2];
    }

    private static int[] parseIntCsv(String string) {
        String[] stringArray = string == null ? new String[]{} : string.split(",");
        int[] nArray = new int[stringArray.length];
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i].trim();
            if (string2.isEmpty()) continue;
            try {
                nArray[n++] = Integer.parseInt(string2);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        int[] nArray2 = new int[n];
        System.arraycopy(nArray, 0, nArray2, 0, n);
        return nArray2;
    }
}

