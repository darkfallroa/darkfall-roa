// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class nkr {
    final List btzb = new ArrayList();
    public final nde btzc;
    private final ndk btzd = new nks(this);
    private boolean amkw;

    public nkr(nde nde2) {
        this.btzc = nde2;
        this.amkw = true;
    }

    public void dispose() {
        assert (this.amkw);
        assert (this.btzb.size() == 0);
        this.amkw = false;
    }

    public final void aab(nkq nkq2) {
        assert (this.amkw);
        assert (!this.btzb.contains(nkq2));
        if (this.btzb.isEmpty()) {
            this.btzc.rym().aaa(true, this.btzd);
        }
        this.btzb.add(nkq2);
    }

    public final void aac(nkq nkq2) {
        assert (this.amkw);
        assert (this.btzb.contains(nkq2));
        this.btzb.remove(nkq2);
        if (this.btzb.isEmpty()) {
            this.btzc.rym().aaa(false, this.btzd);
        }
    }

    nkq sle() {
        nkq nkq2 = null;
        for (int i = 0; i < this.btzb.size(); ++i) {
            nkq nkq3 = (nkq)this.btzb.get(i);
            if (nkq2 != null && !(nkq3.sky() < nkq2.sky())) continue;
            nkq2 = nkq3;
        }
        return nkq2;
    }
}

