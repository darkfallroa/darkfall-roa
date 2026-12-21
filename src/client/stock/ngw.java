// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ListIterator;
import java.util.NoSuchElementException;

class ngw
implements ListIterator {
    public ngw btgx;
    public ngw btgy;
    private ngv btgv;
    static final /* synthetic */ boolean btgz;
    final /* synthetic */ ngu btha;

    ngw(ngu ngu2) {
        this.btha = ngu2;
        if (ngu2.Size == 0) {
            this.btgv = null;
        } else {
            this.btgv = ngu2.btgp.btgv;
            ngu2.aab(this);
        }
    }

    public void dispose() {
        this.btgv = null;
        this.btha.aac(this);
    }

    @Override
    public boolean hasNext() {
        return this.btgv != null;
    }

    @Override
    public Object next() {
        if (this.btgv == null) {
            throw new NoSuchElementException();
        }
        Object object = this.btgv.btgu;
        this.btgv = this.btgv.btgv;
        if (this.btgv == this.btha.btgp) {
            this.dispose();
        }
        return object;
    }

    @Override
    public boolean hasPrevious() {
        if (!btgz) {
            throw new AssertionError();
        }
        return false;
    }

    public Object previous() {
        if (!btgz) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public int nextIndex() {
        if (!btgz) {
            throw new AssertionError();
        }
        return 0;
    }

    @Override
    public int previousIndex() {
        if (!btgz) {
            throw new AssertionError();
        }
        return 0;
    }

    @Override
    public void remove() {
        if (!btgz) {
            throw new AssertionError();
        }
    }

    public void set(Object object) {
        if (!btgz && !nfe.ahn(object)) {
            throw new AssertionError();
        }
        if (!btgz) {
            throw new AssertionError();
        }
    }

    public void add(Object object) {
        if (!btgz && !nfe.ahn(object)) {
            throw new AssertionError();
        }
        if (!btgz) {
            throw new AssertionError();
        }
    }

    final void aab(ngv ngv2) {
        if (!btgz && ngv2 == null) {
            throw new AssertionError();
        }
        if (this.btha.Size == 1) {
            this.dispose();
        } else if (ngv2 == this.btgv) {
            this.btgv = this.btgv.btgv;
            if (this.btgv == this.btha.btgp) {
                this.dispose();
            }
        }
    }

    static {
        btgz = !ngu.class.desiredAssertionStatus();
    }
}

