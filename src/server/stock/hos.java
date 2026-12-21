// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ListIterator;
import java.util.NoSuchElementException;

class hos
implements ListIterator {
    public hos itu;
    public hos itv;
    private gnz hwn;
    static final /* synthetic */ boolean s;
    final /* synthetic */ keh itw;

    hos(keh keh2) {
        this.itw = keh2;
        if (keh.a(keh2) == 0) {
            this.hwn = null;
        } else {
            this.hwn = keh.b((keh)keh2).hwn;
            keh.a(keh2, this);
        }
    }

    public void dispose() {
        this.hwn = null;
        keh.b(this.itw, this);
    }

    @Override
    public boolean hasNext() {
        return this.hwn != null;
    }

    @Override
    public Object next() {
        if (this.hwn == null) {
            throw new NoSuchElementException();
        }
        Object object = this.hwn.hwm;
        this.hwn = this.hwn.hwn;
        if (this.hwn == keh.b(this.itw)) {
            this.dispose();
        }
        return object;
    }

    @Override
    public boolean hasPrevious() {
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    public Object previous() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public int nextIndex() {
        if (!s) {
            throw new AssertionError();
        }
        return 0;
    }

    @Override
    public int previousIndex() {
        if (!s) {
            throw new AssertionError();
        }
        return 0;
    }

    @Override
    public void remove() {
        if (!s) {
            throw new AssertionError();
        }
    }

    public void set(Object object) {
        if (!s && !kax.bz(object)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
    }

    public void add(Object object) {
        if (!s && !kax.bz(object)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
    }

    final void a(gnz gnz2) {
        if (!s && gnz2 == null) {
            throw new AssertionError();
        }
        if (keh.a(this.itw) == 1) {
            this.dispose();
        } else if (gnz2 == this.hwn) {
            this.hwn = this.hwn.hwn;
            if (this.hwn == keh.b(this.itw)) {
                this.dispose();
            }
        }
    }

    static {
        s = !keh.class.desiredAssertionStatus();
    }
}

