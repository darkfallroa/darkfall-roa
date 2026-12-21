// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.pvemastery;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$SpawnClass;

@XStreamAlias(value="Config")
public class SFPveMasteryConfig {
    private boolean SystemEnabled = false;
    private int AutoActivateMasteryIndex = 0;
    private boolean DevKillFeedback = false;
    private boolean TestLevelSetEnabled = false;
    private String AvailableMasteries = "";
    private boolean ProgressionEnabled = true;
    private transient int[] ParsedAvailableMasteries = null;
    private float AssistXpFraction = 0.5f;
    private float GreenZoneMultiplier = 1.0f;
    private float YellowZoneMultiplier = 1.5f;
    private float NeutralZoneMultiplier = 1.5f;
    private float RedZoneMultiplier = 2.0f;
    private float DungeonBonus = 0.25f;
    private float ChampionMultiplier = 2.0f;
    private float BossMultiplier = 3.0f;
    private float EliteMultiplier = 1.25f;
    private String EliteFamilies = "";
    private String NpcXpModifiers = "";
    private String LevelMpTable = "";
    private float SoulEssencePerHp = 0.004f;
    private float SoulHpExponent = 1.3f;
    private int SoulMinEssence = 1;
    private int EssencePoolCap = 2500000;
    private int AuraEssenceCost = 1000;
    private int CapstoneEssenceCost = 200;
    private String AuraRankCostPercent = "2,8,20,50,100";
    private String CapstoneRankCostPercent = "10,20,30,50,100";
    private transient int[] ParsedAuraRankCostPercent = null;
    private transient int[] ParsedCapstoneRankCostPercent = null;
    private String SoulWispTierMinEssence = "5,20,80";
    private transient int[] ParsedSoulWispTierMinEssence = null;
    private String MonsterTierHpBounds = "150,500,1500,10000";
    private String MonsterTierOverrides = "";
    private String MasteryOrbDropChanceByTier = "0,0.005,0.015,0.04,0.1";
    private String MasteryOrbDropChanceBySpawnClass = "";
    private String AncientOrbDropChanceByTier = "0,0,0.0025,0.01,0.04";
    private String AncientOrbMinSpawnClass = "VERY_HARD";
    private String AncientOrbDropByMonster = "r_devil:0.01;r_demon:0.01;r_dragon fire:0.01;r_dragon ice:0.01";
    private String GateCosts = "1|0|0,3|0|0,9|2|0,27|5|0";
    private String TrialEssenceRefund = "";
    private String MasteryGoldRefund = "";
    private float DevOrbDropMultiplier = 1.0f;
    private String SpawnClassMultipliers = "0.75,0.9,1.0,1.15,1.3";
    private transient int[] ParsedMonsterTierHpBounds = null;
    private transient Map ParsedMonsterTierOverrides = null;
    private transient float[] ParsedMasteryOrbChances = null;
    private transient float[] ParsedMasteryOrbChancesBySpawnClass = null;
    private transient float[] ParsedAncientOrbChances = null;
    private transient SFResourceConstants$SpawnClass ParsedAncientOrbMinSpawnClass = null;
    private transient Map ParsedAncientOrbByMonster = null;
    private transient int[][] ParsedGateCosts = null;
    private transient int[] ParsedTrialEssenceRefund = null;
    private transient int[] ParsedMasteryGoldRefund = null;
    private transient boolean ParsedMasteryGoldRefundDone = false;
    private transient float[] ParsedSpawnClassMultipliers = null;
    private float SwapCooldownHours = 0.5f;
    private float PvpSuppressionSeconds = 120.0f;
    private float AssassinMaxEncumbrance = 12.0f;
    private float IndomitableMinEncumbrance = 20.0f;
    private float AssassinRearBonusPerLevel = 0.008f;
    private float VampireLifestealRatePerLevel = 0.002f;
    private String ProcVampire = "";
    private String ProcAssassin = "";
    private String ProcIndomitable = "";
    private String ProcArchmage = "";
    private String AlterationsBerserker = "";
    private String AlterationsCutthroat = "";
    private String AlterationsVanguard = "";
    private String AlterationsElementalist = "";
    private String AlterationsOracle = "";
    private String AlterationsBlightcaller = "";
    private String AlterationsDeadeye = "";
    private float VampireLifestealPerRank = 0.006f;
    private float AssassinRearBonusPerRank = 0.025f;
    private float ProcRankProbabilityBonus = 0.03f;
    private float ProcRankCooldownReduction = 0.07f;
    private float ProcRankSkillLevelBonus = 8.0f;
    private float OnKillVampireHeal = 60.0f;
    private float OnKillIndomitableStamina = 60.0f;
    private float OnKillArchmageMana = 60.0f;
    private float OnKillAssassinDamageBonus = 0.15f;
    private float OnKillAssassinWindowSeconds = 8.0f;
    private float OnKillRank2Multiplier = 2.0f;
    private String SignatureVampireSkill = "";
    private float SignatureVampireCooldown = 20.0f;
    private float SignatureAssassinChance = 0.15f;
    private float SignatureAssassinCooldown = 12.0f;
    private float SignatureIndomitableThreshold = 0.2f;
    private float SignatureIndomitableHealFraction = 0.3f;
    private float SignatureIndomitableCooldown = 300.0f;
    private float SignatureArchmageManaPerDamage = 1.5f;
    private float SignatureArchmageConvertFraction = 0.4f;
    private float EvolutionVampirePartyHealFraction = 0.5f;
    private float EvolutionAssassinSecondHitFraction = 0.5f;
    private float EvolutionIndomitableStaminaOnProc = 40.0f;
    private float EvolutionArchmageDoubleEchoChance = 0.35f;
    private transient int[] ParsedLevelMpTable = null;
    private transient qte[] ParsedProcInfos = null;
    private transient String[] ParsedEliteFamilies = null;
    private transient qsx[][] ParsedAlterations = null;

