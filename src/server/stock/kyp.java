// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class kyp {
    public static String hcI;
    public static Map hcJ;
    public static List hcK;
    public static int hcL;
    private static rq kPM;
    private static ktd hcM;

    private kyp() {
    }

    public static void bas() {
        hcJ = kvs.cgz();
        hcK = kvs.cgy();
        hcL = 0;
    }

    public static void bl(List list) {
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz jtz2 = (jtz)list.get(i2);
            if (!jtz2.exists() || !jtz2.isFile()) continue;
            String string = kPM.k(jtz2);
            rk rk2 = (rk)hcJ.get(string = string.toLowerCase());
            if (rk2 == null) {
                rk2 = new rk(string, 0);
            }
            rk2.bN(rk2.mt() + 1);
            hcJ.put(string, rk2);
            ++hcL;
        }
    }

    static {
        hcJ = kvs.cgz();
        hcK = kvs.cgy();
        hcL = 0;
        kPM = new rq();
        hcM = new ktd();
    }
}

