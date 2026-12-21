// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="TimeRangeConfig")
public class SFTimeRangeConfig {
    private int StartHour = -1;
    private int StartMinute = -1;
    private int EndHour = -1;
    private int EndMinute = -1;

    public int getStartHour() {
        return this.StartHour;
    }

    public int getStartMinute() {
        return this.StartMinute;
    }

    public int getEndHour() {
        return this.EndHour;
    }

    public int getEndMinute() {
        return this.EndMinute;
    }

    public void copy(SFTimeRangeConfig sFTimeRangeConfig) {
        this.StartHour = sFTimeRangeConfig.getStartHour();
        this.StartMinute = sFTimeRangeConfig.getStartMinute();
        this.EndHour = sFTimeRangeConfig.getEndHour();
        this.EndMinute = sFTimeRangeConfig.getEndMinute();
    }

    public bmw buildTimeRange() {
        return bmw.aab(this.StartHour, this.StartMinute, this.EndHour, this.EndMinute);
    }

    public String toString() {
        return "SFTimeRangeConfig{StartHour=" + this.StartHour + ", StartMinute=" + this.StartMinute + ", EndHour=" + this.EndHour + ", EndMinute=" + this.EndMinute + "}";
    }
}

