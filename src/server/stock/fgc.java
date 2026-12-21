// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.apache.commons.collections.MultiMap;

public class fgc
implements MultiMap {
    private TreeMap gbI = new TreeMap();

    @Override
    public void clear() {
        this.gbI.clear();
    }

    @Override
    public boolean containsKey(Object object) {
        return this.gbI.containsKey(object);
    }

    @Override
    public boolean containsValue(Object object) {
        List list = (List)this.get(object);
        if (list == null) {
            return false;
        }
        return list.contains(object);
    }

    public Set entrySet() {
        return this.gbI.entrySet();
    }

    public Object firstKey() {
        if (this.gbI.isEmpty()) {
            return null;
        }
        return this.gbI.firstKey();
    }

    @Override
    public Object get(Object object) {
        return this.gbI.get(object);
    }

    @Override
    public boolean isEmpty() {
        return this.gbI.isEmpty();
    }

    public Set keySet() {
        return this.gbI.keySet();
    }

    @Override
    public Object put(Object object, Object object2) {
        List list = (List)this.get(object);
        if (list == null) {
            list = kvs.cgD();
            this.gbI.put(object, list);
        }
        list.add(object2);
        return object2;
    }

    public void putAll(Map map2) {
        if (map2 == null) {
            return;
        }
        if (map2.isEmpty()) {
            return;
        }
        if (map2 instanceof fgc) {
            for (Map.Entry entry : this.gbI.entrySet()) {
                Object k2 = entry.getKey();
                List list = (List)entry.getValue();
                for (Object e2 : list) {
                    this.put(k2, e2);
                }
            }
        } else {
            for (Map.Entry entry : this.gbI.entrySet()) {
                this.put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override
    public Object remove(Object object) {
        Object v2 = this.gbI.remove(object);
        if (v2 == null) {
            return null;
        }
        return v2;
    }

    @Override
    public Object remove(Object object, Object object2) {
        List list = (List)this.get(object);
        if (list == null) {
            return null;
        }
        if (!list.remove(object2)) {
            return null;
        }
        if (list.isEmpty()) {
            this.gbI.remove(object);
        }
        return object2;
    }

    @Override
    public int size() {
        return this.gbI.size();
    }

    @Override
    public Collection values() {
        return this.gbI.values();
    }

    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Content of multimap:\n");
        for (Map.Entry entry : this.gbI.entrySet()) {
            stringBuilder.append("Key: ");
            stringBuilder.append(entry.getKey());
            stringBuilder.append("\n");
            List list = (List)entry.getValue();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                stringBuilder.append("  Value(");
                stringBuilder.append(i2);
                stringBuilder.append("): ");
                stringBuilder.append(list.get(i2));
                stringBuilder.append("\n");
            }
        }
        return stringBuilder.toString();
    }
}

