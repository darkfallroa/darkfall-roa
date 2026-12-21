// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;

public class liz {
    private final Set bcfh;
    public final String bcfi;

    liz(Set set2, String string) {
        this.bcfh = set2;
        this.bcfi = string;
    }

    public final boolean abb(Set set2) {
        return set2.containsAll(this.bcfh);
    }

    public final int pzs() {
        return this.bcfh.size();
    }

    public final void abc(Set set2) {
        set2.removeAll(this.bcfh);
    }

    public Iterator pzt() {
        return this.bcfh.iterator();
    }
}

