// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.NoSuchElementException;

class ncx
implements Iterator {
    private final Iterator bony;
    private Object bonz;
    final /* synthetic */ ncv booa;

    public ncx(ncv ncv2) {
        this.booa = ncv2;
        this.bony = ncv2.bonw.iterator();
    }

    @Override
    public boolean hasNext() {
        this.ryi();
        return this.bonz != null;
    }

    public Object next() {
        if (this.bonz == null) {
            throw new NoSuchElementException();
        }
        return this.bonz;
    }

    @Override
    public void remove() {
        this.bony.remove();
    }

    private void ryi() {
        while (this.bony.hasNext()) {
            Object e = this.bony.next();
            if (!this.booa.bonx.aax(e)) continue;
            this.bonz = e;
            return;
        }
        this.bonz = null;
    }
}

