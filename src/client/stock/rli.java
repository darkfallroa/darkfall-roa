// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class rli {
    public static final int[] cnrh = new int[]{15, 30, 60};
    public static final int cnri = 1;
    public static final int cnrj = 2;
    public static final int cnrk = 3;
    private static final int cnrl = 1000;
    private static final int cnrm = 0;
    private static final int cnrn = -1;

    private rli() {
    }

    public static boolean exq(int n) {
        return n == 1 || n == 2 || n == 3;
    }

    public static int ano(int n, int n2) {
        if (n == 1) {
            return 1000 + n2;
        }
        if (n == 2) {
            return 0 + n2;
        }
        return -1;
    }

    public static int ezi(int n) {
        if (n < 0) {
            return 3;
        }
        return n >= 1000 ? 1 : 2;
    }

    public static int ezj(int n) {
        if (n < 0) {
            return 0;
        }
        return n >= 1000 ? n - 1000 : n - 0;
    }

    public static boolean ezk(int n) {
        for (int n2 : cnrh) {
            if (n2 != n) continue;
            return true;
        }
        return false;
    }

    public static int acj(Map map2) {
        int n = 0;
        for (Integer n2 : map2.values()) {
            if (n2 == null || n2 <= n) continue;
            n = n2;
        }
        return n;
    }

    public static List ack(Map map2) {
        ArrayList arrayList = new ArrayList();
        int n = rli.acj(map2);
        if (n <= 0) {
            return arrayList;
        }
        for (Map.Entry entry : map2.entrySet()) {
            if (entry.getValue() == null || (Integer)entry.getValue() != n) continue;
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }
}

