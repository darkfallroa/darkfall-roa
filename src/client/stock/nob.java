// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ListIterator;

public class nob
implements ListIterator {
    public final ListIterator bvdk;

    public nob(ListIterator listIterator) {
        this.bvdk = listIterator;
    }

    @Override
    public boolean hasNext() {
        return this.bvdk.hasNext();
    }

    @Override
    public Object next() {
        return this.bvdk.next();
    }

    @Override
    public void remove() {
        this.bvdk.remove();
    }

    @Override
    public boolean hasPrevious() {
        return this.bvdk.hasPrevious();
    }

    public Object previous() {
        return this.bvdk.previous();
    }

    @Override
    public int nextIndex() {
        return this.bvdk.nextIndex();
    }

    @Override
    public int previousIndex() {
        return this.bvdk.previousIndex();
    }

    public void set(Object object) {
        this.bvdk.set(object);
    }

    public void add(Object object) {
        this.bvdk.add(object);
    }
}

