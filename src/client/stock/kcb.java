// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Set;

public final class kcb {
    public final int axnb;
    public final Set axnc;

    public kcb(int n, Set set2) {
        this.axnb = n;
        this.axnc = Collections.unmodifiableSet(set2);
    }

    public final boolean aaa(kcb kcb2) {
        return this.axnb == kcb2.axnb && this.axnc.equals(kcb2.axnc);
    }

    public boolean equals(Object object) {
        return this.aaa((kcb)object);
    }

    public int hashCode() {
        return this.axnc.hashCode() << 16 | this.axnb;
    }
}

