// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import dfhost.world.WorldDayClock;
import java.text.DecimalFormat;
import spenefett.util.SFGameTime;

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
    private DayPeriods bY;
    protected static DecimalFormat ggi = new DecimalFormat("##0.0000");

    public SFGameTime() {
        this.FrameTime = 0.0;
        this.TotalTime = 0.0;
        this.TickCount = 0;
        this.OSTickCount = 0;
    }

    private SFGameTime(double d, double d2, int n) {
        this.FrameTime = d;
        this.TotalTime = d2;
        this.TickCount = n;
        this.OSTickCount = 0;
    }

    public SFGameTime(double d, double d2, int n, int n2) {
        this.FrameTime = d;
        this.TotalTime = d2;
        this.TickCount = n;
        this.OSTickCount = n2;
    }

    public int getCurrentPhysicsStep() {
        return dgt.ab((double)this.TotalTime);
    }

    public SFGameTime copy() {
        return new SFGameTime(this.FrameTime, this.TotalTime, this.TickCount, this.OSTickCount);
    }

    public String toString() {
        return "TotalTime: " + ggi.format(this.TotalTime) + ", FrameTime: " + this.FrameTime + ", TickCount: " + this.TickCount;
    }

    public static int getNumberOfYears(double d) {
        return (int)(d / 3.14496E7);
    }

    public static int getNumberOfWeeks(double d) {
        return (int)(d / 604800.0);
    }

    public static int getNumberOfDays(double d) {
        return (int)(d / 86400.0);
    }

    public static int getNumberOfHours(double d) {
        return (int)(d / 3600.0);
    }

    public static int getNumberOfMinutes(double d) {
        return (int)(d / 60.0);
    }

    public static double getNumberOfMinutesDouble(double d) {
        return d / 60.0;
    }

    public static String getFormattedDateStringFromSeconds(double d) {
        if (d <= 0.0) {
            return "00:00:00";
        }
        double d2 = d;
        int n = SFGameTime.getNumberOfDays(d2);
        int n2 = SFGameTime.getNumberOfHours(d2 -= (double)n * 86400.0);
        int n3 = SFGameTime.getNumberOfMinutes(d2 -= (double)n2 * 3600.0);
        int n4 = (int)(d2 -= (double)n3 * 60.0);
        StringBuilder stringBuilder = new StringBuilder();
        if (n > 0) {
            if (n < 10) {
                stringBuilder.append('0');
            }
            stringBuilder.append(n);
            stringBuilder.append(':');
        }
        if (n2 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n2);
        stringBuilder.append(':');
        if (n3 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n3);
        stringBuilder.append(':');
        if (n4 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n4);
        return stringBuilder.toString();
    }

    public static double getSecondsFromString(String string) {
        String[] stringArray = string.split(":");
        double d = 0.0;
        if (stringArray.length == 4) {
            d = (double)Integer.parseInt(stringArray[0]) * 86400.0;
            d += (double)Integer.parseInt(stringArray[1]) * 3600.0;
            d += (double)Integer.parseInt(stringArray[2]) * 60.0;
            d += (double)Integer.parseInt(stringArray[3]) * 1.0;
        } else if (stringArray.length == 3) {
            d = (double)Integer.parseInt(stringArray[0]) * 3600.0;
            d += (double)Integer.parseInt(stringArray[1]) * 60.0;
            d += (double)Integer.parseInt(stringArray[2]) * 1.0;
        }
        return d;
    }

    public DayPeriods getDayPeriod() {
        int n = this.getTimeInDay();
        if ((n /= 60) >= 259 && n < 360) {
            return DayPeriods.MORNING;
        }
        if (n >= 360 && n < 1296) {
            return DayPeriods.DAY;
        }
        if (n >= 1296 && n < 1440) {
            return DayPeriods.EVENING;
        }
        if (n >= 0 && n < 28) {
            return DayPeriods.EVENING;
        }
        if (n >= 28 && n < 259) {
            return DayPeriods.NIGHT;
        }
        return DayPeriods.DAY;
    }

    public int getTimeInDay() {
        double d = this.TotalTime;
        double d2 = 50400.0 + d * hip.ikP;
        double d3 = d2 % 86400.0;
        return WorldDayClock.phase((int)d3);
    }
}

