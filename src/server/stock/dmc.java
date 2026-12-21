// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class dmc
extends hrs {
    public final Set evG;
    public final Collection evH;

    public dmc(Map map2) {
        super(map2);
        this.evG = Collections.unmodifiableSet(map2.keySet());
        this.evH = Collections.unmodifiableCollection(map2.values());
    }

    @Override
    public Object put(Object object, Object object2) {
        return this.ivD.put(object, object2);
    }

    @Override
    public Object remove(Object object) {
        return this.ivD.remove(object);
    }

    @Override
    public void putAll(Map map2) {
        this.ivD.putAll(map2);
    }

    @Override
    public void clear() {
        this.ivD.clear();
    }

    @Override
    public Set keySet() {
        return this.evG;
    }

    @Override
    public Collection values() {
        return this.evH;
    }

    @Override
    public Set entrySet() {
        return new hhz(super.entrySet());
    }
}