    public void copy(SFPveMasteryConfig sFPveMasteryConfig) {
        this.SystemEnabled = sFPveMasteryConfig.isSystemEnabled();
        this.AutoActivateMasteryIndex = sFPveMasteryConfig.getAutoActivateMasteryIndex();
        this.DevKillFeedback = sFPveMasteryConfig.isDevKillFeedback();
        this.TestLevelSetEnabled = sFPveMasteryConfig.isTestLevelSetEnabled();
        this.AvailableMasteries = sFPveMasteryConfig.AvailableMasteries;
        this.ProgressionEnabled = sFPveMasteryConfig.isProgressionEnabled();
        this.ParsedAvailableMasteries = null;
        this.AssistXpFraction = sFPveMasteryConfig.getAssistXpFraction();
        this.GreenZoneMultiplier = sFPveMasteryConfig.getGreenZoneMultiplier();
        this.YellowZoneMultiplier = sFPveMasteryConfig.getYellowZoneMultiplier();
        this.NeutralZoneMultiplier = sFPveMasteryConfig.getNeutralZoneMultiplier();
        this.RedZoneMultiplier = sFPveMasteryConfig.getRedZoneMultiplier();
        this.DungeonBonus = sFPveMasteryConfig.getDungeonBonus();
        this.ChampionMultiplier = sFPveMasteryConfig.getChampionMultiplier();
        this.BossMultiplier = sFPveMasteryConfig.getBossMultiplier();
        this.EliteMultiplier = sFPveMasteryConfig.getEliteMultiplier();
        this.EliteFamilies = sFPveMasteryConfig.EliteFamilies;
        this.NpcXpModifiers = sFPveMasteryConfig.NpcXpModifiers;
        this.LevelMpTable = sFPveMasteryConfig.LevelMpTable;
        this.SoulEssencePerHp = sFPveMasteryConfig.getSoulEssencePerHp();
        this.SoulHpExponent = sFPveMasteryConfig.getSoulHpExponent();
        this.SoulMinEssence = sFPveMasteryConfig.getSoulMinEssence();
        this.EssencePoolCap = sFPveMasteryConfig.getEssencePoolCap();
        this.AuraEssenceCost = sFPveMasteryConfig.getAuraEssenceCost();
        this.CapstoneEssenceCost = sFPveMasteryConfig.getCapstoneEssenceCost();
        this.AuraRankCostPercent = sFPveMasteryConfig.AuraRankCostPercent;
        this.CapstoneRankCostPercent = sFPveMasteryConfig.CapstoneRankCostPercent;
        this.ParsedAuraRankCostPercent = null;
        this.ParsedCapstoneRankCostPercent = null;
        this.SoulWispTierMinEssence = sFPveMasteryConfig.SoulWispTierMinEssence;
        this.ParsedSoulWispTierMinEssence = null;
        this.MonsterTierHpBounds = sFPveMasteryConfig.MonsterTierHpBounds;
        this.MonsterTierOverrides = sFPveMasteryConfig.MonsterTierOverrides;
        this.MasteryOrbDropChanceByTier = sFPveMasteryConfig.MasteryOrbDropChanceByTier;
        this.MasteryOrbDropChanceBySpawnClass = sFPveMasteryConfig.MasteryOrbDropChanceBySpawnClass;
        this.ParsedMasteryOrbChancesBySpawnClass = null;
        this.AncientOrbDropChanceByTier = sFPveMasteryConfig.AncientOrbDropChanceByTier;
        this.AncientOrbMinSpawnClass = sFPveMasteryConfig.AncientOrbMinSpawnClass;
        this.ParsedAncientOrbMinSpawnClass = null;
        this.AncientOrbDropByMonster = sFPveMasteryConfig.AncientOrbDropByMonster;
        this.ParsedAncientOrbByMonster = null;
        this.GateCosts = sFPveMasteryConfig.GateCosts;
        this.TrialEssenceRefund = sFPveMasteryConfig.TrialEssenceRefund;
        this.ParsedTrialEssenceRefund = null;
        this.MasteryGoldRefund = sFPveMasteryConfig.MasteryGoldRefund;
        this.ParsedMasteryGoldRefund = null;
        this.ParsedMasteryGoldRefundDone = false;
        this.DevOrbDropMultiplier = sFPveMasteryConfig.getDevOrbDropMultiplier();
        this.SpawnClassMultipliers = sFPveMasteryConfig.SpawnClassMultipliers;
        this.ParsedSpawnClassMultipliers = null;
        this.ParsedMonsterTierHpBounds = null;
        this.ParsedMonsterTierOverrides = null;
        this.ParsedMasteryOrbChances = null;
        this.ParsedAncientOrbChances = null;
        this.ParsedGateCosts = null;
        this.SwapCooldownHours = sFPveMasteryConfig.getSwapCooldownHours();
        this.PvpSuppressionSeconds = sFPveMasteryConfig.getPvpSuppressionSeconds();
        this.AssassinMaxEncumbrance = sFPveMasteryConfig.getAssassinMaxEncumbrance();
        this.IndomitableMinEncumbrance = sFPveMasteryConfig.getIndomitableMinEncumbrance();
        this.AssassinRearBonusPerLevel = sFPveMasteryConfig.getAssassinRearBonusPerLevel();
        this.VampireLifestealRatePerLevel = sFPveMasteryConfig.getVampireLifestealRatePerLevel();
        this.ProcVampire = sFPveMasteryConfig.ProcVampire;
        this.ProcAssassin = sFPveMasteryConfig.ProcAssassin;
        this.ProcIndomitable = sFPveMasteryConfig.ProcIndomitable;
        this.ProcArchmage = sFPveMasteryConfig.ProcArchmage;
        this.AlterationsBerserker = sFPveMasteryConfig.AlterationsBerserker;
        this.AlterationsCutthroat = sFPveMasteryConfig.AlterationsCutthroat;
        this.AlterationsVanguard = sFPveMasteryConfig.AlterationsVanguard;
        this.AlterationsElementalist = sFPveMasteryConfig.AlterationsElementalist;
        this.AlterationsOracle = sFPveMasteryConfig.AlterationsOracle;
        this.AlterationsBlightcaller = sFPveMasteryConfig.AlterationsBlightcaller;
        this.AlterationsDeadeye = sFPveMasteryConfig.AlterationsDeadeye;
        this.VampireLifestealPerRank = sFPveMasteryConfig.VampireLifestealPerRank;
        this.AssassinRearBonusPerRank = sFPveMasteryConfig.AssassinRearBonusPerRank;
        this.ProcRankProbabilityBonus = sFPveMasteryConfig.ProcRankProbabilityBonus;
        this.ProcRankCooldownReduction = sFPveMasteryConfig.ProcRankCooldownReduction;
        this.ProcRankSkillLevelBonus = sFPveMasteryConfig.ProcRankSkillLevelBonus;
        this.OnKillVampireHeal = sFPveMasteryConfig.OnKillVampireHeal;
        this.OnKillIndomitableStamina = sFPveMasteryConfig.OnKillIndomitableStamina;
        this.OnKillArchmageMana = sFPveMasteryConfig.OnKillArchmageMana;
        this.OnKillAssassinDamageBonus = sFPveMasteryConfig.OnKillAssassinDamageBonus;
        this.OnKillAssassinWindowSeconds = sFPveMasteryConfig.OnKillAssassinWindowSeconds;
        this.OnKillRank2Multiplier = sFPveMasteryConfig.OnKillRank2Multiplier;
        this.SignatureVampireSkill = sFPveMasteryConfig.SignatureVampireSkill;
        this.SignatureVampireCooldown = sFPveMasteryConfig.SignatureVampireCooldown;
        this.SignatureAssassinChance = sFPveMasteryConfig.SignatureAssassinChance;
        this.SignatureAssassinCooldown = sFPveMasteryConfig.SignatureAssassinCooldown;
        this.SignatureIndomitableThreshold = sFPveMasteryConfig.SignatureIndomitableThreshold;
        this.SignatureIndomitableHealFraction = sFPveMasteryConfig.SignatureIndomitableHealFraction;
        this.SignatureIndomitableCooldown = sFPveMasteryConfig.SignatureIndomitableCooldown;
        this.SignatureArchmageManaPerDamage = sFPveMasteryConfig.SignatureArchmageManaPerDamage;
        this.SignatureArchmageConvertFraction = sFPveMasteryConfig.SignatureArchmageConvertFraction;
        this.EvolutionVampirePartyHealFraction = sFPveMasteryConfig.EvolutionVampirePartyHealFraction;
        this.EvolutionAssassinSecondHitFraction = sFPveMasteryConfig.EvolutionAssassinSecondHitFraction;
        this.EvolutionIndomitableStaminaOnProc = sFPveMasteryConfig.EvolutionIndomitableStaminaOnProc;
        this.EvolutionArchmageDoubleEchoChance = sFPveMasteryConfig.EvolutionArchmageDoubleEchoChance;
        this.ParsedLevelMpTable = null;
        this.ParsedProcInfos = null;
        this.ParsedEliteFamilies = null;
    }

