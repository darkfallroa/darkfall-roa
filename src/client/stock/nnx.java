// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

public class nnx
implements Iterator {
    public final Iterator bvdh;

    public nnx(Iterator iterator) {
        this.bvdh = iterator;
    }

    @Override
    public boolean hasNext() {
        return this.bvdh.hasNext();
    }

    public Object next() {
        return this.bvdh.next();
    }

    @Override
    public void remove() {
        this.bvdh.remove();
    }
}

