// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class qxv {
    private static final int cjyj = 200;
    private static final long cjyk = 600000L;
    private static final long cjyl = 30000L;
    private static final int cjym = 3;
    public static final qxv cjyn = new qxv();
    private final Deque cjyo = new ArrayDeque();
    private final Map cjyp = new HashMap();

    private qxv() {
    }

    public final void eps(int n) {
        Integer n2 = n;
        if (!this.cjyp.containsKey(n2)) {
            this.cjyp.put(n2, System.currentTimeMillis());
        }
    }

    public final void aaa(int n, String string, float f, float f2) {
        if (f <= 0.0f) {
            return;
        }
        this.cjyo.addFirst(new qxw(n, string, f, f2, System.currentTimeMillis()));
        while (this.cjyo.size() > 200) {
            this.cjyo.removeLast();
        }
    }

    public final List vwt() {
        return new ArrayList(this.cjyo);
    }

    public final boolean vwu() {
        return this.cjyo.isEmpty();
    }

    public final float ept(int n) {
        long l = System.currentTimeMillis();
        long l2 = l - 600000L;
        float f = 0.0f;
        int n2 = 0;
        for (qxw qxw2 : this.cjyo) {
            if (qxw2.cjyt < l2) break;
            if (qxw2.cjyq != n) continue;
            f += qxw2.bdlm;
            ++n2;
        }
        if (f <= 0.0f || n2 < 3) {
            return 0.0f;
        }
        Long l3 = (Long)this.cjyp.get(n);
        long l4 = l3 == null ? l2 : Math.max(l2, l3);
        long l5 = l - l4;
        if (l5 < 30000L) {
            return 0.0f;
        }
        return f * (3600000.0f / (float)l5);
    }
}