    public float getVampireLifestealPerRank() {
        return this.VampireLifestealPerRank;
    }

    public float getAssassinRearBonusPerRank() {
        return this.AssassinRearBonusPerRank;
    }

    public float getProcRankProbabilityBonus() {
        return this.ProcRankProbabilityBonus;
    }

    public float getProcRankCooldownReduction() {
        return this.ProcRankCooldownReduction;
    }

    public float getProcRankSkillLevelBonus() {
        return this.ProcRankSkillLevelBonus;
    }

    public float getOnKillVampireHeal() {
        return this.OnKillVampireHeal;
    }

    public float getOnKillIndomitableStamina() {
        return this.OnKillIndomitableStamina;
    }

    public float getOnKillArchmageMana() {
        return this.OnKillArchmageMana;
    }

    public float getOnKillAssassinDamageBonus() {
        return this.OnKillAssassinDamageBonus;
    }

    public float getOnKillAssassinWindowSeconds() {
        return this.OnKillAssassinWindowSeconds;
    }

    public float getOnKillRank2Multiplier() {
        return this.OnKillRank2Multiplier;
    }

    public String getSignatureVampireSkill() {
        return this.SignatureVampireSkill;
    }

    public float getSignatureVampireCooldown() {
        return this.SignatureVampireCooldown;
    }

