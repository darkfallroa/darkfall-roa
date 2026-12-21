// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class row {
    private final Map cpid = new HashMap();
    private final long cpie;

    public row(long l) {
        this.cpie = l;
    }

    public boolean aaa(String string, boolean bl, long l) {
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return false;
        }
        Long l2 = (Long)this.cpid.get(string2);
        if (bl) {
            if (l2 != null && l2 == Long.MAX_VALUE) {
                return false;
            }
            this.cpid.put(string2, Long.MAX_VALUE);
            return true;
        }
        if (l2 == null || l2 != Long.MAX_VALUE) {
            return false;
        }
        this.cpid.put(string2, l + this.cpie);
        return true;
    }

    public boolean aai(String string, long l) {
        Long l2 = (Long)this.cpid.get(qcg.normalizeTileCode(string));
        return l2 != null && l < l2;
    }

    public long xjq() {
        long l = Long.MAX_VALUE;
        for (Long l2 : this.cpid.values()) {
            if (l2 >= l) continue;
            l = l2;
        }
        return l;
    }

    public boolean afj(long l) {
        boolean bl = false;
        Iterator iterator = this.cpid.values().iterator();
        while (iterator.hasNext()) {
            if ((Long)iterator.next() > l) continue;
            iterator.remove();
            bl = true;
        }
        return bl;
    }
}

