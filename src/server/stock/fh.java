// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

class fh
extends LinkedHashMap {
    private int is;
    final /* synthetic */ doq it;

    public fh(doq doq2, int n2, float f2, int n3) {
        this.it = doq2;
        super(n2, f2, true);
        this.is = n3;
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() >= this.is;
    }
}