    public float getSignatureAssassinChance() {
        return this.SignatureAssassinChance;
    }

    public float getSignatureAssassinCooldown() {
        return this.SignatureAssassinCooldown;
    }

    public float getSignatureIndomitableThreshold() {
        return this.SignatureIndomitableThreshold;
    }

    public float getSignatureIndomitableHealFraction() {
        return this.SignatureIndomitableHealFraction;
    }

    public float getSignatureIndomitableCooldown() {
        return this.SignatureIndomitableCooldown;
    }

    public float getSignatureArchmageManaPerDamage() {
        return this.SignatureArchmageManaPerDamage;
    }

    public float getSignatureArchmageConvertFraction() {
        return this.SignatureArchmageConvertFraction;
    }

    public float getEvolutionVampirePartyHealFraction() {
        return this.EvolutionVampirePartyHealFraction;
    }

    public float getEvolutionAssassinSecondHitFraction() {
        return this.EvolutionAssassinSecondHitFraction;
    }

    public float getEvolutionIndomitableStaminaOnProc() {
        return this.EvolutionIndomitableStaminaOnProc;
    }

    public float getEvolutionArchmageDoubleEchoChance() {
        return this.EvolutionArchmageDoubleEchoChance;
    }

    public float getEliteMultiplier() {
        return this.EliteMultiplier;
    }

    public float getSoulEssencePerHp() {
        return Math.max(0.0f, this.SoulEssencePerHp);
    }

    public float getSoulHpExponent() {
        return Math.max(0.0f, this.SoulHpExponent);
    }

    public int getSoulMinEssence() {
        return Math.max(0, this.SoulMinEssence);
    }

    public int getEssencePoolCap() {
        return this.EssencePoolCap;
    }

    public int getAuraEssenceCost() {
        return Math.max(0, this.AuraEssenceCost);
    }

    public int getCapstoneEssenceCost() {
        return Math.max(0, this.CapstoneEssenceCost);
    }

    public int[] getAuraRankCostPercent() {
        if (this.ParsedAuraRankCostPercent == null) {
            this.ParsedAuraRankCostPercent = SFPveMasteryConfig.parseIntList("AuraRankCostPercent", this.AuraRankCostPercent, 5);
        }
        return this.ParsedAuraRankCostPercent;
    }

    public int[] getCapstoneRankCostPercent() {
        if (this.ParsedCapstoneRankCostPercent == null) {
            this.ParsedCapstoneRankCostPercent = SFPveMasteryConfig.parseIntList("CapstoneRankCostPercent", this.CapstoneRankCostPercent, 5);
        }
        return this.ParsedCapstoneRankCostPercent;
    }

    public int[] getSoulWispTierMinEssence() {
        if (this.ParsedSoulWispTierMinEssence == null) {
            this.ParsedSoulWispTierMinEssence = SFPveMasteryConfig.parseIntList("SoulWispTierMinEssence", this.SoulWispTierMinEssence, 3);
        }
        return this.ParsedSoulWispTierMinEssence;
    }

    public float getSwapCooldownHours() {
        return this.SwapCooldownHours;
    }

    public float getPvpSuppressionSeconds() {
        return this.PvpSuppressionSeconds;
    }

    public float getAssassinMaxEncumbrance() {
        return this.AssassinMaxEncumbrance;
    }

    public float getIndomitableMinEncumbrance() {
        return this.IndomitableMinEncumbrance;
    }

    public float getAssassinRearBonusPerLevel() {
        return this.AssassinRearBonusPerLevel;
    }

    public float getVampireLifestealRatePerLevel() {
        return this.VampireLifestealRatePerLevel;
    }

    public String[] getEliteFamilyNames() {
        if (this.ParsedEliteFamilies == null) {
            if (this.EliteFamilies == null || this.EliteFamilies.trim().length() == 0) {
                this.ParsedEliteFamilies = new String[0];
            } else {
                String[] stringArray = this.EliteFamilies.split(",");
                for (int i = 0; i < stringArray.length; ++i) {
                    stringArray[i] = stringArray[i].trim();
                }
                this.ParsedEliteFamilies = stringArray;
            }
        }
        return this.ParsedEliteFamilies;
    }

    public String getNpcXpModifiersRaw() {
        return this.NpcXpModifiers == null ? "" : this.NpcXpModifiers;
    }

    public qsx[] getAlterations(int n) {
        if (!qsz.elf(n)) {
            return new qsx[0];
        }
        if (this.ParsedAlterations == null) {
            String[] stringArray = new String[]{this.AlterationsBerserker, this.AlterationsCutthroat, this.AlterationsVanguard, this.AlterationsElementalist, this.AlterationsOracle, this.AlterationsBlightcaller, this.AlterationsDeadeye};
            if (stringArray.length != 7) {
                nhv.aav(5, "SFPveMasteryConfig", "getAlterations() have " + stringArray.length + " alteration lists but MASTERY_COUNT is 7 - masteries beyond the list get none.");
            }
            this.ParsedAlterations = new qsx[7][];
            for (int i = 0; i < this.ParsedAlterations.length; ++i) {
                this.ParsedAlterations[i] = i < stringArray.length ? qsx.acj(i + 1, stringArray[i]) : new qsx[]{};
            }
        }
        return this.ParsedAlterations[n - 1];
    }

