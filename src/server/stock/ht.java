// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ht {
    private static final boolean mH = false;
    private boolean mI = true;
    private List mJ = kvs.cgy();
    private List mK = kvs.cgy();

    public synchronized void a(bhp bhp2) {
        if (this.mI) {
            this.mJ.add(bhp2);
        } else {
            this.mK.add(bhp2);
        }
    }

    public synchronized void clear() {
        this.mI = true;
        this.mJ.clear();
        this.mK.clear();
    }

    public synchronized List fw() {
        if (this.mI) {
            this.mI = !this.mI;
            this.mK.clear();
            return this.mJ;
        }
        this.mI = !this.mI;
        this.mJ.clear();
        return this.mK;
    }

    public synchronized boolean isEmpty() {
        if (this.mI) {
            return this.mJ.isEmpty();
        }
        return this.mK.isEmpty();
    }
}

