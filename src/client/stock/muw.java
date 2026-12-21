// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class muw {
    private static final boolean bnlg = false;
    private boolean bnlh = true;
    private List bnli = ner.rzj();
    private List bnlj = ner.rzj();

    public synchronized void aaa(muv muv2) {
        if (this.bnlh) {
            this.bnli.add(muv2);
        } else {
            this.bnlj.add(muv2);
        }
    }

    public synchronized void clear() {
        this.bnlh = true;
        this.bnli.clear();
        this.bnlj.clear();
    }

    public synchronized List rrd() {
        if (this.bnlh) {
            this.bnlh = !this.bnlh;
            this.bnlj.clear();
            return this.bnli;
        }
        this.bnlh = !this.bnlh;
        this.bnli.clear();
        return this.bnlj;
    }

    public synchronized boolean isEmpty() {
        if (this.bnlh) {
            return this.bnli.isEmpty();
        }
        return this.bnlj.isEmpty();
    }
}

