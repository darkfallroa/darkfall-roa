// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Date;
import java.util.GregorianCalendar;

public class bko
extends byh {
    public static final String cAg = "java::";
    public static final String cAh = "Modules::Application";
    public static final String cAi = "Instance ID";
    private fzq cAj = null;
    private DecimalFormat cAk = null;
    private DecimalFormat cAl = null;

    public bko(fzq fzq2, int n2) {
        super(n2);
        this.cAj = fzq2;
        this.cAk = new DecimalFormat("00");
        this.cAk.setMaximumIntegerDigits(2);
        this.cAl = new DecimalFormat("0000");
        this.cAl.setMaximumIntegerDigits(4);
    }

    @Override
    protected void eb(String string) {
        int n2;
        byte[] byArray = string.getBytes();
        byte by2 = byArray[0];
        long l2 = 0L;
        for (n2 = 0; n2 < 8; ++n2) {
            l2 |= (long)(byArray[13 + n2] & 0xFF) << 8 * n2;
        }
        n2 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            n2 |= (byArray[9 + i2] & 0xFF) << 4 * i2;
        }
        long l3 = 0L;
        for (int i3 = 0; i3 < 8; ++i3) {
            l3 |= (long)(byArray[13 + i3] & 0xFF) << 8 * i3;
        }
        String string2 = this.h(l2);
        int n3 = 21;
        String string3 = null;
        String string4 = null;
        for (int i4 = n3; i4 < byArray.length; ++i4) {
            byte[] byArray2;
            if (byArray[i4] != 0) continue;
            if (string3 == null) {
                byArray2 = new byte[i4 - n3];
                System.arraycopy(byArray, n3, byArray2, 0, byArray2.length);
                string3 = new String(byArray2);
                n3 = i4 + 1;
                continue;
            }
            byArray2 = new byte[i4 - n3];
            System.arraycopy(byArray, n3, byArray2, 0, byArray2.length);
            string4 = new String(byArray2);
            if (string3.equals(cAh) && string4.equals(cAi)) {
                this.cAj.bAn();
            }
            if (string3.startsWith(cAg)) {
                string3 = string3.substring(cAg.length());
            }
            this.cAj.a(string2, "", (int)by2, string3, string4);
            return;
        }
    }

    private String h(long l2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(l2 / 1000L));
        this.cAk = new DecimalFormat("##");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(this.cAk.format(gregorianCalendar.get(10)));
        stringBuilder.append(":");
        stringBuilder.append(this.cAk.format(gregorianCalendar.get(12)));
        stringBuilder.append(":");
        stringBuilder.append(this.cAk.format(gregorianCalendar.get(13)));
        stringBuilder.append(".");
        stringBuilder.append(this.cAl.format(gregorianCalendar.get(14)));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

