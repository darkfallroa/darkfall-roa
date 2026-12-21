// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rxb
implements ndk {
    final /* synthetic */ qjg csuz;

    rxb(qjg qjg2) {
        this.csuz = qjg2;
    }

    @Override
    public final void observeEvent() {
        if (!this.csuz.ouu()) {
            this.csuz.csut = false;
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.csuz.csuu < 100L) {
            this.csuz.axfv.axkj.aag(this);
            return;
        }
        this.csuz.csut = false;
        if (this.csuz.csus != this.csuz.cfgr.ovt() && !this.csuz.cfgx.isEmpty()) {
            this.csuz.csuu = l;
            this.csuz.yao();
        }
    }
}

