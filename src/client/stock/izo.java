// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class izo
implements ndk {
    static final /* synthetic */ boolean aswo;
    final /* synthetic */ izn aswp;

    izo(izn izn2) {
        this.aswp = izn2;
    }

    @Override
    public final void observeEvent() {
        if (!aswo && !this.aswp.Initialized) {
            throw new AssertionError();
        }
        cbi cbi2 = (cbi)this.aswp.prk();
        if (cbi2 == null) {
            return;
        }
        if (this.aswp.bave.abc(cbi2)) {
            this.aswp.aaz(cbi2);
            return;
        }
    }

    static {
        aswo = !izn.class.desiredAssertionStatus();
    }
}

