// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class ntt {
    public static final TimeZone bvrh = TimeZone.getTimeZone("UTC");

    public static Calendar sxb() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance(bvrh);
        calendar.setTime(date);
        return calendar;
    }

    public static Calendar aaf(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    public static String aag(Calendar calendar) {
        Calendar calendar2 = ntt.aaf(calendar);
        if (calendar2 == null) {
            return "";
        }
        int n = calendar2.get(11);
        int n2 = calendar2.get(12);
        return (n < 10 ? "0" : "") + n + ":" + (n2 < 10 ? "0" : "") + n2;
    }

    public static String ysu() {
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone == null) {
            return "";
        }
        String string = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
        return string == null ? "" : string;
    }

    public static Calendar ake(int n, int n2) {
        Calendar calendar = Calendar.getInstance(bvrh);
        calendar.set(11, n);
        calendar.set(12, n2);
        calendar.set(13, 0);
        return calendar;
    }

    public static Calendar aaa(Calendar calendar) {
        Calendar calendar2 = ntt.aac(calendar);
        calendar2.add(10, 24);
        return calendar2;
    }

    public static Calendar aab(Calendar calendar) {
        Calendar calendar2 = ntt.aac(calendar);
        calendar2.add(10, -24);
        return calendar2;
    }

    public static Calendar aac(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(bvrh);
        calendar2.set(1, calendar.get(1));
        calendar2.set(2, calendar.get(2));
        calendar2.set(5, calendar.get(5));
        calendar2.set(11, calendar.get(11));
        calendar2.set(12, calendar.get(12));
        calendar2.set(13, calendar.get(13));
        return calendar2;
    }

    public static boolean aaa(Calendar calendar, Calendar calendar2) {
        return ntt.aaa(ntt.sxb(), calendar, calendar2);
    }

    public static boolean aaa(Calendar calendar, Calendar calendar2, Calendar calendar3) {
        return calendar.compareTo(calendar2) >= 0 && calendar.compareTo(calendar3) < 0;
    }

    public static long aad(Calendar calendar) {
        Calendar calendar2 = ntt.sxb();
        if (calendar.compareTo(calendar2) <= 0) {
            return 0L;
        }
        return calendar.getTimeInMillis() - calendar2.getTimeInMillis();
    }
}

