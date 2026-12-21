// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class ncv
extends AbstractCollection {
    final Collection bonw;
    final ncw bonx;

    public ncv(Collection collection, ncw ncw2) {
        this.bonw = collection;
        this.bonx = ncw2;
    }

    @Override
    public Iterator iterator() {
        return new ncx(this);
    }

    @Override
    public int size() {
        int n = 0;
        for (Object e : this.bonw) {
            if (!this.bonx.aax(e)) continue;
            ++n;
        }
        return n;
    }
}

