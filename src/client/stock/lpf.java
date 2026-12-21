// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lpf
implements ndf {
    static final /* synthetic */ boolean begp;
    final /* synthetic */ lpe begq;

    lpf(lpe lpe2) {
        this.begq = lpe2;
    }

    public final void aaa(lql lql2) {
        if (lql2.lrj() != 0) {
            if (!begp) {
                throw new AssertionError();
            }
            return;
        }
        int n = lql2.qkx();
        if ((n & 0x40) != 0) {
            this.begq.begm = lql2.qlo();
        }
        if ((n & 1) != 0) {
            this.begq.aido = lql2.qli();
        }
        if ((n & 2) != 0) {
            this.begq.aidp = lql2.qlj();
        }
        if ((n & 8) != 0) {
            this.begq.aidr = lql2.qlk();
        }
        if ((n & 0x20) != 0) {
            this.begq.aidt = lql2.qln();
        }
        if ((n & 0x10) != 0) {
            this.begq.aids = lql2.qll();
        }
        if ((n & 4) != 0) {
            this.begq.aidq = lql2.qlm();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lql)object);
    }

    static {
        begp = !lpe.class.desiredAssertionStatus();
    }
}

