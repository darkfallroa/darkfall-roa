// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rwf
implements ndk {
    final /* synthetic */ rwd csjc;

    rwf(rwd rwd2) {
        this.csjc = rwd2;
    }

    @Override
    public final void observeEvent() {
        try {
            this.csjc.xzc();
        }
        catch (RuntimeException runtimeException) {
            this.csjc.aad("back", runtimeException);
        }
    }
}

