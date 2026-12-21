// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;

public class jqz
implements Collection {
    public final Collection jOl;

    public jqz(Collection collection) {
        this.jOl = collection;
    }

    @Override
    public int size() {
        return this.jOl.size();
    }

    @Override
    public boolean isEmpty() {
        return this.jOl.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.jOl.contains(object);
    }

    @Override
    public Iterator iterator() {
        return this.jOl.iterator();
    }

    @Override
    public Object[] toArray() {
        return this.jOl.toArray();
    }

    public Object[] toArray(Object[] objectArray) {
        return this.jOl.toArray(objectArray);
    }

    public boolean add(Object object) {
        return this.jOl.add(object);
    }

    @Override
    public boolean remove(Object object) {
        return this.jOl.remove(object);
    }

    public boolean containsAll(Collection collection) {
        return this.jOl.containsAll(collection);
    }

    public boolean addAll(Collection collection) {
        return this.jOl.addAll(collection);
    }

    public boolean removeAll(Collection collection) {
        return this.jOl.removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return this.jOl.retainAll(collection);
    }

    @Override
    public void clear() {
        this.jOl.clear();
    }

    @Override
    public boolean equals(Object object) {
        return ((Object)this.jOl).equals(object);
    }

    @Override
    public int hashCode() {
        return ((Object)this.jOl).hashCode();
    }
}

