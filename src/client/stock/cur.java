// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class cur {
    private static final int row = 256;
    public static final int rox = 257;
    private static Map roy = ner.rzk();
    private static cur roz = new cur();

    public static cur hfi() {
        return roz;
    }

    public static String bjw(int n) {
        cus cus2 = (cus)roy.get(n);
        if (cus2 == null) {
            return null;
        }
        return cus2.rpc;
    }

    public static int aon(String string) {
        if (string == null) {
            return -1;
        }
        cus cus2 = (cus)roy.get(string);
        if (cus2 != null) {
            return cus2.rpb;
        }
        return -1;
    }

    private static void aaa(cus cus2) {
        Integer n = new Integer(cus2.rpb);
        assert (!roy.containsKey(n));
        assert (!roy.containsKey(cus2.rpc));
        roy.put(n, cus2);
        roy.put(cus2.rpc, cus2);
    }

    private cur() {
    }

    public void initialize() {
        this.hfj();
    }

    private void hfj() {
        cur.aaa(new cus(this, 257, "pf_Test Of System"));
    }
}

