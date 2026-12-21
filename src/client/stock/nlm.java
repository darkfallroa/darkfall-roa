// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;

public class nlm
extends nll {
    private static long buan = 60L;
    private static long buao = buan * 60L;
    private static long buap = buao * 24L;

    protected nlm() {
    }

    public nlm(double d) {
        super(d);
    }

    @Override
    public String fjh() {
        StringBuilder stringBuilder = new StringBuilder();
        long l = (long)this.buam;
        long l2 = TimeUnit.SECONDS.toDays(l);
        long l3 = TimeUnit.SECONDS.toHours(l) - TimeUnit.DAYS.toHours(l2);
        long l4 = TimeUnit.SECONDS.toMinutes(l) - TimeUnit.DAYS.toMinutes(l2) - TimeUnit.HOURS.toMinutes(l3);
        l = TimeUnit.SECONDS.toSeconds(l) - TimeUnit.DAYS.toSeconds(l2) - TimeUnit.HOURS.toSeconds(l3) - TimeUnit.MINUTES.toSeconds(l4);
        if (l2 != 0L) {
            stringBuilder.append(l2);
            stringBuilder.append(' ');
            stringBuilder.append(l2 == 1L ? "day" : "days");
        }
        if (l3 != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(l3);
            stringBuilder.append(' ');
            stringBuilder.append(l3 == 1L ? "hour" : "hours");
        }
        if (l4 != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(l4);
            stringBuilder.append(' ');
            stringBuilder.append(l4 == 1L ? "minute" : "minutes");
        }
        if (l != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" and ");
            }
            if (l2 == 0L && l3 == 0L && l4 == 0L) {
                stringBuilder.append(String.format("%.1f", nle.aac(this.buam, 1)));
            } else {
                stringBuilder.append(l);
            }
            stringBuilder.append(' ');
            stringBuilder.append(l == 1L ? "second" : "seconds");
        }
        return stringBuilder.toString();
    }
}