    public qte getProcInfo(int n) {
        if (!qsz.elf(n)) {
            return null;
        }
        if (this.ParsedProcInfos == null) {
            this.ParsedProcInfos = new qte[7];
            this.ParsedProcInfos[0] = qte.cei(this.ProcVampire);
            this.ParsedProcInfos[1] = qte.cei(this.ProcAssassin);
            this.ParsedProcInfos[2] = qte.cei(this.ProcIndomitable);
            this.ParsedProcInfos[3] = qte.cei(this.ProcArchmage);
            for (int i = 4; i < 7; ++i) {
                nhv.aav(2, "SFPveMasteryConfig", "getProcInfo() no proc configured for mastery " + qsz.eli(i + 1) + " - expected until the alteration engine lands.");
            }
        }
        return this.ParsedProcInfos[n - 1];
    }

    public boolean isSystemEnabled() {
        return this.SystemEnabled;
    }

    public int getAutoActivateMasteryIndex() {
        return this.AutoActivateMasteryIndex;
    }

    public boolean isDevKillFeedback() {
        return this.DevKillFeedback;
    }

    public boolean isTestLevelSetEnabled() {
        return this.TestLevelSetEnabled;
    }

    public boolean isMasteryAvailable(int n) {
        if (this.ParsedAvailableMasteries == null) {
            String[] stringArray = this.AvailableMasteries == null || this.AvailableMasteries.trim().length() == 0 ? new String[]{} : this.AvailableMasteries.split(",");
            int[] nArray = new int[stringArray.length];
            int n2 = 0;
            for (int i = 0; i < stringArray.length; ++i) {
                try {
                    int n3 = Integer.parseInt(stringArray[i].trim());
                    if (qsz.elf(n3)) {
                        nArray[n2++] = n3;
                        continue;
                    }
                    nhv.aav(5, "SFPveMasteryConfig", "isMasteryAvailable() AvailableMasteries lists " + n3 + ", which is no mastery index");
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPveMasteryConfig", "isMasteryAvailable() AvailableMasteries entry '" + stringArray[i] + "' is not a number");
                }
            }
            int[] nArray2 = new int[n2];
            System.arraycopy(nArray, 0, nArray2, 0, n2);
            this.ParsedAvailableMasteries = nArray2;
        }
        if (this.ParsedAvailableMasteries.length == 0) {
            return true;
        }
        for (int i = 0; i < this.ParsedAvailableMasteries.length; ++i) {
            if (this.ParsedAvailableMasteries[i] != n) continue;
            return true;
        }
        return false;
    }

    public boolean isProgressionEnabled() {
        return this.ProgressionEnabled;
    }

    public int getOnlyAvailableMastery() {
        this.isMasteryAvailable(7);
        return this.ParsedAvailableMasteries.length == 1 ? this.ParsedAvailableMasteries[0] : 0;
    }

    public int getFirstAvailableMastery() {
        this.isMasteryAvailable(7);
        return this.ParsedAvailableMasteries != null && this.ParsedAvailableMasteries.length > 0 ? this.ParsedAvailableMasteries[0] : 1;
    }

    public float getAssistXpFraction() {
        return this.AssistXpFraction;
    }

    public float getGreenZoneMultiplier() {
        return this.GreenZoneMultiplier;
    }

    public float getYellowZoneMultiplier() {
        return this.YellowZoneMultiplier;
    }

    public float getNeutralZoneMultiplier() {
        return this.NeutralZoneMultiplier;
    }

    public float getRedZoneMultiplier() {
        return this.RedZoneMultiplier;
    }

    public float getDungeonBonus() {
        return this.DungeonBonus;
    }

    public float getChampionMultiplier() {
        return this.ChampionMultiplier;
    }

    public float getBossMultiplier() {
        return this.BossMultiplier;
    }

    public int getMonsterTier(int n, float f) {
        Integer n2;
        if (this.ParsedMonsterTierOverrides == null) {
            this.ParsedMonsterTierOverrides = this.parseMonsterTierOverrides();
        }
        if ((n2 = (Integer)this.ParsedMonsterTierOverrides.get(n)) != null) {
            return n2;
        }
        int[] nArray = this.getMonsterTierHpBounds();
        for (int i = 0; i < nArray.length; ++i) {
            if (!(f <= (float)nArray[i])) continue;
            return i + 1;
        }
        return nArray.length + 1;
    }

    public int[] getMonsterTierHpBounds() {
        if (this.ParsedMonsterTierHpBounds == null) {
            this.ParsedMonsterTierHpBounds = SFPveMasteryConfig.parseIntList("MonsterTierHpBounds", this.MonsterTierHpBounds, 4);
        }
        return this.ParsedMonsterTierHpBounds;
    }

    public float getMasteryOrbDropChance(int n) {
        if (this.ParsedMasteryOrbChances == null) {
            this.ParsedMasteryOrbChances = SFPveMasteryConfig.parseFloatList("MasteryOrbDropChanceByTier", this.MasteryOrbDropChanceByTier, 5);
        }
        return this.chanceAt(this.ParsedMasteryOrbChances, n);
    }

