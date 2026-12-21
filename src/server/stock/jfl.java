// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class jfl
implements Set {
    private final ezf jxR;

    public jfl(int n2) {
        this.jxR = new ezf(n2);
    }

    @Override
    public int size() {
        return this.jxR.size();
    }

    @Override
    public boolean isEmpty() {
        return this.jxR.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.jxR.containsKey(object);
    }

    @Override
    public Iterator iterator() {
        return this.jxR.keySet().iterator();
    }

    @Override
    public Object[] toArray() {
        assert (false);
        return null;
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        return this.jxR.keySet().toArray(objectArray);
    }

    @Override
    public boolean add(Object object) {
        return this.jxR.put(object, object) == null;
    }

    @Override
    public boolean remove(Object object) {
        return this.jxR.remove(object) != null;
    }

    @Override
    public boolean containsAll(Collection collection) {
        return this.jxR.keySet().containsAll(collection);
    }

    @Override
    public boolean addAll(Collection collection) {
        boolean bl2 = false;
        for (Object e2 : collection) {
            bl2 |= this.add(e2);
        }
        return bl2;
    }

    @Override
    public boolean retainAll(Collection collection) {
        assert (false);
        return false;
    }

    @Override
    public boolean removeAll(Collection collection) {
        assert (false);
        return false;
    }

    @Override
    public void clear() {
        this.jxR.clear();
    }

    public final boolean a(jfl jfl2) {
        return this.jxR.equals(jfl2.jxR);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof jfl) {
            return this.a((jfl)object);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.jxR.hashCode();
    }
}

