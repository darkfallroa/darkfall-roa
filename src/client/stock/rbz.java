// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Map;

public final class rbz {
    public final int cldz;
    public final int[] clea;
    public final Map cleb;
    public final Map cpkh;

    rbz(int n, int[] nArray, Map map2, Map map3) {
        this.cldz = n;
        this.clea = nArray;
        this.cleb = Collections.unmodifiableMap(map2);
        this.cpkh = Collections.unmodifiableMap(map3);
    }

    public boolean weo() {
        for (int i = 0; i < this.clea.length; ++i) {
            if (this.clea[i] == 0) continue;
            return true;
        }
        return !this.cleb.isEmpty();
    }
}

