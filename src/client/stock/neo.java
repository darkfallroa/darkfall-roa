// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class neo
implements Set {
    private final nen bopw;

    public neo(int n) {
        this.bopw = new nen(n);
    }

    @Override
    public int size() {
        return this.bopw.size();
    }

    @Override
    public boolean isEmpty() {
        return this.bopw.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.bopw.containsKey(object);
    }

    @Override
    public Iterator iterator() {
        return this.bopw.keySet().iterator();
    }

    @Override
    public Object[] toArray() {
        assert (false);
        return null;
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        return this.bopw.keySet().toArray(objectArray);
    }

    @Override
    public boolean add(Object object) {
        return this.bopw.put(object, object) == null;
    }

    @Override
    public boolean remove(Object object) {
        return this.bopw.remove(object) != null;
    }

    @Override
    public boolean containsAll(Collection collection) {
        return this.bopw.keySet().containsAll(collection);
    }

    @Override
    public boolean addAll(Collection collection) {
        boolean bl = false;
        for (Object e : collection) {
            bl |= this.add(e);
        }
        return bl;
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
        this.bopw.clear();
    }

    public final boolean aaa(neo neo2) {
        return this.bopw.equals(neo2.bopw);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof neo) {
            return this.aaa((neo)object);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.bopw.hashCode();
    }
}

