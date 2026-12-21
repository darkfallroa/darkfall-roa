// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rwi
implements ndk {
    final /* synthetic */ rwg cslc;

    rwi(rwg rwg2) {
        this.cslc = rwg2;
    }

    @Override
    public final void observeEvent() {
        try {
            this.cslc.xzc();
        }
        catch (RuntimeException runtimeException) {
            this.cslc.aad("back", runtimeException);
        }
    }
}

