// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.util.SFGameTime;

public class nmx {
    private Set bufs = ner.rzu();
    private List buft = ner.rzj();
    private List bufu = ner.rzj();
    public static final boolean bufv = false;

    public List acu(SFGameTime sFGameTime) {
        if (!this.buft.isEmpty()) {
            this.buft.clear();
        }
        if (this.bufs.isEmpty()) {
            return this.buft;
        }
        Iterator iterator = this.bufs.iterator();
        nnf nnf2 = null;
        while (iterator.hasNext() && sFGameTime.TotalTime >= (double)(nnf2 = (nnf)iterator.next()).getStartTime()) {
            this.buft.add(nnf2);
            iterator.remove();
        }
        return this.buft;
    }

    public void aaa(nnf nnf2) {
        this.bufs.add(nnf2);
    }

    public void snl() {
        this.bufs.clear();
        this.buft.clear();
    }

    public List snm() {
        return this.bufu;
    }

    public void aaa(nng nng2) {
        this.bufu.add(nng2);
    }
}

