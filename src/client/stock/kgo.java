// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kgo
implements ndk {
    final /* synthetic */ kgn aycu;

    kgo(kgn kgn2) {
        this.aycu = kgn2;
    }

    @Override
    public void observeEvent() {
        if (this.aycu.aycc == null || this.aycu.aycd == null) {
            return;
        }
        if (this.aycu.aycf == null) {
            return;
        }
        if (!this.aycu.aycj) {
            this.aycu.aycf.abu(this.aycu.aycc, this.aycu.aycd);
            return;
        }
        if (!this.aycu.aycl) {
            this.aycu.pev();
            return;
        }
        this.aycu.pew();
        this.aycu.aycf.abu(this.aycu.aycc, this.aycu.aycd);
    }
}

