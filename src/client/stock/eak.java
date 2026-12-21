// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.TimeZone;

public class eak {
    public static final int aavo = 10;
    public static final long aavp = 86400000L;
    public static final int aavq = 2;
    public static final long aavr = 604800000L;

    public static long aab(long l, long l2) {
        if (l == 0L) {
            return 0L;
        }
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(l);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        if (l2 == 86400000L) {
            if (calendar.get(11) < 10) {
                calendar.add(5, -1);
            }
            calendar.set(11, 10);
            return calendar.getTimeInMillis();
        }
        if (l2 == 604800000L) {
            if (calendar.get(7) == 2 && calendar.get(11) < 10) {
                calendar.add(5, -7);
            } else {
                int n = calendar.get(7) - 2;
                if (n < 0) {
                    calendar.add(5, -7);
                }
                calendar.add(5, -n);
            }
            calendar.set(11, 10);
            return calendar.getTimeInMillis();
        }
        return l;
    }
}

