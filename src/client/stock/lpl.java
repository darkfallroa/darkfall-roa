// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lpl
implements ndf {
    static final /* synthetic */ boolean begy;
    final /* synthetic */ lpe begz;

    lpl(lpe lpe2) {
        this.begz = lpe2;
    }

    public final void aaa(lqh lqh2) {
        lop lop2 = (lop)this.begz.befp.get(lqh2.qks());
        if (lqh2.lrj() != 0) {
            if (!begy) {
                throw new AssertionError();
            }
            return;
        }
        if (!begy && lop2 == null) {
            throw new AssertionError(lqh2.qks());
        }
        int n = lqh2.qle();
        switch (n) {
            case 2: {
                this.begz.begn = true;
                lop2.act(lqh2.qkw(), n);
                break;
            }
            case 0: {
                if (!begy) {
                    throw new AssertionError();
                }
                break;
            }
            case 1: 
            case 3: {
                lop2.act(lqh2.qkw(), n);
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                if (!begy) {
                    throw new AssertionError();
                }
                break;
            }
            case 7: {
                if (!begy) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqh)object);
    }

    static {
        begy = !lpe.class.desiredAssertionStatus();
    }
}

