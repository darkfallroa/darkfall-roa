// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class noe
implements Map {
    public final Map bvdo;

    public noe(Map map2) {
        this.bvdo = map2;
    }

    @Override
    public int size() {
        return this.bvdo.size();
    }

    @Override
    public boolean isEmpty() {
        return this.bvdo.isEmpty();
    }

    @Override
    public boolean containsKey(Object object) {
        return this.bvdo.containsKey(object);
    }

    @Override
    public boolean containsValue(Object object) {
        return this.bvdo.containsValue(object);
    }

    public Object get(Object object) {
        return this.bvdo.get(object);
    }

    public Object put(Object object, Object object2) {
        return this.bvdo.put(object, object2);
    }

    public Object remove(Object object) {
        return this.bvdo.remove(object);
    }

    public void putAll(Map map2) {
        this.bvdo.putAll(map2);
    }

    @Override
    public void clear() {
        this.bvdo.clear();
    }

    public Set keySet() {
        return this.bvdo.keySet();
    }

    public Collection values() {
        return this.bvdo.values();
    }

    public Set entrySet() {
        return this.bvdo.entrySet();
    }

    @Override
    public boolean equals(Object object) {
        return this.bvdo.equals(object);
    }

    @Override
    public int hashCode() {
        return this.bvdo.hashCode();
    }
}

