// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

class qug
extends LinkedHashMap {
    private static final long citd = 1L;

    qug(int n, float f, boolean bl) {
        super(n, f, bl);
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        if (this.size() <= 4) {
            return false;
        }
        nhv.aav(0, "SFPetHeightMaps", "evicting heightmap for tile " + (String)entry.getKey() + " (cache holds 4 tiles)");
        return true;
    }
}

