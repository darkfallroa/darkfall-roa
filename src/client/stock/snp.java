// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

class snp
extends LinkedHashMap {
    final /* synthetic */ nvh cyom;

    snp(nvh nvh2) {
        this.cyom = nvh2;
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() > 512;
    }
}

