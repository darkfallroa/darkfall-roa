// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rdu
implements ndk {
    static final /* synthetic */ boolean clud;
    final /* synthetic */ jxu clue;

    rdu(jxu jxu2) {
        this.clue = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (!clud && this.clue.awea == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.clue.awea.pcu();
        jyc jyc2 = (jyc)kup2.pop();
        jxu.aak((jxu)this.clue).anvb.mdg().bqe(!kup2.poo());
        this.clue.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            jxu.aal(this.clue).mfz().aaa(jyc2.awer, jyc2.awes, jyc2.awet);
        }
    }

    static {
        clud = !jxu.class.desiredAssertionStatus();
    }
}

