// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qij
implements ndk {
    final /* synthetic */ qii cjzd;

    qij(qii qii2) {
        this.cjzd = qii2;
    }

    @Override
    public void observeEvent() {
        int n = qii.aaw(this.cjzd.cjyz);
        if (n == 0) {
            return;
        }
        if (this.cjzd.lyt().ceyz.ejb(n)) {
            this.cjzd.lyt().ceyz.ejd(n);
        } else {
            this.cjzd.lyt().ceyz.ejc(n);
        }
        this.cjzd.vwx();
    }
}

