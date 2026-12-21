// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFGameTime$DayPeriods
extends Enum {
    public static final /* enum */ SFGameTime$DayPeriods MORNING = new SFGameTime$DayPeriods("MORNING", 0);
    public static final /* enum */ SFGameTime$DayPeriods DAY = new SFGameTime$DayPeriods("DAY", 1);
    public static final /* enum */ SFGameTime$DayPeriods EVENING = new SFGameTime$DayPeriods("EVENING", 2);
    public static final /* enum */ SFGameTime$DayPeriods NIGHT = new SFGameTime$DayPeriods("NIGHT", 3);
    public static final List Values;
    private static final /* synthetic */ SFGameTime$DayPeriods[] btbo;

    public static SFGameTime$DayPeriods[] values() {
        return (SFGameTime$DayPeriods[])btbo.clone();
    }

    public static SFGameTime$DayPeriods valueOf(String string) {
        return Enum.valueOf(SFGameTime$DayPeriods.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGameTime$DayPeriods() {
        void var2_-1;
        void var1_-1;
    }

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

    private static /* synthetic */ SFGameTime$DayPeriods[] sbs() {
        return new SFGameTime$DayPeriods[]{MORNING, DAY, EVENING, NIGHT};
    }

    static {
        btbo = SFGameTime$DayPeriods.sbs();
        Values = Collections.unmodifiableList(Arrays.asList((SFGameTime$DayPeriods[])SFGameTime$DayPeriods.class.getEnumConstants()));
    }
}

