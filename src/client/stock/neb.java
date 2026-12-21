// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.ArrayList;
import java.util.Iterator;

public class neb {
    protected Int2ObjectOpenHashMap boom = new Int2ObjectOpenHashMap();

    public boolean aah(int n, Object object) {
        ArrayList arrayList = (ArrayList)this.boom.get(n);
        if (arrayList == null) {
            return false;
        }
        return arrayList.contains(object);
    }

    public Object aai(int n, Object object) {
        ArrayList<Object> arrayList = (ArrayList<Object>)this.boom.get(n);
        if (arrayList == null) {
            arrayList = new ArrayList<Object>();
            this.boom.put(n, arrayList);
        }
        arrayList.add(object);
        return null;
    }

    public boolean isEmpty() {
        if (this.boom.isEmpty()) {
            return true;
        }
        for (ArrayList arrayList : this.boom.values()) {
            if (arrayList.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public boolean aht(int n) {
        return this.boom.containsKey(n);
    }

    public ArrayList dvz(int n) {
        return (ArrayList)this.boom.get(n);
    }

    public Object remove(int n) {
        ArrayList arrayList = (ArrayList)this.boom.get(n);
        if (arrayList == null) {
            return null;
        }
        arrayList.clear();
        return null;
    }

    public Object aaj(int n, Object object) {
        ArrayList arrayList = (ArrayList)this.boom.get(n);
        if (arrayList == null) {
            return null;
        }
        int n2 = arrayList.indexOf(object);
        if (n2 < 0) {
            return null;
        }
        return arrayList.remove(n2);
    }

    public IntSet ryt() {
        return this.boom.keySet();
    }

    public void clear() {
        this.boom.clear();
    }

    public void aab(nsb nsb2) {
        Iterator iterator = this.boom.int2ObjectEntrySet().iterator();
        while (iterator.hasNext()) {
            Int2ObjectMap.Entry entry = (Int2ObjectMap.Entry)iterator.next();
            int n = entry.getIntKey();
            ArrayList arrayList = (ArrayList)entry.getValue();
            Iterator iterator2 = arrayList.iterator();
            while (iterator2.hasNext()) {
                Object e = iterator2.next();
                if (!nsb2.aak(n, e)) continue;
                iterator2.remove();
            }
            if (!arrayList.isEmpty()) continue;
            iterator.remove();
        }
    }
}

