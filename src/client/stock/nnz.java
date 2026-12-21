// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

public class nnz
implements Iterator {
    public final Iterator bvdi;

    public nnz(Iterator iterator) {
        this.bvdi = iterator;
    }

    @Override
    public boolean hasNext() {
        return this.bvdi.hasNext();
    }

    public Object next() {
        return this.bvdi.next();
    }

    @Override
    public void remove() {
        this.bvdi.remove();
    }
}

