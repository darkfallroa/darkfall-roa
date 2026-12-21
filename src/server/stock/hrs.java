// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class hrs
implements Map {
    public final Map ivD;

    public hrs(Map map2) {
        this.ivD = map2;
    }

    @Override
    public int size() {
        return this.ivD.size();
    }

    @Override
    public boolean isEmpty() {
        return this.ivD.isEmpty();
    }

    @Override
    public boolean containsKey(Object object) {
        return this.ivD.containsKey(object);
    }

    @Override
    public boolean containsValue(Object object) {
        return this.ivD.containsValue(object);
    }

    public Object get(Object object) {
        return this.ivD.get(object);
    }

    public Object put(Object object, Object object2) {
        return this.ivD.put(object, object2);
    }

    public Object remove(Object object) {
        return this.ivD.remove(object);
    }

    public void putAll(Map map2) {
        this.ivD.putAll(map2);
    }

    @Override
    public void clear() {
        this.ivD.clear();
    }

    public Set keySet() {
        return this.ivD.keySet();
    }

    public Collection values() {
        return this.ivD.values();
    }

    public Set entrySet() {
        return this.ivD.entrySet();
    }

    @Override
    public boolean equals(Object object) {
        return ((Object)this.ivD).equals(object);
    }

    @Override
    public int hashCode() {
        return ((Object)this.ivD).hashCode();
    }
}

