// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bcp
extends bmu {
    private static long bxZ = 60L;
    private static long bya = bxZ * 60L;
    private static long byb = bya * 24L;

    protected bcp() {
    }

    public bcp(double d2) {
        super(d2);
    }

    @Override
    public String h() {
        StringBuilder stringBuilder = new StringBuilder();
        long l2 = (long)this.iX;
        long l3 = l2 / byb;
        long l4 = l2 / bya;
        long l5 = l2 / bxZ;
        l2 %= bxZ;
        if (l3 != 0L) {
            stringBuilder.append(l3);
            stringBuilder.append(' ');
            stringBuilder.append(l3 == 1L ? "day" : "days");
        }
        if (l4 != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(l4);
            stringBuilder.append(' ');
            stringBuilder.append(l4 == 1L ? "hour" : "hours");
        }
        if (l5 != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(l5);
            stringBuilder.append(' ');
            stringBuilder.append(l5 == 1L ? "minute" : "minutes");
        }
        if (l2 != 0L) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" and ");
            }
            stringBuilder.append(l2);
            stringBuilder.append(' ');
            stringBuilder.append(l2 == 1L ? "second" : "seconds");
        }
        return stringBuilder.toString();
    }
}

