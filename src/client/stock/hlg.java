// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hlg
implements ndk {
    final /* synthetic */ hla alqz;

    hlg(hla hla2) {
        this.alqz = hla2;
    }

    @Override
    public final void observeEvent() {
        this.alqz.alqm = false;
        if (this.alqz.axfv.pad()) {
            this.alqz.alqm = true;
            return;
        }
        this.alqz.mah();
    }
}

