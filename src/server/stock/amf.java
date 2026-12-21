// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

public class amf
implements Iterator {
    public final Iterator aHv;

    public amf(Iterator iterator) {
        this.aHv = iterator;
    }

    @Override
    public boolean hasNext() {
        return this.aHv.hasNext();
    }

    public Object next() {
        return this.aHv.next();
    }

    @Override
    public void remove() {
        this.aHv.remove();
    }
}

