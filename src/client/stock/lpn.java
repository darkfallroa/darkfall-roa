// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lpn
implements ndf {
    static final /* synthetic */ boolean behc;
    final /* synthetic */ lpe behd;

    lpn(lpe lpe2) {
        this.behd = lpe2;
    }

    public final void aaa(lqg lqg2) {
        lop lop2 = (lop)this.behd.befp.get(lqg2.qks());
        if (lqg2.lrj() != 0) {
            if (!behc) {
                throw new AssertionError();
            }
            return;
        }
        if (!behc && lop2 == null) {
            throw new AssertionError(lqg2.qks());
        }
        if (!behc && !(lop2 instanceof lov)) {
            throw new AssertionError();
        }
        int n = lqg2.qle();
        switch (n) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                if (!behc) {
                    throw new AssertionError();
                }
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                if (!behc) {
                    throw new AssertionError();
                }
                break;
            }
            case 7: {
                ((lov)lop2).aaa(lqg2.qlc(), lqg2.qld(), lqg2.qlb(), lqg2.qdc(), lqg2.qdd(), lqg2.qlf());
                break;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqg)object);
    }

    static {
        behc = !lpe.class.desiredAssertionStatus();
    }
}

