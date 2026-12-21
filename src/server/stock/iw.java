// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Set;

public final class iw {
    public final int VirtualKey;
    public final Set oG;

    public iw(int n2, Set set) {
        this.VirtualKey = n2;
        this.oG = Collections.unmodifiableSet(set);
    }

    public final boolean a(iw iw2) {
        return this.VirtualKey == iw2.VirtualKey && ((Object)this.oG).equals(iw2.oG);
    }

    public boolean equals(Object object) {
        return this.a((iw)object);
    }

    public int hashCode() {
        return ((Object)this.oG).hashCode() << 16 | this.VirtualKey;
    }
}

