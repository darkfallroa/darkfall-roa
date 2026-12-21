// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class cir {
    private TreeMap dGj = kvs.cgJ();

    private long b(double d2, boolean bl2) {
        long l2 = (long)(d2 * 1000.0);
        if (!bl2) {
            return l2;
        }
        while (this.dGj.containsKey(l2)) {
            ++l2;
        }
        return l2;
    }

    public void a(double d2, Object object) {
        long l2 = this.b(d2, true);
        this.dGj.put(l2, object);
    }

    public Object b(double d2, Object object) {
        long l2 = this.b(d2, false);
        Iterator<Long> iterator = this.dGj.tailMap(l2).keySet().iterator();
        while (iterator.hasNext()) {
            Long l3 = iterator.next();
            Object v2 = this.dGj.get(l3);
            if (v2 != object) continue;
            iterator.remove();
            return v2;
        }
        return null;
    }

    public Object c(double d2, Object object) {
        long l2 = this.b(d2, false);
        Iterator<Long> iterator = this.dGj.tailMap(l2).keySet().iterator();
        while (iterator.hasNext()) {
            Long l3 = iterator.next();
            Object v2 = this.dGj.get(l3);
            if (!v2.equals(object)) continue;
            iterator.remove();
            return v2;
        }
        return null;
    }

    public void clear() {
        this.dGj.clear();
    }

    public Object V(double d2) {
        if (this.dGj.isEmpty()) {
            return null;
        }
        long l2 = this.b(d2, false);
        if ((Long)this.dGj.firstKey() <= l2) {
            return this.dGj.remove(this.dGj.firstKey());
        }
        return null;
    }

    public List W(double d2) {
        if (this.dGj.isEmpty()) {
            return null;
        }
        long l2 = this.b(d2, false);
        if ((Long)this.dGj.firstKey() > l2) {
            return null;
        }
        Collection collection = this.dGj.headMap(l2 + 1L).values();
        ArrayList arrayList = kvs.Il(collection.size());
        arrayList.addAll(collection);
        collection.clear();
        return arrayList;
    }

    public boolean isEmpty() {
        return this.dGj.isEmpty();
    }

    public int size() {
        return this.dGj.size();
    }

    public void BL() {
        if (this.dGj.isEmpty()) {
            return;
        }
        int n2 = 1;
        for (Map.Entry entry : this.dGj.entrySet()) {
            Object v2 = entry.getValue();
            if (!(v2 instanceof List)) continue;
            dkh.c(0, "", "Key(" + n2++ + "): " + entry.getKey());
            dkh.c(0, "", "Values: [");
            List list = (List)v2;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                dkh.c(0, "  ", "" + iterator.next());
            }
            dkh.c(0, "", "]");
        }
    }
}

