// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.playervillage.config;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

@XStreamAlias(value="SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig")
public class SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig {
    @XStreamAlias(value="VulnerableTimeRanges")
    private List VulnerableTimeRanges;
    @XStreamAlias(value="RotationEnabled")
    private boolean RotationEnabled = false;
    @XStreamAlias(value="RotationSubSlotMinutes")
    private int RotationSubSlotMinutes = 60;
    @XStreamAlias(value="NumberOfGroups")
    private int NumberOfGroups = 1;

    public static Class[] getSubclasses() {
        return new Class[]{SFTimeRangeConfig.class};
    }

    public String toString() {
        return "SFDamageBasedPlayerVillageConfig{, VulnerableTimeRanges=" + String.valueOf(this.VulnerableTimeRanges) + "}";
    }

    public List buildSortedVulnerableTimeRanges() {
        return bmw.abm(this.VulnerableTimeRanges);
    }

    public int getTotalVulnerableSecondsPerDay() {
        return bmw.abn(this.VulnerableTimeRanges);
    }

    public List getVulnerableTimeRanges() {
        return this.VulnerableTimeRanges;
    }

    public boolean isRotationEnabled() {
        return this.RotationEnabled;
    }

    public int getRotationSubSlotMinutes() {
        return this.RotationSubSlotMinutes;
    }

    public int getNumberOfGroups() {
        return this.NumberOfGroups;
    }
}

