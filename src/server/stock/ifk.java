// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ListIterator;

public class ifk
implements ListIterator {
    public final ListIterator iOe;

    public ifk(ListIterator listIterator) {
        this.iOe = listIterator;
    }

    @Override
    public boolean hasNext() {
        return this.iOe.hasNext();
    }

    @Override
    public Object next() {
        return this.iOe.next();
    }

    @Override
    public void remove() {
        this.iOe.remove();
    }

    @Override
    public boolean hasPrevious() {
        return this.iOe.hasPrevious();
    }

    public Object previous() {
        return this.iOe.previous();
    }

    @Override
    public int nextIndex() {
        return this.iOe.nextIndex();
    }

    @Override
    public int previousIndex() {
        return this.iOe.previousIndex();
    }

    public void set(Object object) {
        this.iOe.set(object);
    }

    public void add(Object object) {
        this.iOe.add(object);
    }
}

