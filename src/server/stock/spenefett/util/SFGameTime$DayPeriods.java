// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFGameTime$DayPeriods {
    MORNING,
    DAY,
    EVENING,
    NIGHT;

    public static final List Values;

    public static int getOrdinal(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        return Values.indexOf((Object)sFGameTime$DayPeriods);
    }

    public static SFGameTime$DayPeriods getValue(String string) {
        for (SFGameTime$DayPeriods sFGameTime$DayPeriods : Values) {
            if (!sFGameTime$DayPeriods.name().equalsIgnoreCase(string)) continue;
            return sFGameTime$DayPeriods;
        }
        return null;
    }

    public static boolean[] getPeriodsAsBooleans() {
        boolean[] blArray = new boolean[Values.size()];
        Arrays.fill(blArray, true);
        return blArray;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFGameTime$DayPeriods.class.getEnumConstants()));
    }
}

