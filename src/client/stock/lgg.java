// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

class lgg
extends lgl {
    private final ArrayList bbwa = new ArrayList();
    private boolean aqoo;

    lgg() {
    }

    @Override
    public int getSize() {
        return this.bbwa.size();
    }

    public final lgf dir(int n) {
        return (lgf)this.bbwa.get(n);
    }

    public final lgf dis(int n) {
        lgf lgf2;
        if (n < this.bbwa.size()) {
            lgf2 = (lgf)this.bbwa.get(n);
        } else {
            lgf2 = new lgf();
            this.bbwa.add(lgf2);
            this.aqoo = true;
        }
        return lgf2;
    }

    public final lgf pwe() {
        lgf lgf2 = new lgf();
        this.bbwa.add(lgf2);
        return lgf2;
    }

    public final void dit(int n) {
        while (this.bbwa.size() > n) {
            this.bbwa.remove(this.bbwa.size() - 1);
            this.aqoo = true;
        }
        if (this.aqoo) {
            this.bbwl.say();
        }
        this.aqoo = false;
    }

    public final int abi(Object object) {
        if (object == null) {
            return this.bbwa.size();
        }
        for (int i = 0; i < this.bbwa.size(); ++i) {
            if (((lgf)this.bbwa.get((int)i)).bayu != object) continue;
            return i;
        }
        return -1;
    }
}

