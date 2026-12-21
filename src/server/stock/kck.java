// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGameTime;

public class kck {
    private List bvz = kvs.cgy();
    private bfq kjl = null;
    private bfq kjm = null;
    private SFGameTime kjn = null;

    public bfq GA(int n2) {
        if (n2 < this.bvz.size()) {
            return (bfq)this.bvz.get(n2);
        }
        return null;
    }

    public void b(bfq bfq2) {
        this.bvz.add(bfq2);
    }

    public void M(int n2, boolean bl2) {
        if (n2 < this.bvz.size()) {
            bfq bfq2 = (bfq)this.bvz.get(n2);
            if (bl2 || bfq2 == this.kjl) {
                // empty if block
            }
        }
    }

    public void bWY() {
    }
}

