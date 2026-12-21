// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class lmq
implements lmc {
    static final /* synthetic */ boolean bdkp;
    final /* synthetic */ lmo bdkq;

    lmq(lmo lmo2) {
        this.bdkq = lmo2;
    }

    @Override
    public final void aaa(boolean bl, lml lml2, lmh lmh2) {
        if (!bdkp && lml2 == null) {
            throw new AssertionError();
        }
        if (!bdkp && lmh2 == null) {
            throw new AssertionError();
        }
        if (!bdkp && this.bdkq.bdkj.get(lml2) != (bl ? null : lmh2)) {
            throw new AssertionError();
        }
        if (bl) {
            List<lmh> list;
            if (!this.bdkq.bdkj.containsKey(lml2)) {
                list = ner.rzj();
                this.bdkq.bdkj.put(lml2, list);
            }
            list = (List)this.bdkq.bdkj.get(lml2);
            list.add(lmh2);
        } else {
            List list = (List)this.bdkq.bdkj.get(lml2);
            list.remove(lmh2);
        }
    }

    @Override
    public final void aaa(boolean bl, lmk lmk2, lmg lmg2) {
        if (!bdkp && lmk2 == null) {
            throw new AssertionError();
        }
        if (!bdkp && lmg2 == null) {
            throw new AssertionError();
        }
        if (!bdkp && this.bdkq.bdkk.get(lmk2) != (bl ? null : lmg2)) {
            throw new AssertionError();
        }
        if (bl) {
            List<lmg> list;
            if (!this.bdkq.bdkk.containsKey(lmk2)) {
                list = ner.rzj();
                this.bdkq.bdkk.put(lmk2, list);
            }
            list = (List)this.bdkq.bdkk.get(lmk2);
            list.add(lmg2);
        } else {
            List list = (List)this.bdkq.bdkk.get(lmk2);
            list.remove(lmg2);
        }
    }

    static {
        bdkp = !lmo.class.desiredAssertionStatus();
    }
}