    public float getMasteryOrbDropChance(int n, float f) {
        if (this.MasteryOrbDropChanceBySpawnClass == null || this.MasteryOrbDropChanceBySpawnClass.trim().isEmpty()) {
            return this.getMasteryOrbDropChance(n);
        }
        if (this.ParsedMasteryOrbChancesBySpawnClass == null) {
            this.ParsedMasteryOrbChancesBySpawnClass = SFPveMasteryConfig.parseFloatList("MasteryOrbDropChanceBySpawnClass", this.MasteryOrbDropChanceBySpawnClass, SFResourceConstants$SpawnClass.values().length);
        }
        int n2 = SFResourceConstants.ben(f).ordinal();
        return this.chanceAt(this.ParsedMasteryOrbChancesBySpawnClass, n2 + 1);
    }

    public float getAncientOrbDropChance(int n, float f) {
        SFResourceConstants$SpawnClass sFResourceConstants$SpawnClass = SFResourceConstants.ben(f);
        if (sFResourceConstants$SpawnClass.ordinal() < this.getAncientOrbMinSpawnClass().ordinal()) {
            return 0.0f;
        }
        if (this.ParsedAncientOrbChances == null) {
            this.ParsedAncientOrbChances = SFPveMasteryConfig.parseFloatList("AncientOrbDropChanceByTier", this.AncientOrbDropChanceByTier, 5);
        }
        return this.chanceAt(this.ParsedAncientOrbChances, n);
    }

    public SFResourceConstants$SpawnClass getAncientOrbMinSpawnClass() {
        if (this.ParsedAncientOrbMinSpawnClass == null) {
            try {
                this.ParsedAncientOrbMinSpawnClass = SFResourceConstants$SpawnClass.valueOf(String.valueOf(this.AncientOrbMinSpawnClass).trim());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                nhv.aav(5, "SFPveMasteryConfig", "AncientOrbMinSpawnClass '" + this.AncientOrbMinSpawnClass + "' is not a SpawnClass - using VERY_HARD.");
                this.ParsedAncientOrbMinSpawnClass = SFResourceConstants$SpawnClass.VERY_HARD;
            }
        }
        return this.ParsedAncientOrbMinSpawnClass;
    }

    public float getAncientOrbDropChanceForMonster(int n) {
        Float f;
        if (this.ParsedAncientOrbByMonster == null) {
            this.ParsedAncientOrbByMonster = SFPveMasteryConfig.parseAncientOrbByMonster(this.AncientOrbDropByMonster);
        }
        if ((f = (Float)this.ParsedAncientOrbByMonster.get(n)) == null || f.floatValue() <= 0.0f) {
            return 0.0f;
        }
        return Math.min(1.0f, f.floatValue() * this.getDevOrbDropMultiplier());
    }

    private static Map parseAncientOrbByMonster(String string) {
        HashMap<Integer, Float> hashMap = new HashMap<Integer, Float>();
        if (string == null || string.trim().isEmpty()) {
            return hashMap;
        }
        for (String string2 : string.split(";")) {
            float f;
            if (string2.trim().isEmpty()) continue;
            int n = string2.lastIndexOf(58);
            String string3 = n < 0 ? "" : string2.substring(0, n).trim();
            try {
                f = n < 0 ? Float.NaN : Float.parseFloat(string2.substring(n + 1).trim());
            }
            catch (NumberFormatException numberFormatException) {
                f = Float.NaN;
            }
            if (string3.isEmpty() || !(f >= 0.0f) || !(f <= 1.0f)) {
                nhv.aav(5, "SFPveMasteryConfig", "AncientOrbDropByMonster entry '" + string2.trim() + "' is not r_name:chance with a chance in 0..1 - skipped");
                continue;
            }
            int n2 = SFResourceConstants.cej(string3);
            if (n2 <= 0) {
                nhv.aav(5, "SFPveMasteryConfig", "AncientOrbDropByMonster names '" + string3 + "', which is not in the resource tree - skipped");
                continue;
            }
            hashMap.put(n2, Float.valueOf(f));
        }
        return hashMap;
    }

