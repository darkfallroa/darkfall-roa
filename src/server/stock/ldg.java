// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;

public class ldg {
    private final Set fUr;
    public final String kVu;

    ldg(Set set, String string) {
        this.fUr = set;
        this.kVu = string;
    }

    public final boolean w(Set set) {
        return set.containsAll(this.fUr);
    }

    public final int ckw() {
        return this.fUr.size();
    }

    public final void x(Set set) {
        set.removeAll(this.fUr);
    }

    public Iterator ckx() {
        return this.fUr.iterator();
    }
}

