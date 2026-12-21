// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;

public class eot
extends jqz {
    private final eys bki = new eys();

    public eot(Collection collection) {
        super(collection);
    }

    public gve gO() {
        return this.bki;
    }

    @Override
    public Iterator iterator() {
        return new hpz(this.jOl.iterator());
    }

    @Override
    public boolean add(Object object) {
        if (!this.jOl.add(object)) {
            return false;
        }
        this.aFt();
        return true;
    }

    @Override
    public boolean remove(Object object) {
        if (!this.jOl.remove(object)) {
            return false;
        }
        this.aFt();
        return true;
    }

    @Override
    public boolean addAll(Collection collection) {
        if (!this.jOl.addAll(collection)) {
            return false;
        }
        this.aFt();
        return true;
    }

    @Override
    public boolean removeAll(Collection collection) {
        if (!this.jOl.removeAll(collection)) {
            return false;
        }
        this.aFt();
        return true;
    }

    @Override
    public boolean retainAll(Collection collection) {
        return this.jOl.retainAll(collection);
    }

    @Override
    public void clear() {
        int n2 = this.jOl.size();
        this.jOl.clear();
        if (this.jOl.size() == n2) {
            return;
        }
        this.aFt();
    }

    protected void aFt() {
        this.bki.aKM();
    }
}

