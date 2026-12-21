// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

class ncu
implements Iterator {
    private final Iterator bonv;

    public ncu(nct nct2) {
        this.bonv = nct2.bonu.iterator();
    }

    private Object abo(Object object) {
        return object;
    }

    @Override
    public boolean hasNext() {
        return this.bonv.hasNext();
    }

    public Object next() {
        Object e = this.bonv.next();
        return this.abo(e);
    }

    @Override
    public void remove() {
        this.bonv.remove();
    }
}

