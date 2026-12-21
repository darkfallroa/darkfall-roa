// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.SortedMap;
import spenefett.util.SFGameTime;

public class nig {
    private int btkf = -1;
    private SortedMap btkg = ner.rzr();
    private boolean btkh = false;
    int btki = 0;

    public void clear() {
        this.btkg.clear();
    }

    public void bmb() {
        this.btkh = false;
        this.clear();
    }

    public void stop() {
        this.btkh = true;
        this.btki = 25;
    }

    public void aam(nip nip2) {
        assert (!this.btkg.containsKey(nip2.btmc));
        this.btkg.put(nip2.btmc, nip2);
    }

    public nip act(SFGameTime sFGameTime) {
        if (this.btkh && this.btki <= 0) {
            return null;
        }
        int n = sFGameTime.getCurrentPhysicsStep();
        assert (n >= this.btkf);
        if (n <= this.btkf) {
            return null;
        }
        if (this.btkg.containsKey(n)) {
            this.btkg.headMap(n).clear();
            this.btkf = n;
            nip nip2 = new nip((nip)this.btkg.get(n), n, this.btkh);
            if (this.btkh) {
                --this.btki;
            }
            return nip2;
        }
        SortedMap sortedMap = this.btkg.headMap(n);
        if (sortedMap.size() == 0) {
            return null;
        }
        this.btkf = sortedMap.lastKey();
        this.btkg.headMap(this.btkf).clear();
        nip nip3 = new nip((nip)this.btkg.get(this.btkf), n, this.btkh);
        if (this.btkh) {
            --this.btki;
        }
        return nip3;
    }
}

