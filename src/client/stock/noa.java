// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class noa
implements List {
    public final List bvdj;

    public static List afn(List list) {
        return new noa(list);
    }

    public noa(List list) {
        this.bvdj = list;
    }

    @Override
    public int size() {
        return this.bvdj.size();
    }

    @Override
    public boolean isEmpty() {
        return this.bvdj.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.bvdj.contains(object);
    }

    @Override
    public Iterator iterator() {
        return new nnx(this.bvdj.iterator());
    }

    @Override
    public Object[] toArray() {
        return this.bvdj.toArray();
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        return this.bvdj.toArray(objectArray);
    }

    @Override
    public boolean add(Object object) {
        return this.bvdj.add(object);
    }

    @Override
    public boolean remove(Object object) {
        return this.bvdj.remove(object);
    }

    @Override
    public boolean containsAll(Collection collection) {
        return this.bvdj.containsAll(collection);
    }

    @Override
    public boolean addAll(Collection collection) {
        boolean bl = false;
        for (Object e : collection) {
            bl |= this.bvdj.add(e);
        }
        return bl;
    }

    @Override
    public boolean removeAll(Collection collection) {
        return this.bvdj.removeAll(collection);
    }

    @Override
    public boolean retainAll(Collection collection) {
        return this.bvdj.retainAll(collection);
    }

    @Override
    public void clear() {
        this.bvdj.clear();
    }

    @Override
    public boolean equals(Object object) {
        return this.bvdj.equals(object);
    }

    @Override
    public int hashCode() {
        return this.bvdj.hashCode();
    }

    public Object get(int n) {
        return this.bvdj.get(n);
    }

    public Object set(int n, Object object) {
        return this.bvdj.set(n, object);
    }

    public void add(int n, Object object) {
        this.bvdj.add(n, object);
    }

    public boolean addAll(int n, Collection collection) {
        for (Object e : collection) {
            this.bvdj.add(n++, e);
        }
        return collection.size() != 0;
    }

    public Object remove(int n) {
        return this.bvdj.remove(n);
    }

    @Override
    public int indexOf(Object object) {
        return this.bvdj.indexOf(object);
    }

    @Override
    public int lastIndexOf(Object object) {
        return this.bvdj.lastIndexOf(object);
    }

    public ListIterator listIterator() {
        return new nob(this.bvdj.listIterator());
    }

    public ListIterator listIterator(int n) {
        return new nob(this.bvdj.listIterator(n));
    }

    public List subList(int n, int n2) {
        return new noa(this.bvdj.subList(n, n2));
    }
}

