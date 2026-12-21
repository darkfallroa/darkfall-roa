// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.playervillage.config;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedVillageControlPointConfig;

@XStreamAlias(value="Config")
public class SFDamageBasedPlayerVillageConfig {
    @XStreamAlias(value="VillageControlPointConfigs")
    private List VillageControlPointConfigs = ner.rzj();
    @XStreamAlias(value="DamageNotificationThresholds")
    private List DamageNotificationThresholds = ner.rzj();
    private int DamageNotificationCooldownSeconds = 60;
    private int DamageEventExpirationThresholdSeconds = 60;
    private int ChallengeDamageLogEndGracePeriodSeconds = 10;
    private int OwnershipDurationSeconds = 3600;
    private float PhaseTwoHealthPercentageThreshold = 50.0f;
    private int PhaseTwoInvulnerabilityDurationSeconds = 120;

    public static Class[] getSubclasses() {
        return new Class[]{SFTimeRangeConfig.class, SFDamageBasedVillageControlPointConfig.class};
    }

    public void copy(SFDamageBasedPlayerVillageConfig sFDamageBasedPlayerVillageConfig) {
        this.VillageControlPointConfigs = ner.dwb(sFDamageBasedPlayerVillageConfig.VillageControlPointConfigs.size());
        for (SFDamageBasedVillageControlPointConfig sFDamageBasedVillageControlPointConfig : sFDamageBasedPlayerVillageConfig.VillageControlPointConfigs) {
            SFDamageBasedVillageControlPointConfig sFDamageBasedVillageControlPointConfig2 = new SFDamageBasedVillageControlPointConfig();
            sFDamageBasedVillageControlPointConfig2.copy(sFDamageBasedVillageControlPointConfig);
            this.VillageControlPointConfigs.add(sFDamageBasedVillageControlPointConfig2);
        }
        this.DamageNotificationThresholds = ner.dwb(sFDamageBasedPlayerVillageConfig.DamageNotificationThresholds.size());
        this.DamageNotificationThresholds.addAll(sFDamageBasedPlayerVillageConfig.DamageNotificationThresholds);
        this.DamageNotificationCooldownSeconds = sFDamageBasedPlayerVillageConfig.DamageNotificationCooldownSeconds;
        this.DamageEventExpirationThresholdSeconds = sFDamageBasedPlayerVillageConfig.DamageEventExpirationThresholdSeconds;
        this.ChallengeDamageLogEndGracePeriodSeconds = sFDamageBasedPlayerVillageConfig.ChallengeDamageLogEndGracePeriodSeconds;
        this.OwnershipDurationSeconds = sFDamageBasedPlayerVillageConfig.OwnershipDurationSeconds;
        this.PhaseTwoHealthPercentageThreshold = sFDamageBasedPlayerVillageConfig.PhaseTwoHealthPercentageThreshold;
        this.PhaseTwoInvulnerabilityDurationSeconds = sFDamageBasedPlayerVillageConfig.PhaseTwoInvulnerabilityDurationSeconds;
    }

    public int getDamageNotificationCooldownSeconds() {
        return this.DamageNotificationCooldownSeconds;
    }

    public List getDamageNotificationThresholds() {
        return this.DamageNotificationThresholds;
    }

    public int getDamageEventExpirationThresholdSeconds() {
        return this.DamageEventExpirationThresholdSeconds;
    }

    public int getChallengeDamageLogEndGracePeriodSeconds() {
        return this.ChallengeDamageLogEndGracePeriodSeconds;
    }

    public int getOwnershipDurationSeconds() {
        return this.OwnershipDurationSeconds;
    }

    public float getPhaseTwoHealthPercentageThreshold() {
        return this.PhaseTwoHealthPercentageThreshold;
    }

    public int getPhaseTwoInvulnerabilityDurationSeconds() {
        return this.PhaseTwoInvulnerabilityDurationSeconds;
    }

    public String toString() {
        return "SFDamageBasedPlayerVillageConfig{VillageControlPointConfigs=" + String.valueOf(this.VillageControlPointConfigs) + ", DamageNotificationThresholds=" + String.valueOf(this.DamageNotificationThresholds) + ", DamageNotificationCooldownSeconds=" + this.DamageNotificationCooldownSeconds + ", DamageEventExpirationThresholdSeconds=" + this.DamageEventExpirationThresholdSeconds + ", ChallengeDamageLogEndGracePeriodSeconds=" + this.ChallengeDamageLogEndGracePeriodSeconds + ", OwnershipDurationSeconds=" + this.OwnershipDurationSeconds + ", PhaseTwoHealthPercentageThreshold=" + this.PhaseTwoHealthPercentageThreshold + ", PhaseTwoInvulnerabilityDurationSeconds=" + this.PhaseTwoInvulnerabilityDurationSeconds + "}";
    }

    public SFDamageBasedVillageControlPointConfig getControlPointConfigByType(SFPlayerVillageType sFPlayerVillageType) {
        for (SFDamageBasedVillageControlPointConfig sFDamageBasedVillageControlPointConfig : this.VillageControlPointConfigs) {
            if (sFDamageBasedVillageControlPointConfig.getVillageType() != sFPlayerVillageType) continue;
            return sFDamageBasedVillageControlPointConfig;
        }
        return null;
    }
}

