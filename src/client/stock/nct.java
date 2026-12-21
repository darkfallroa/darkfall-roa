// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class nct
extends AbstractCollection {
    final Collection bonu;

    public nct(Collection collection) {
        this.bonu = collection;
    }

    @Override
    public Iterator iterator() {
        return new ncu(this);
    }

    @Override
    public int size() {
        return this.bonu.size();
    }
}

