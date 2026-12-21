// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.playervillage.config;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;

@XStreamAlias(value="VillageControlPointConfig")
public class SFDamageBasedVillageControlPointConfig {
    private int VillageTypeOrdinal = 0;
    private float MaxHealth = 500.0f;
    private float HealthRegenerationPerSecond = 5.0f;
    private int HealthRegenerationFrequency = 10;

    public SFPlayerVillageType getVillageType() {
        if (SFPlayerVillageType.isValidOrdinal(this.VillageTypeOrdinal)) {
            return SFPlayerVillageType.getValueByOrdinal(this.VillageTypeOrdinal);
        }
        return SFPlayerVillageType.UNKNOWN_VILLAGE;
    }

    public float getMaxHealth() {
        return this.MaxHealth;
    }

    public float getHealthRegenerationPerSecond() {
        return this.HealthRegenerationPerSecond;
    }

    public int getHealthRegenerationFrequency() {
        return this.HealthRegenerationFrequency;
    }

    public String toString() {
        return "SFDamageBasedVillageControlPointConfig{VillageType=" + String.valueOf((Object)this.getVillageType()) + ", MaxHealth=" + this.MaxHealth + ", HealthRegenerationPerSecond=" + this.HealthRegenerationPerSecond + ", HealthRegenerationFrequency=" + this.HealthRegenerationFrequency + "}";
    }

    public void copy(SFDamageBasedVillageControlPointConfig sFDamageBasedVillageControlPointConfig) {
        this.VillageTypeOrdinal = sFDamageBasedVillageControlPointConfig.VillageTypeOrdinal;
        this.MaxHealth = sFDamageBasedVillageControlPointConfig.MaxHealth;
        this.HealthRegenerationPerSecond = sFDamageBasedVillageControlPointConfig.HealthRegenerationPerSecond;
        this.HealthRegenerationFrequency = sFDamageBasedVillageControlPointConfig.HealthRegenerationFrequency;
    }
}

