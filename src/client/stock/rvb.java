// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rvb
implements ndk {
    final /* synthetic */ rva crzp;

    rvb(rva rva2) {
        this.crzp = rva2;
    }

    @Override
    public final void observeEvent() {
        block2: {
            try {
                this.crzp.aom(this.crzp.crwh.axkj.ryj());
                this.crzp.tick();
                this.crzp.xwt();
                this.crzp.xxm();
                this.crzp.xxq();
                this.crzp.xxs();
            }
            catch (RuntimeException runtimeException) {
                if (this.crzp.cryk) break block2;
                this.crzp.cryk = true;
                nhv.aav(5, "SFSlayerGuideClient", "tick() the guide pointers failed and are skipped - the game is unaffected: " + String.valueOf(runtimeException));
            }
        }
    }
}

