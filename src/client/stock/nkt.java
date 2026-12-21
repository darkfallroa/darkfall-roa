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

public class nkt {
    private TreeMap btzg = ner.rzt();

    private long aac(double d, boolean bl) {
        long l = (long)(d * 1000.0);
        if (!bl) {
            return l;
        }
        while (this.btzg.containsKey(l)) {
            ++l;
        }
        return l;
    }

    public void aaa(double d, Object object) {
        long l = this.aac(d, true);
        this.btzg.put(l, object);
    }

    public Object aab(double d, Object object) {
        long l = this.aac(d, false);
        Iterator<Long> iterator = this.btzg.tailMap(l).keySet().iterator();
        while (iterator.hasNext()) {
            Long l2 = iterator.next();
            Object v = this.btzg.get(l2);
            if (v != object) continue;
            iterator.remove();
            return v;
        }
        return null;
    }

    public Object aac(double d, Object object) {
        long l = this.aac(d, false);
        Iterator<Long> iterator = this.btzg.tailMap(l).keySet().iterator();
        while (iterator.hasNext()) {
            Long l2 = iterator.next();
            Object v = this.btzg.get(l2);
            if (!v.equals(object)) continue;
            iterator.remove();
            return v;
        }
        return null;
    }

    public void clear() {
        this.btzg.clear();
    }

    public Object aiy(double d) {
        if (this.btzg.isEmpty()) {
            return null;
        }
        long l = this.aac(d, false);
        if ((Long)this.btzg.firstKey() <= l) {
            return this.btzg.remove(this.btzg.firstKey());
        }
        return null;
    }

    public List aiz(double d) {
        if (this.btzg.isEmpty()) {
            return null;
        }
        long l = this.aac(d, false);
        if ((Long)this.btzg.firstKey() > l) {
            return null;
        }
        Collection collection = this.btzg.headMap(l + 1L).values();
        ArrayList arrayList = ner.dwb(collection.size());
        arrayList.addAll(collection);
        collection.clear();
        return arrayList;
    }

    public List slf() {
        ArrayList arrayList = ner.dwb(this.btzg.values().size());
        arrayList.addAll(this.btzg.values());
        return arrayList;
    }

    public boolean isEmpty() {
        return this.btzg.isEmpty();
    }

    public int size() {
        return this.btzg.size();
    }

    public void apu() {
        if (this.btzg.isEmpty()) {
            return;
        }
        int n = 1;
        for (Map.Entry entry : this.btzg.entrySet()) {
            Object v = entry.getValue();
            if (!(v instanceof List)) continue;
            nhv.aav(0, "", "Key(" + n++ + "): " + String.valueOf(entry.getKey()));
            nhv.aav(0, "", "Values: [");
            List list = (List)v;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                nhv.aav(0, "  ", String.valueOf(iterator.next()));
            }
            nhv.aav(0, "", "]");
        }
    }
}

