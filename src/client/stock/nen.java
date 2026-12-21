// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class nen
extends LinkedHashMap {
    private final int bopv;

    public nen(int n) {
        this.bopv = n;
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() > this.bopv;
    }
}

