// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rwe
implements ndk {
    final /* synthetic */ rwd csjb;

    rwe(rwd rwd2) {
        this.csjb = rwd2;
    }

    @Override
    public final void observeEvent() {
        try {
            this.csjb.cyp();
        }
        catch (RuntimeException runtimeException) {
            this.csjb.aad("next", runtimeException);
        }
    }
}

