// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

public class bxb
extends jqz
implements List {
    public final List ddD;

    public bxb(List list) {
        super(list);
        this.ddD = list;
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
        return this.ddD.addAll(n2, collection);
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
        return this.ddD.listIterator();
    }

    public ListIterator listIterator(int n2) {
        return this.ddD.listIterator(n2);
    }

    public List subList(int n2, int n3) {
        return this.ddD.subList(n2, n3);
    }
}

