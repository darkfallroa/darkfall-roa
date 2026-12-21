// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qqx
implements ndk {
    final /* synthetic */ qqv chfs;

    qqx(qqv qqv2) {
        this.chfs = qqv2;
    }

    @Override
    public final void observeEvent() {
        this.chfs.chfg = !this.chfs.chfg;
        this.chfs.chfb.setText((this.chfs.chfg ? nfb.cyac : nfb.cyab).fjh());
        this.chfs.chfh = !this.chfs.chfg;
        this.chfs.arxl = 0;
        this.chfs.vhg();
    }
}

