// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class irv
implements ndk {
    static final /* synthetic */ boolean arst;
    final /* synthetic */ irm arsu;

    irv(irm irm2) {
        this.arsu = irm2;
    }

    @Override
    public final void observeEvent() {
        if (!arst && !this.arsu.Initialized) {
            throw new AssertionError();
        }
        this.arsu.njw();
    }

    static {
        arst = !irm.class.desiredAssertionStatus();
    }
}

