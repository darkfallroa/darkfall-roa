// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

class ebk {
    public Set fdr = kvs.cgA();

    private ebk() {
    }

    public final float azQ() {
        float f2 = 1.0f;
        for (kzi kzi2 : this.fdr) {
            f2 *= kzi2.getValue();
        }
        return f2;
    }

    public final float azR() {
        float f2 = 0.0f;
        for (kzi kzi2 : this.fdr) {
            f2 += kzi2.getValue();
        }
        return f2;
    }

    /* synthetic */ ebk(dbr dbr2) {
        this();
    }
}

