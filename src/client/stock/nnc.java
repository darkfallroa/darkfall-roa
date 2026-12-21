// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGameTime;

public class nnc {
    private List bugs = ner.rzj();
    private nnb bugt = null;
    private nnb bugu = null;
    private SFGameTime bugv = null;

    public nnb dyw(int n) {
        if (n < this.bugs.size()) {
            return (nnb)this.bugs.get(n);
        }
        return null;
    }

    public void aaa(nnb nnb2) {
        this.bugs.add(nnb2);
    }

    public void aca(int n, boolean bl) {
        if (n < this.bugs.size()) {
            nnb nnb2 = (nnb)this.bugs.get(n);
            if (bl || nnb2 == this.bugt) {
                // empty if block
            }
        }
    }

    public void sob() {
    }
}

