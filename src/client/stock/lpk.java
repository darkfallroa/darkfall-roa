// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lpk
implements ndf {
    static final /* synthetic */ boolean begw;
    final /* synthetic */ lpe begx;

    lpk(lpe lpe2) {
        this.begx = lpe2;
    }

    public final void aaa(lqk lqk2) {
        lop lop2 = (lop)this.begx.befp.get(lqk2.qks());
        if (lqk2.lrj() != 0) {
            if (!begw) {
                throw new AssertionError();
            }
            return;
        }
        lop2.aae(lqk2.qkv(), lqk2.qkw(), lqk2.qku());
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqk)object);
    }

    static {
        begw = !lpe.class.desiredAssertionStatus();
    }
}

