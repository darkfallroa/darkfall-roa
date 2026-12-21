// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

class jzl
implements Iterator {
    private final Iterator frH;
    final /* synthetic */ ibu jXd;

    public jzl(ibu ibu2) {
        this.jXd = ibu2;
        this.frH = ibu.a(ibu2).iterator();
    }

    private Object at(Object object) {
        return object;
    }

    @Override
    public boolean hasNext() {
        return this.frH.hasNext();
    }

    public Object next() {
        Object e2 = this.frH.next();
        return this.at(e2);
    }

    @Override
    public void remove() {
        this.frH.remove();
    }
}

