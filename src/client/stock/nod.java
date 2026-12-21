// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class nod
extends noe {
    public final Set bvdm;
    public final Collection bvdn;

    public nod(Map map2) {
        super(map2);
        this.bvdm = Collections.unmodifiableSet(map2.keySet());
        this.bvdn = Collections.unmodifiableCollection(map2.values());
    }

    @Override
    public Object put(Object object, Object object2) {
        return this.bvdo.put(object, object2);
    }

    @Override
    public Object remove(Object object) {
        return this.bvdo.remove(object);
    }

    @Override
    public void putAll(Map map2) {
        this.bvdo.putAll(map2);
    }

    @Override
    public void clear() {
        this.bvdo.clear();
    }

    @Override
    public Set keySet() {
        return this.bvdm;
    }

    @Override
    public Collection values() {
        return this.bvdn;
    }

    @Override
    public Set entrySet() {
        return new nof(super.entrySet());
    }
}

