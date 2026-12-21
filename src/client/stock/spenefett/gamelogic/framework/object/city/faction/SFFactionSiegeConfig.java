// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city.faction;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Config")
public class SFFactionSiegeConfig {
    private int LeaveWindowSeconds = 300;
    private int PreparationSeconds = 3600;
    private int SiegeSeconds = 3600;
    private int CooldownSeconds = 86400;
    private int CooldownWarmupSeconds = 120;
    private int DebugLeaveWindowSeconds = 30;
    private int DebugPreparationSeconds = 120;
    private int DebugSiegeSeconds = 180;
    private int DebugCooldownSeconds = 600;
    private int DebugCooldownWarmupSeconds = 90;
    private double ReserveTimeoutSeconds = 10.0;
    private float PreparationTowerDamageMultiplier = 6.0f;
    private float PreparationTowerRadiusMultiplier = 2.0f;

    public void copy(SFFactionSiegeConfig sFFactionSiegeConfig) {
        if (sFFactionSiegeConfig == null) {
            return;
        }
        if (sFFactionSiegeConfig.LeaveWindowSeconds > 0) {
            this.LeaveWindowSeconds = sFFactionSiegeConfig.LeaveWindowSeconds;
        }
        if (sFFactionSiegeConfig.PreparationSeconds > 0) {
            this.PreparationSeconds = sFFactionSiegeConfig.PreparationSeconds;
        }
        if (sFFactionSiegeConfig.SiegeSeconds > 0) {
            this.SiegeSeconds = sFFactionSiegeConfig.SiegeSeconds;
        }
        if (sFFactionSiegeConfig.CooldownSeconds > 0) {
            this.CooldownSeconds = sFFactionSiegeConfig.CooldownSeconds;
        }
        if (sFFactionSiegeConfig.CooldownWarmupSeconds > 0) {
            this.CooldownWarmupSeconds = sFFactionSiegeConfig.CooldownWarmupSeconds;
        }
        if (sFFactionSiegeConfig.DebugLeaveWindowSeconds > 0) {
            this.DebugLeaveWindowSeconds = sFFactionSiegeConfig.DebugLeaveWindowSeconds;
        }
        if (sFFactionSiegeConfig.DebugPreparationSeconds > 0) {
            this.DebugPreparationSeconds = sFFactionSiegeConfig.DebugPreparationSeconds;
        }
        if (sFFactionSiegeConfig.DebugSiegeSeconds > 0) {
            this.DebugSiegeSeconds = sFFactionSiegeConfig.DebugSiegeSeconds;
        }
        if (sFFactionSiegeConfig.DebugCooldownSeconds > 0) {
            this.DebugCooldownSeconds = sFFactionSiegeConfig.DebugCooldownSeconds;
        }
        if (sFFactionSiegeConfig.DebugCooldownWarmupSeconds > 0) {
            this.DebugCooldownWarmupSeconds = sFFactionSiegeConfig.DebugCooldownWarmupSeconds;
        }
        if (sFFactionSiegeConfig.ReserveTimeoutSeconds > 0.0) {
            this.ReserveTimeoutSeconds = sFFactionSiegeConfig.ReserveTimeoutSeconds;
        }
        if (sFFactionSiegeConfig.PreparationTowerDamageMultiplier > 0.0f) {
            this.PreparationTowerDamageMultiplier = sFFactionSiegeConfig.PreparationTowerDamageMultiplier;
        }
        if (sFFactionSiegeConfig.PreparationTowerRadiusMultiplier > 0.0f) {
            this.PreparationTowerRadiusMultiplier = sFFactionSiegeConfig.PreparationTowerRadiusMultiplier;
        }
    }

    public long getLeaveWindowMs() {
        return this.getLeaveWindowMs(false);
    }

    public long getLeaveWindowMs(boolean bl) {
        return 1000L * (long)(bl ? this.DebugLeaveWindowSeconds : this.LeaveWindowSeconds);
    }

    public long getPreparationMs() {
        return this.getPreparationMs(false);
    }

    public long getPreparationMs(boolean bl) {
        return 1000L * (long)(bl ? this.DebugPreparationSeconds : this.PreparationSeconds);
    }

    public long getSiegeMs() {
        return this.getSiegeMs(false);
    }

    public long getSiegeMs(boolean bl) {
        return 1000L * (long)(bl ? this.DebugSiegeSeconds : this.SiegeSeconds);
    }

    public long getCooldownMs() {
        return this.getCooldownMs(false);
    }

    public long getCooldownMs(boolean bl) {
        return 1000L * (long)(bl ? this.DebugCooldownSeconds : this.CooldownSeconds);
    }

    public long getCooldownWarmupMs() {
        return this.getCooldownWarmupMs(false);
    }

    public long getCooldownWarmupMs(boolean bl) {
        return 1000L * (long)(bl ? this.DebugCooldownWarmupSeconds : this.CooldownWarmupSeconds);
    }

    public double getReserveTimeoutSeconds() {
        return this.ReserveTimeoutSeconds;
    }

    public float getPreparationTowerDamageMultiplier() {
        return this.PreparationTowerDamageMultiplier;
    }

    public float getPreparationTowerRadiusMultiplier() {
        return this.PreparationTowerRadiusMultiplier;
    }

    public String toString() {
        return "SFFactionSiegeConfig{LeaveWindowSeconds=" + this.LeaveWindowSeconds + ", PreparationSeconds=" + this.PreparationSeconds + ", SiegeSeconds=" + this.SiegeSeconds + ", CooldownSeconds=" + this.CooldownSeconds + ", CooldownWarmupSeconds=" + this.CooldownWarmupSeconds + ", DebugLeaveWindowSeconds=" + this.DebugLeaveWindowSeconds + ", DebugPreparationSeconds=" + this.DebugPreparationSeconds + ", DebugSiegeSeconds=" + this.DebugSiegeSeconds + ", DebugCooldownSeconds=" + this.DebugCooldownSeconds + ", DebugCooldownWarmupSeconds=" + this.DebugCooldownWarmupSeconds + ", ReserveTimeoutSeconds=" + this.ReserveTimeoutSeconds + ", PreparationTowerDamageMultiplier=" + this.PreparationTowerDamageMultiplier + ", PreparationTowerRadiusMultiplier=" + this.PreparationTowerRadiusMultiplier + ", DebugColumn=false}";
    }
}