    private float chanceAt(float[] fArray, int n) {
        if (n < 1 || n > fArray.length) {
            return 0.0f;
        }
        float f = fArray[n - 1];
        if (f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(1.0f, f * this.getDevOrbDropMultiplier());
    }

    public float getSpawnClassMultiplier(float f) {
        int n;
        if (this.ParsedSpawnClassMultipliers == null) {
            float[] fArray = SFPveMasteryConfig.parseFloatListUnbounded("SpawnClassMultipliers", this.SpawnClassMultipliers, SFResourceConstants$SpawnClass.values().length);
            this.ParsedSpawnClassMultipliers = fArray;
        }
        if ((n = SFResourceConstants.ben(f).ordinal()) < 0 || n >= this.ParsedSpawnClassMultipliers.length) {
            return 1.0f;
        }
        float f2 = this.ParsedSpawnClassMultipliers[n];
        return f2 > 0.0f ? f2 : 1.0f;
    }

    private static float[] parseFloatListUnbounded(String string, String string2, int n) {
        String[] stringArray = string2 == null ? new String[]{} : string2.split(",");
        float[] fArray = new float[n];
        Arrays.fill(fArray, 1.0f);
        if (stringArray.length != n) {
            nhv.aav(5, "SFPveMasteryConfig", "parseFloatListUnbounded() " + string + " expected " + n + " entries, found " + stringArray.length + " - every class pays 1.0");
            return fArray;
        }
        for (int i = 0; i < n; ++i) {
            try {
                float f = Float.parseFloat(stringArray[i].trim());
                fArray[i] = f > 0.0f ? f : 1.0f;
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPveMasteryConfig", "parseFloatListUnbounded() " + string + " entry " + i + " is not a number: '" + stringArray[i] + "'");
            }
        }
        return fArray;
    }

    public float getDevOrbDropMultiplier() {
        if (this.DevOrbDropMultiplier <= 0.0f) {
            return 1.0f;
        }
        return this.DevOrbDropMultiplier;
    }

    public int[] getGateCost(int n) {
        if (this.ParsedGateCosts == null) {
            this.ParsedGateCosts = this.parseGateCosts();
        }
        if (n < 1 || n > this.ParsedGateCosts.length) {
            return null;
        }
        return this.ParsedGateCosts[n - 1];
    }

    public int[] getTrialEssenceRefund() {
        if (this.ParsedTrialEssenceRefund == null) {
            this.ParsedTrialEssenceRefund = SFPveMasteryConfig.clm(this.TrialEssenceRefund);
        }
        return this.ParsedTrialEssenceRefund;
    }

    static int[] clm(String string) {
        if (string == null || string.trim().length() == 0) {
            return new int[0];
        }
        String[] stringArray = string.split(",");
        if (stringArray.length > 4) {
            nhv.aav(5, "SFPveMasteryConfig", "parseTrialEssenceRefund() '" + string + "' names " + stringArray.length + " Trials, there are 4 - refund off.");
            return new int[0];
        }
        int[] nArray = new int[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i] = -1;
            }
            if (nArray[i] >= 0) continue;
            nhv.aav(5, "SFPveMasteryConfig", "parseTrialEssenceRefund() entry " + (i + 1) + " is '" + stringArray[i] + "', not an amount - refund off.");
            return new int[0];
        }
        return nArray;
    }

    public int[] getMasteryGoldRefund() {
        if (!this.ParsedMasteryGoldRefundDone) {
            this.ParsedMasteryGoldRefund = SFPveMasteryConfig.cln(this.MasteryGoldRefund);
            this.ParsedMasteryGoldRefundDone = true;
        }
        return this.ParsedMasteryGoldRefund;
    }

    static int[] cln(String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        int[] nArray = new int[8];
        boolean[] blArray = new boolean[8];
        String[] stringArray = string.split(",");
        for (int i = 0; i < stringArray.length; ++i) {
            int n;
            String[] stringArray2 = stringArray[i].split(":");
            int n2 = 0;
            if (stringArray2.length == 2) {
                for (n = 1; n <= 7; ++n) {
                    if (!qsz.eli(n).equalsIgnoreCase(stringArray2[0].trim())) continue;
                    n2 = n;
                }
            }
            n = -1;
            if (n2 != 0) {
                try {
                    n = Integer.parseInt(stringArray2[1].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    n = -1;
                }
            }
            if (n < 0 || blArray[n2]) {
                nhv.aav(5, "SFPveMasteryConfig", "parseMasteryGoldRefund() entry '" + stringArray[i] + "' is not mastery:gold, or names a mastery twice - refund off.");
                return null;
            }
            blArray[n2] = true;
            nArray[n2] = n;
        }
        return nArray;
    }

    private int[][] parseGateCosts() {
        String[] stringArray;
        int n = 4;
        String[] stringArray2 = stringArray = this.GateCosts == null ? new String[]{} : this.GateCosts.split(",");
        if (stringArray.length != n) {
            nhv.aav(5, "SFPveMasteryConfig", "parseGateCosts() Expected " + n + " entries (one per gate), found " + stringArray.length + " - gates cannot be broken.");
            return new int[0][];
        }
        int[][] nArrayArray = new int[n][];
        for (int i = 0; i < n; ++i) {
            String[] stringArray3 = stringArray[i].split("\\|");
            if (stringArray3.length != 3) {
                nhv.aav(5, "SFPveMasteryConfig", "parseGateCosts() Entry " + (i + 1) + " is '" + stringArray[i] + "', expected masteryOrbs|ancientOrbs|essence.");
                return new int[0][];
            }
            int[] nArray = new int[3];
            for (int j = 0; j < 3; ++j) {
                try {
                    nArray[j] = Integer.parseInt(stringArray3[j].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPveMasteryConfig", "parseGateCosts() Entry " + (i + 1) + " has a non-numeric field: '" + stringArray3[j] + "'");
                    return new int[0][];
                }
                if (nArray[j] >= 0) continue;
                nhv.aav(5, "SFPveMasteryConfig", "parseGateCosts() Entry " + (i + 1) + " has a negative cost.");
                return new int[0][];
            }
            nArrayArray[i] = nArray;
        }
        return nArrayArray;
    }

    private Map parseMonsterTierOverrides() {
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        if (this.MonsterTierOverrides == null || this.MonsterTierOverrides.trim().length() == 0) {
            return hashMap;
        }
        String[] stringArray = this.MonsterTierOverrides.split(",");
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i].split("=");
            if (stringArray2.length != 2) {
                nhv.aav(5, "SFPveMasteryConfig", "parseMonsterTierOverrides() Invalid entry '" + stringArray[i] + "'");
                continue;
            }
            int n = SFResourceConstants.cej(stringArray2[0].trim());
            if (n <= 0) {
                nhv.aav(2, "SFPveMasteryConfig", "parseMonsterTierOverrides() '" + stringArray2[0].trim() + "' is not installed on this server - entry skipped");
                continue;
            }
            try {
                int n2 = Integer.parseInt(stringArray2[1].trim());
                if (n2 < 1 || n2 > 5) {
                    nhv.aav(5, "SFPveMasteryConfig", "parseMonsterTierOverrides() Tier " + n2 + " for '" + stringArray2[0].trim() + "' is outside 1..5");
                    continue;
                }
                hashMap.put(n, n2);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPveMasteryConfig", "parseMonsterTierOverrides() Invalid tier in '" + stringArray[i] + "'");
            }
        }
        return hashMap;
    }

    private static int[] parseIntList(String string, String string2, int n) {
        String[] stringArray;
        String[] stringArray2 = stringArray = string2 == null ? new String[]{} : string2.split(",");
        if (stringArray.length != n) {
            nhv.aav(5, "SFPveMasteryConfig", "parseIntList() " + string + " expected " + n + " entries, found " + stringArray.length);
            return new int[0];
        }
        int[] nArray = new int[n];
        int n2 = Integer.MIN_VALUE;
        for (int i = 0; i < n; ++i) {
            try {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPveMasteryConfig", "parseIntList() " + string + " has a non-numeric entry: '" + stringArray[i] + "'");
                return new int[0];
            }
            if (nArray[i] <= n2) {
                nhv.aav(5, "SFPveMasteryConfig", "parseIntList() " + string + " must be strictly increasing, violated at index " + i);
                return new int[0];
            }
            n2 = nArray[i];
        }
        return nArray;
    }

    private static float[] parseFloatList(String string, String string2, int n) {
        String[] stringArray;
        String[] stringArray2 = stringArray = string2 == null ? new String[]{} : string2.split(",");
        if (stringArray.length != n) {
            nhv.aav(5, "SFPveMasteryConfig", "parseFloatList() " + string + " expected " + n + " entries, found " + stringArray.length);
            return new float[n];
        }
        float[] fArray = new float[n];
        for (int i = 0; i < n; ++i) {
            try {
                fArray[i] = Float.parseFloat(stringArray[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPveMasteryConfig", "parseFloatList() " + string + " has a non-numeric entry: '" + stringArray[i] + "'");
                return new float[n];
            }
            if (!(fArray[i] < 0.0f) && !(fArray[i] > 1.0f)) continue;
            nhv.aav(5, "SFPveMasteryConfig", "parseFloatList() " + string + " entry " + i + " is " + fArray[i] + ", outside 0..1");
            return new float[n];
        }
        return fArray;
    }

    public int[] getLevelMpThresholds() {
        if (this.ParsedLevelMpTable == null) {
            this.ParsedLevelMpTable = this.parseLevelMpTable();
        }
        return this.ParsedLevelMpTable;
    }

    private int[] parseLevelMpTable() {
        if (this.LevelMpTable == null || this.LevelMpTable.trim().length() == 0) {
            return new int[0];
        }
        String[] stringArray = this.LevelMpTable.split(",");
        if (stringArray.length != 50) {
            nhv.aav(5, "SFPveMasteryConfig", "parseLevelMpTable() Expected 50 entries, found " + stringArray.length);
            return new int[0];
        }
        int[] nArray = new int[stringArray.length];
        int n = -1;
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPveMasteryConfig", "parseLevelMpTable() Invalid entry at index " + i + ": '" + stringArray[i] + "'");
                return new int[0];
            }
            if (nArray[i] <= n) {
                nhv.aav(5, "SFPveMasteryConfig", "parseLevelMpTable() Entries must be strictly increasing, violated at index " + i);
                return new int[0];
            }
            n = nArray[i];
        }
        return nArray;
    }

    public int getLevelForMp(int n) {
        int[] nArray = this.getLevelMpThresholds();
        int n2 = 0;
        for (int i = 0; i < nArray.length && n >= nArray[i]; ++i) {
            n2 = i + 1;
        }
        return n2;
    }

    public float getDisplayLevelForMp(int n) {
        int n2 = this.getLevelForMp(n);
        int[] nArray = this.getLevelMpThresholds();
        if (n2 < 1 || n2 >= nArray.length) {
            return n2;
        }
        return rnb.aaa(n2, n, nArray[n2 - 1], nArray[n2]);
    }

    public int getMpCapForTier(int n) {
        int[] nArray = this.getLevelMpThresholds();
        if (nArray.length == 0) {
            return 0;
        }
        int n2 = n * 10;
        if (n2 > nArray.length) {
            n2 = nArray.length;
        }
        if (n2 < 1) {
            n2 = 1;
        }
        return nArray[n2 - 1];
    }

    public String toString() {
        return "SFPveMasteryConfig{SystemEnabled=" + this.SystemEnabled + ", AutoActivateMasteryIndex=" + this.AutoActivateMasteryIndex + ", AssistXpFraction=" + this.AssistXpFraction + ", GreenZoneMultiplier=" + this.GreenZoneMultiplier + ", YellowZoneMultiplier=" + this.YellowZoneMultiplier + ", NeutralZoneMultiplier=" + this.NeutralZoneMultiplier + ", RedZoneMultiplier=" + this.RedZoneMultiplier + ", DungeonBonus=" + this.DungeonBonus + ", ChampionMultiplier=" + this.ChampionMultiplier + ", BossMultiplier=" + this.BossMultiplier + ", LevelMpTableEntries=" + this.getLevelMpThresholds().length + "}";
    }
}

