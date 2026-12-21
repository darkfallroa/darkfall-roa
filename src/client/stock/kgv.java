// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kgv
implements ndk {
    final /* synthetic */ kgt aydo;

    kgv(kgt kgt2) {
        this.aydo = kgt2;
    }

    @Override
    public void observeEvent() {
        if (this.aydo.ayce <= 0 || this.aydo.aydh == null) {
            return;
        }
        this.aydo.aydh.aan(this.aydo.ayce, this.aydo.aycc, this.aydo.aycd);
    }
}

