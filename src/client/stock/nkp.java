// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nkp
implements ndk {
    static final /* synthetic */ boolean btyv;
    final /* synthetic */ nko btyw;

    nkp(nko nko2) {
        this.btyw = nko2;
    }

    @Override
    public final void observeEvent() {
        if (!btyv && !this.btyw.btyq.ski()) {
            throw new AssertionError();
        }
        this.btyw.pxl();
        double d = this.btyw.btyq.skn();
        if (d > this.btyw.Duration) {
            this.btyw.skq();
            this.btyw.skw();
        }
    }

    static {
        btyv = !nko.class.desiredAssertionStatus();
    }
}

