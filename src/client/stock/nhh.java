// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class nhh {
    private TreeMap btif = new TreeMap();

    public void clear() {
        this.btif.clear();
    }

    public boolean containsKey(Object object) {
        return this.btif.containsKey(object);
    }

    public boolean containsValue(Object object) {
        List list = (List)this.get(object);
        if (list == null) {
            return false;
        }
        return list.contains(object);
    }

    public Set entrySet() {
        return this.btif.entrySet();
    }

    public Object sgt() {
        if (this.btif.isEmpty()) {
            return null;
        }
        return this.btif.firstKey();
    }

    public Object get(Object object) {
        return this.btif.get(object);
    }

    public boolean isEmpty() {
        return this.btif.isEmpty();
    }

    public Set keySet() {
        return this.btif.keySet();
    }

    public Object put(Object object, Object object2) {
        List list = (List)this.get(object);
        if (list == null) {
            list = ner.rzo();
            this.btif.put(object, list);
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
        if (map2 instanceof nhh) {
            for (Map.Entry entry : this.btif.entrySet()) {
                Object k = entry.getKey();
                List list = (List)entry.getValue();
                for (Object e : list) {
                    this.put(k, e);
                }
            }
        } else {
            for (Map.Entry entry : this.btif.entrySet()) {
                this.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public Object remove(Object object) {
        Object v = this.btif.remove(object);
        if (v == null) {
            return null;
        }
        return v;
    }

    public Object aag(Object object, Object object2) {
        List list = (List)this.get(object);
        if (list == null) {
            return null;
        }
        if (!list.remove(object2)) {
            return null;
        }
        if (list.isEmpty()) {
            this.btif.remove(object);
        }
        return object2;
    }

    public int size() {
        return this.btif.size();
    }

    public Collection values() {
        return this.btif.values();
    }

    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Content of multimap:\n");
        for (Map.Entry entry : this.btif.entrySet()) {
            stringBuilder.append("Key: ");
            stringBuilder.append(entry.getKey());
            stringBuilder.append("\n");
            List list = (List)entry.getValue();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                stringBuilder.append("  Value(");
                stringBuilder.append(i);
                stringBuilder.append("): ");
                stringBuilder.append(list.get(i));
                stringBuilder.append("\n");
            }
        }
        return stringBuilder.toString();
    }
}

