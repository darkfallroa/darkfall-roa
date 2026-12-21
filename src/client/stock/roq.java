// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

class roq
extends LinkedHashMap {
    roq(int n, float f, boolean bl) {
        super(n, f, bl);
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() > 64;
    }
}

