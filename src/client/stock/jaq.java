// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jaq
implements ndk {
    static final /* synthetic */ boolean atbc;
    final /* synthetic */ jap atbd;

    jaq(jap jap2) {
        this.atbd = jap2;
    }

    @Override
    public final void observeEvent() {
        if (!atbc && !this.atbd.amkw) {
            throw new AssertionError();
        }
        this.atbd.atbb.psm();
    }

    static {
        atbc = !jam.class.desiredAssertionStatus();
    }
}

