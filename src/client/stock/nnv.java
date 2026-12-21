// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;

public class nnv
extends nnw {
    private final nfo bvdf = new nfo();

    public nnv(Collection collection) {
        super(collection);
    }

    public ndi mih() {
        return this.bvdf;
    }

    @Override
    public Iterator iterator() {
        return new nny(this.bvdg.iterator());
    }

    @Override
    public boolean add(Object object) {
        if (!this.bvdg.add(object)) {
            return false;
        }
        this.sqg();
        return true;
    }

    @Override
    public boolean remove(Object object) {
        if (!this.bvdg.remove(object)) {
            return false;
        }
        this.sqg();
        return true;
    }

    @Override
    public boolean addAll(Collection collection) {
        if (!this.bvdg.addAll(collection)) {
            return false;
        }
        this.sqg();
        return true;
    }

    @Override
    public boolean removeAll(Collection collection) {
        if (!this.bvdg.removeAll(collection)) {
            return false;
        }
        this.sqg();
        return true;
    }

    @Override
    public boolean retainAll(Collection collection) {
        return this.bvdg.retainAll(collection);
    }

    @Override
    public void clear() {
        int n = this.bvdg.size();
        this.bvdg.clear();
        if (this.bvdg.size() == n) {
            return;
        }
        this.sqg();
    }

    protected void sqg() {
        this.bvdf.say();
    }
}

