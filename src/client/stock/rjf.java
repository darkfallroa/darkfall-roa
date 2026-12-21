// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class rjf {
    private final long cndh;
    private final float cndi;
    private final int cndj;
    private final Map cndk = new HashMap();

    public rjf(int n, float f, int n2) {
        this.cndh = (long)n * 1000L;
        this.cndi = f;
        this.cndj = n2;
    }

    public int aad(int n, int n2, long l) {
        this.aei(l);
        ArrayList<Long> arrayList = (ArrayList<Long>)this.cndk.get(n);
        if (arrayList == null) {
            arrayList = new ArrayList<Long>();
            this.cndk.put(n, arrayList);
        }
        int n3 = arrayList.size();
        arrayList.add(l);
        if (n2 <= 0 || n3 >= this.cndj) {
            return 0;
        }
        return (int)Math.round((double)n2 * Math.pow(this.cndi, n3));
    }

    private void aei(long l) {
        Iterator iterator = this.cndk.entrySet().iterator();
        while (iterator.hasNext()) {
            List list = (List)iterator.next().getValue();
            Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                if (l - (Long)iterator2.next() < this.cndh) continue;
                iterator2.remove();
            }
            if (!list.isEmpty()) continue;
            iterator.remove();
        }
    }
}

