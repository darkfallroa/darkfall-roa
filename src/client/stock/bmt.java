// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.city.SFRaceFactionCityConfig;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

public class bmt
implements Comparator {
    public bmt(SFRaceFactionCityConfig sFRaceFactionCityConfig) {
    }

    public int aaa(SFTimeRangeConfig sFTimeRangeConfig, SFTimeRangeConfig sFTimeRangeConfig2) {
        if (sFTimeRangeConfig.getStartHour() == sFTimeRangeConfig2.getStartHour()) {
            return sFTimeRangeConfig.getStartMinute() - sFTimeRangeConfig2.getStartMinute();
        }
        return sFTimeRangeConfig.getStartHour() - sFTimeRangeConfig2.getStartHour();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFTimeRangeConfig)object, (SFTimeRangeConfig)object2);
    }
}

