// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdg
implements ndk {
    static final /* synthetic */ boolean axrx;
    final /* synthetic */ kdf axry;

    kdg(kdf kdf2) {
        this.axry = kdf2;
    }

    @Override
    public final void observeEvent() {
        if (!axrx && !this.axry.Initialized) {
            throw new AssertionError();
        }
        this.axry.bal(false);
        this.axry.Initialized = false;
    }

    static {
        axrx = !kdf.class.desiredAssertionStatus();
    }
}

