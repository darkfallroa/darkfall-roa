// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class ibu
extends AbstractCollection {
    private final Collection bjU;

    public ibu(Collection collection) {
        this.bjU = collection;
    }

    @Override
    public Iterator iterator() {
        return new jzl(this);
    }

    @Override
    public int size() {
        return this.bjU.size();
    }

    static /* synthetic */ Collection a(ibu ibu2) {
        return ibu2.bjU;
    }
}

