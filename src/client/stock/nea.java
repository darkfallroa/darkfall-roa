// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class nea {
    protected Object2ObjectOpenHashMap bool = new Object2ObjectOpenHashMap();

    public boolean aaf(Object object, Object object2) {
        ArrayList arrayList = (ArrayList)this.bool.get(object);
        if (arrayList == null) {
            return false;
        }
        return arrayList.contains(object2);
    }

    public ArrayList abp(Object object) {
        return (ArrayList)this.bool.get(object);
    }

    public Object put(Object object, Object object2) {
        ArrayList<Object> arrayList = (ArrayList<Object>)this.bool.get(object);
        if (arrayList == null) {
            arrayList = new ArrayList<Object>();
            this.bool.put(object, arrayList);
        }
        arrayList.add(object2);
        return object2;
    }

    public Object aag(Object object, Object object2) {
        ArrayList arrayList = (ArrayList)this.bool.get(object);
        if (arrayList == null) {
            return null;
        }
        int n = arrayList.indexOf(object2);
        if (n < 0) {
            return null;
        }
        Object e = arrayList.remove(n);
        if (arrayList.isEmpty()) {
            this.bool.remove(object);
        }
        return e;
    }

    public boolean isEmpty() {
        if (this.bool.isEmpty()) {
            return true;
        }
        for (ArrayList arrayList : this.bool.values()) {
            if (arrayList.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public boolean aaa(nsc nsc2) {
        for (Object e : this.bool.keySet()) {
            if (nsc2.adb(e)) continue;
            return false;
        }
        return true;
    }

    public boolean containsKey(Object object) {
        return this.bool.containsKey(object);
    }

    public boolean aaa(nsb nsb2) {
        for (Map.Entry entry : this.bool.entrySet()) {
            Object k = entry.getKey();
            ArrayList arrayList = (ArrayList)entry.getValue();
            for (Object e : arrayList) {
                if (nsb2.aak(k, e)) continue;
                return false;
            }
        }
        return true;
    }

    public Set keySet() {
        return this.bool.keySet();
    }

    public Collection abq(Object object) {
        return (Collection)this.bool.get(object);
    }

    public ObjectSet ryr() {
        return this.bool.entrySet();
    }

    public void clear() {
        this.bool.clear();
    }

    public HashSet rys() {
        HashSet hashSet = new HashSet();
        for (ArrayList arrayList : this.bool.values()) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }
}

