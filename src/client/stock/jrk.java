// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jrk
implements jmd {
    final /* synthetic */ jrj avru;

    jrk(jrj jrj2) {
        this.avru = jrj2;
    }

    @Override
    public void aaa(boolean bl, biz biz2) {
        if (bl) {
            return;
        }
        if (biz2 == null || biz2.jtg == null) {
            return;
        }
        if (!jrj.aal(biz2.jtg)) {
            return;
        }
        this.avru.cab(jrj.aam(biz2.jtg));
        this.avru.vml();
    }
}

