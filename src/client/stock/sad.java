// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sad
implements ndk {
    final /* synthetic */ iqt ctql;

    sad(iqt iqt2) {
        this.ctql = iqt2;
    }

    @Override
    public void observeEvent() {
        boolean bl;
        this.ctql.yek();
        this.ctql.yel();
        if (this.ctql.ctpf == null || this.ctql.ctpf.arol == null) {
            return;
        }
        boolean bl2 = bl = this.ctql.nhl().xua() && !this.ctql.nhl().ansa.mfm();
        if (bl) {
            this.ctql.ctpf.arol.arop.abn(sfh.aac(this.ctql.axfv.axkj));
            this.ctql.ctpg = true;
        } else if (this.ctql.ctpg) {
            this.ctql.ctpf.arol.arop.abn(this.ctql.arnu);
            this.ctql.ctpg = false;
        }
        kqg kqg2 = this.ctql.axfv.yot();
        if (kqg2 != null) {
            kqg2.aab(bl ? iqt.aaa(kqg2, nfb.bqxw.fjh()) : -1, sfh.aac(this.ctql.axfv.axkj));
        }
        if (this.ctql.ctpl != null && this.ctql.ctpl.arol != null) {
            boolean bl3;
            boolean bl4 = bl3 = this.ctql.nhl().xud() && !this.ctql.nhl().ceyy.mfm();
            if (bl3) {
                this.ctql.ctpl.arol.arop.abn(sfh.aac(this.ctql.axfv.axkj));
                this.ctql.ctpq = true;
            } else if (this.ctql.ctpq) {
                this.ctql.ctpq = false;
                this.ctql.ctpl.arol.arop.abn(this.ctql.arnu);
            }
        }
    }
}

