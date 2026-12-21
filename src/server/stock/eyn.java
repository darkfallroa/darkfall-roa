// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class eyn
implements Comparator {
    private final Comparator fIw;

    public eyn(Comparator comparator) {
        this.fIw = comparator;
    }

    public int a(dqe dqe2, dqe dqe3) {
        return this.fIw.compare(dqe2.ezK, dqe3.ezK);
    }

    @Override
    public boolean equals(Object object) {
        return this == object;
    }
}

