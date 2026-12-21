// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ikb
implements ndk {
    static final /* synthetic */ boolean ctnv;
    final /* synthetic */ ijx aqpy;

    ikb(ijx ijx2) {
        this.aqpy = ijx2;
    }

    @Override
    public final void observeEvent() {
        if (!ctnv && !this.aqpy.Initialized) {
            throw new AssertionError();
        }
        if (!ctnv && this.aqpy.apbi == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.aqpy.apbi.pcu();
        ikh ikh2 = (ikh)kup2.pop();
        this.aqpy.nbl().anvb.mdj().bqe(!kup2.poo());
        this.aqpy.apbi = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == ijx.aqov) {
            this.aqpy.aak(ikh2.aqqg);
        }
    }

    static {
        ctnv = !ijx.class.desiredAssertionStatus();
    }
}

