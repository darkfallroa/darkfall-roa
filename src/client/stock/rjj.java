// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.IsoFields;

public final class rjj {
    public static final int cndo = 0;
    public static final int cndp = 1;
    public static final int cndq = 2;
    public static final int cndr = 3;
    public static final int cnds = 4;

    private rjj() {
    }

    public static boolean exq(int n) {
        return n >= 0 && n < 4;
    }

    public static int aag(int n, long l) {
        if (!rjj.exq(n)) {
            return -1;
        }
        if (n == 3) {
            return 0;
        }
        LocalDate localDate = Instant.ofEpochMilli(l).atZone(ZoneOffset.UTC).toLocalDate();
        if (n == 0) {
            return localDate.getYear() * 10000 + localDate.getMonthValue() * 100 + localDate.getDayOfMonth();
        }
        if (n == 1) {
            return localDate.get(IsoFields.WEEK_BASED_YEAR) * 100 + localDate.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        }
        return localDate.getYear() * 100 + localDate.getMonthValue();
    }
}

