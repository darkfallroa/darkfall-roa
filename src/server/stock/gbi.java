// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class gbi {
    public static String hcI;
    public static Map hcJ;
    public static List hcK;
    public static int hcL;
    private static ktd hcM;

    private gbi() {
    }

    public static void bas() {
        hcJ = kvs.cgz();
        hcK = kvs.cgy();
        hcL = 0;
    }

    public static void U(jtz jtz2) {
        Map map2 = hcM.f(jtz2, false);
        Collection collection = map2.values();
        for (kof kof2 : collection) {
            String string = kof2.getObjectDescriptionFilename().toLowerCase();
            rk rk2 = (rk)hcJ.get(string);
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
        hcM = new ktd();
    }
}

