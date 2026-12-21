// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.NoSuchElementException;

class emg
implements Iterator {
    private final Iterator frH;
    private Object frI;
    final /* synthetic */ avb frJ;

    public emg(avb avb2) {
        this.frJ = avb2;
        this.frH = avb.a(avb2).iterator();
    }

    @Override
    public boolean hasNext() {
        this.aEw();
        return this.frI != null;
    }

    public Object next() {
        if (this.frI == null) {
            throw new NoSuchElementException();
        }
        return this.frI;
    }

    @Override
    public void remove() {
        this.frH.remove();
    }

    private void aEw() {
        while (this.frH.hasNext()) {
            Object e2 = this.frH.next();
            if (!avb.b(this.frJ).z(e2)) continue;
            this.frI = e2;
            return;
        }
        this.frI = null;
    }
}

