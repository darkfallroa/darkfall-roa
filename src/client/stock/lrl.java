// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

class lrl
extends LinkedHashMap {
    private int benj;
    final /* synthetic */ lrj benk;

    public lrl(lrj lrj2, int n, float f, int n2) {
        this.benk = lrj2;
        super(n, f, true);
        this.benj = n2;
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() >= this.benj;
    }
}

