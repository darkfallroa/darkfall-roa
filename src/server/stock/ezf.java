// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class ezf
extends LinkedHashMap {
    private final int fJs;

    public ezf(int n2) {
        this.fJs = n2;
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        return this.size() > this.fJs;
    }
}

