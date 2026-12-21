// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jag
implements ndk {
    static final /* synthetic */ boolean aszh;
    final /* synthetic */ jaf aszi;

    jag(jaf jaf2) {
        this.aszi = jaf2;
    }

    @Override
    public final void observeEvent() {
        if (!aszh && !this.aszi.Initialized) {
            throw new AssertionError();
        }
        hry hry2 = (hry)this.aszi.prk();
        if (hry2 == null) {
            return;
        }
        if (this.aszi.bave.abc(hry2)) {
            this.aszi.aaz(hry2);
        }
    }

    static {
        aszh = !jaf.class.desiredAssertionStatus();
    }
}

