// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

public class noc
extends nnw
implements List {
    public final List bvdl;

    public noc(List list) {
        super(list);
        this.bvdl = list;
    }

    public Object get(int n) {
        return this.bvdl.get(n);
    }

    public Object set(int n, Object object) {
        return this.bvdl.set(n, object);
    }

    public void add(int n, Object object) {
        this.bvdl.add(n, object);
    }

    public boolean addAll(int n, Collection collection) {
        return this.bvdl.addAll(n, collection);
    }

    public Object remove(int n) {
        return this.bvdl.remove(n);
    }

    @Override
    public int indexOf(Object object) {
        return this.bvdl.indexOf(object);
    }

    @Override
    public int lastIndexOf(Object object) {
        return this.bvdl.lastIndexOf(object);
    }

    public ListIterator listIterator() {
        return this.bvdl.listIterator();
    }

    public ListIterator listIterator(int n) {
        return this.bvdl.listIterator(n);
    }

    public List subList(int n, int n2) {
        return this.bvdl.subList(n, n2);
    }
}

