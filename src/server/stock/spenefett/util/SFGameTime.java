// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.text.DecimalFormat;
import spenefett.util.SFGameTime$DayPeriods;

public class SFGameTime {
    public static final double ONE_MILLISECOND = 0.001;
    public static final double ONE_SECOND = 1.0;
    public static final double ONE_MINUTE = 60.0;
    public static final double FIVE_MINUES = 300.0;
    public static final double TEN_MINUTES = 600.0;
    public static final double HALF_HOUR = 1800.0;
    public static final double ONE_HOUR = 3600.0;
    public static final double ONE_DAY = 86400.0;
    public static final double ONE_WEEK = 604800.0;
    public static final double ONE_YEAR = 3.14496E7;
    private static final boolean bX = false;
    public static final long MS_ONE_SECOND = 1000L;
    public static final long MS_ONE_MINUTE = 60000L;
    public static final long MS_FIVE_MINUTES = 300000L;
    public static final long MS_TEN_MINUTES = 600000L;
    public static final long MS_HALF_HOUR = 1800000L;
    public static final long MS_ONE_HOUR = 3600000L;
    public static final long MS_ONE_DAY = 86400000L;
    public static final long MS_ONE_WEEK = 604800000L;
    public static final long MS_ONE_YEAR = 31449600000L;
    public final double FrameTime;
    public final double TotalTime;
    public final int TickCount;
    public final int OSTickCount;
    private SFGameTime$DayPeriods bY;
    protected static DecimalFormat ggi = new DecimalFormat("##0.0000");

    public SFGameTime() {
        this.FrameTime = 0.0;
        this.TotalTime = 0.0;
        this.TickCount = 0;
        this.OSTickCount = 0;
    }

    private SFGameTime(double d2, double d3, int n2) {
        this.FrameTime = d2;
        this.TotalTime = d3;
        this.TickCount = n2;
        this.OSTickCount = 0;
    }

    public SFGameTime(double d2, double d3, int n2, int n3) {
        this.FrameTime = d2;
        this.TotalTime = d3;
        this.TickCount = n2;
        this.OSTickCount = n3;
    }

    public int getCurrentPhysicsStep() {
        return dgt.ab(this.TotalTime);
    }

    public SFGameTime copy() {
        return new SFGameTime(this.FrameTime, this.TotalTime, this.TickCount, this.OSTickCount);
    }

    public String toString() {
        return "TotalTime: " + ggi.format(this.TotalTime) + ", FrameTime: " + this.FrameTime + ", TickCount: " + this.TickCount;
    }

    public static int getNumberOfYears(double d2) {
        return (int)(d2 / 3.14496E7);
    }

    public static int getNumberOfWeeks(double d2) {
        return (int)(d2 / 604800.0);
    }

    public static int getNumberOfDays(double d2) {
        return (int)(d2 / 86400.0);
    }

    public static int getNumberOfHours(double d2) {
        return (int)(d2 / 3600.0);
    }

    public static int getNumberOfMinutes(double d2) {
        return (int)(d2 / 60.0);
    }

    public static double getNumberOfMinutesDouble(double d2) {
        return d2 / 60.0;
    }

    public static String getFormattedDateStringFromSeconds(double d2) {
        if (d2 <= 0.0) {
            return "00:00:00";
        }
        double d3 = d2;
        int n2 = SFGameTime.getNumberOfDays(d3);
        int n3 = SFGameTime.getNumberOfHours(d3 -= (double)n2 * 86400.0);
        int n4 = SFGameTime.getNumberOfMinutes(d3 -= (double)n3 * 3600.0);
        int n5 = (int)(d3 -= (double)n4 * 60.0);
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 > 0) {
            if (n2 < 10) {
                stringBuilder.append('0');
            }
            stringBuilder.append(n2);
            stringBuilder.append(':');
        }
        if (n3 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n3);
        stringBuilder.append(':');
        if (n4 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n4);
        stringBuilder.append(':');
        if (n5 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n5);
        return stringBuilder.toString();
    }

    public static double getSecondsFromString(String string) {
        String[] stringArray = string.split(":");
        double d2 = 0.0;
        if (stringArray.length == 4) {
            d2 = (double)Integer.parseInt(stringArray[0]) * 86400.0;
            d2 += (double)Integer.parseInt(stringArray[1]) * 3600.0;
            d2 += (double)Integer.parseInt(stringArray[2]) * 60.0;
            d2 += (double)Integer.parseInt(stringArray[3]) * 1.0;
        } else if (stringArray.length == 3) {
            d2 = (double)Integer.parseInt(stringArray[0]) * 3600.0;
            d2 += (double)Integer.parseInt(stringArray[1]) * 60.0;
            d2 += (double)Integer.parseInt(stringArray[2]) * 1.0;
        }
        return d2;
    }

    public SFGameTime$DayPeriods getDayPeriod() {
        int n2 = this.getTimeInDay();
        if ((n2 /= 60) >= 259 && n2 < 360) {
            return SFGameTime$DayPeriods.MORNING;
        }
        if (n2 >= 360 && n2 < 1296) {
            return SFGameTime$DayPeriods.DAY;
        }
        if (n2 >= 1296 && n2 < 1440) {
            return SFGameTime$DayPeriods.EVENING;
        }
        if (n2 >= 0 && n2 < 28) {
            return SFGameTime$DayPeriods.EVENING;
        }
        if (n2 >= 28 && n2 < 259) {
            return SFGameTime$DayPeriods.NIGHT;
        }
        return SFGameTime$DayPeriods.DAY;
    }

    public int getTimeInDay() {
        double d2 = this.TotalTime;
        double d3 = 50400.0 + d2 * hip.ikP;
        double d4 = d3 % 86400.0;
        return (int)d4;
    }
}

