// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;

public class nnw
implements Collection {
    public final Collection bvdg;

    public nnw(Collection collection) {
        this.bvdg = collection;
    }

    @Override
    public int size() {
        return this.bvdg.size();
    }

    @Override
    public boolean isEmpty() {
        return this.bvdg.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.bvdg.contains(object);
    }

    @Override
    public Iterator iterator() {
        return this.bvdg.iterator();
    }

    @Override
    public Object[] toArray() {
        return this.bvdg.toArray();
    }

    public Object[] toArray(Object[] objectArray) {
        return this.bvdg.toArray(objectArray);
    }

    public boolean add(Object object) {
        return this.bvdg.add(object);
    }

    @Override
    public boolean remove(Object object) {
        return this.bvdg.remove(object);
    }

    public boolean containsAll(Collection collection) {
        return this.bvdg.containsAll(collection);
    }

    public boolean addAll(Collection collection) {
        return this.bvdg.addAll(collection);
    }

    public boolean removeAll(Collection collection) {
        return this.bvdg.removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return this.bvdg.retainAll(collection);
    }

    @Override
    public void clear() {
        this.bvdg.clear();
    }

    @Override
    public boolean equals(Object object) {
        return this.bvdg.equals(object);
    }

    @Override
    public int hashCode() {
        return this.bvdg.hashCode();
    }
}

