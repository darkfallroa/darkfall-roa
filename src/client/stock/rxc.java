// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rxc
implements ndk {
    final /* synthetic */ qjg csva;

    rxc(qjg qjg2) {
        this.csva = qjg2;
    }

    @Override
    public final void observeEvent() {
        if (this.csva.cstn.isEmpty()) {
            this.csva.yam();
            this.csva.csto = false;
            return;
        }
        this.csva.yap();
        this.csva.axfv.axkj.aag(this.csva.csuy);
    }
}

