// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jxx
implements ndk {
    static final /* synthetic */ boolean aweg;
    final /* synthetic */ jxu aweh;

    jxx(jxu jxu2) {
        this.aweh = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (!aweg && this.aweh.awea == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.aweh.awea.pcu();
        jyd jyd2 = (jyd)kup2.pop();
        jxu.aae((jxu)this.aweh).anvb.mdi().bqe(!kup2.poo());
        this.aweh.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            jxu.aaf(this.aweh).mfz().aaa(jyd2.aweu, jyd2.awev, jyd2.awex, jyd2.awew, jyd2.awey);
        }
    }

    static {
        aweg = !jxu.class.desiredAssertionStatus();
    }
}

