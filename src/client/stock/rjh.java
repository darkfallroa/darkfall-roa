// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class rjh {
    public static final int cndl = 0xFFFFFF;
    private final Map cndm = new LinkedHashMap();
    private int azzy = 0;

    public synchronized int aaa(Object object, long l) {
        int n = this.azzy & 0xFFFFFF;
        this.azzy = this.azzy + 1 & 0xFFFFFF;
        this.cndm.put(n, new rji(object, l));
        return n;
    }

    public synchronized Object exp(int n) {
        rji rji2 = (rji)this.cndm.remove(n & 0xFFFFFF);
        return rji2 == null ? null : rji2.bodp;
    }

    public synchronized List aai(long l, long l2) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Iterator iterator = this.cndm.values().iterator();
        while (iterator.hasNext()) {
            rji rji2 = (rji)iterator.next();
            if (l - rji2.cndn < l2) continue;
            arrayList.add(rji2.bodp);
            iterator.remove();
        }
        return arrayList;
    }

    public synchronized int size() {
        return this.cndm.size();
    }
}

