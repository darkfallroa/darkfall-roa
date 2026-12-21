// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Date;
import java.util.GregorianCalendar;

public class mvn
extends nhf {
    public static final String bnrq = "java::";
    public static final String bnrr = "Modules::Application";
    public static final String bnrs = "Instance ID";
    private mvu bnrt = null;
    private DecimalFormat bnru = null;
    private DecimalFormat bnrv = null;

    public mvn(mvu mvu2, int n) {
        super(n);
        this.bnrt = mvu2;
        this.bnru = new DecimalFormat("00");
        this.bnru.setMaximumIntegerDigits(2);
        this.bnrv = new DecimalFormat("0000");
        this.bnrv.setMaximumIntegerDigits(4);
    }

    @Override
    protected void bnw(String string) {
        int n;
        byte[] byArray = string.getBytes();
        byte by = byArray[0];
        long l = 0L;
        for (n = 0; n < 8; ++n) {
            l |= (long)(byArray[13 + n] & 0xFF) << 8 * n;
        }
        n = 0;
        for (int i = 0; i < 4; ++i) {
            n |= (byArray[9 + i] & 0xFF) << 4 * i;
        }
        long l2 = 0L;
        for (int i = 0; i < 8; ++i) {
            l2 |= (long)(byArray[13 + i] & 0xFF) << 8 * i;
        }
        String string2 = this.acc(l);
        int n2 = 21;
        String string3 = null;
        String string4 = null;
        for (int i = n2; i < byArray.length; ++i) {
            byte[] byArray2;
            if (byArray[i] != 0) continue;
            if (string3 == null) {
                byArray2 = new byte[i - n2];
                System.arraycopy(byArray, n2, byArray2, 0, byArray2.length);
                string3 = new String(byArray2);
                n2 = i + 1;
                continue;
            }
            byArray2 = new byte[i - n2];
            System.arraycopy(byArray, n2, byArray2, 0, byArray2.length);
            string4 = new String(byArray2);
            if (string3.equals(bnrr) && string4.equals(bnrs)) {
                this.bnrt.rtw();
            }
            if (string3.startsWith(bnrq)) {
                string3 = string3.substring(bnrq.length());
            }
            this.bnrt.aaa(string2, "", (int)by, string3, string4);
            return;
        }
    }

    private String acc(long l) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(l / 1000L));
        this.bnru = new DecimalFormat("##");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(this.bnru.format(gregorianCalendar.get(10)));
        stringBuilder.append(":");
        stringBuilder.append(this.bnru.format(gregorianCalendar.get(12)));
        stringBuilder.append(":");
        stringBuilder.append(this.bnru.format(gregorianCalendar.get(13)));
        stringBuilder.append(".");
        stringBuilder.append(this.bnrv.format(gregorianCalendar.get(14)));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

