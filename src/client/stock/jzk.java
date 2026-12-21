// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jzk
implements ndk {
    static final /* synthetic */ boolean axdl;
    final /* synthetic */ jzh axdm;

    jzk(jzh jzh2) {
        this.axdm = jzh2;
    }

    @Override
    public final void observeEvent() {
        if (!axdl && this.axdm.axde == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.axdm.axde.pcu();
        kuw kuw2 = kup2.poq();
        if (kuw2 == jzh.awth) {
            this.axdm.lxm();
        }
        this.axdm.axde = null;
    }

    static {
        axdl = !jzh.class.desiredAssertionStatus();
    }
}

