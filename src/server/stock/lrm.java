// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class lrm
implements List {
    public final List ddD;

    public static List bq(List list) {
        return new lrm(list);
    }

    public lrm(List list) {
        this.ddD = list;
    }

    @Override
    public int size() {
        return this.ddD.size();
    }

    @Override
    public boolean isEmpty() {
        return this.ddD.isEmpty();
    }

    @Override
    public boolean contains(Object object) {
        return this.ddD.contains(object);
    }

    @Override
    public Iterator iterator() {
        return new hqi(this.ddD.iterator());
    }

    @Override
    public Object[] toArray() {
        return this.ddD.toArray();
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        return this.ddD.toArray(objectArray);
    }

    @Override
    public boolean add(Object object) {
        return this.ddD.add(object);
    }

    @Override
    public boolean remove(Object object) {
        return this.ddD.remove(object);
    }

    @Override
    public boolean containsAll(Collection collection) {
        return this.ddD.containsAll(collection);
    }

    @Override
    public boolean addAll(Collection collection) {
        boolean bl2 = false;
        for (Object e2 : collection) {
            bl2 |= this.ddD.add(e2);
        }
        return bl2;
    }

    @Override
    public boolean removeAll(Collection collection) {
        return this.ddD.removeAll(collection);
    }

    @Override
    public boolean retainAll(Collection collection) {
        return this.ddD.retainAll(collection);
    }

    @Override
    public void clear() {
        this.ddD.clear();
    }

    @Override
    public boolean equals(Object object) {
        return ((Object)this.ddD).equals(object);
    }

    @Override
    public int hashCode() {
        return ((Object)this.ddD).hashCode();
    }

    public Object get(int n2) {
        return this.ddD.get(n2);
    }

    public Object set(int n2, Object object) {
        return this.ddD.set(n2, object);
    }

    public void add(int n2, Object object) {
        this.ddD.add(n2, object);
    }

    public boolean addAll(int n2, Collection collection) {
        for (Object e2 : collection) {
            this.ddD.add(n2++, e2);
        }
        return collection.size() != 0;
    }

    public Object remove(int n2) {
        return this.ddD.remove(n2);
    }

    @Override
    public int indexOf(Object object) {
        return this.ddD.indexOf(object);
    }

    @Override
    public int lastIndexOf(Object object) {
        return this.ddD.lastIndexOf(object);
    }

    public ListIterator listIterator() {
        return new ifk(this.ddD.listIterator());
    }

    public ListIterator listIterator(int n2) {
        return new ifk(this.ddD.listIterator(n2));
    }

    public List subList(int n2, int n3) {
        return new lrm(this.ddD.subList(n2, n3));
    }
}

