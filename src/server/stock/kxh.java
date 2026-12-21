// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kxh
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ikl kOT;

    kxh(ikl ikl2) {
        this.kOT = ikl2;
    }

    @Override
    public final void w() {
        switch (ikl.a(this.kOT)) {
            case CHECKING: 
            case ACTIVE: {
                if (!s && ikl.d(this.kOT).btm()) {
                    throw new AssertionError();
                }
                ikl.e(this.kOT);
                break;
            }
        }
    }

    static {
        s = !ikl.class.desiredAssertionStatus();
    }
}

