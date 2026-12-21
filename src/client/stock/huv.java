// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class huv
implements ndk {
    final /* synthetic */ hus aorf;

    huv(hus hus2) {
        this.aorf = hus2;
    }

    @Override
    public final void observeEvent() {
        if (this.aorf.Initialized) {
            this.aorf.bbi(true);
        }
    }
}

