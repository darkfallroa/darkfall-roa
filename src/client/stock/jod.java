// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.HotbarEntry;

class jod
implements ndk {
    static final /* synthetic */ boolean avdp;
    final /* synthetic */ jnv avdq;

    jod(jnv jnv2) {
        this.avdq = jnv2;
    }

    @Override
    public final void observeEvent() {
        int n;
        int n2 = this.avdq.avco.sti();
        HotbarEntry hotbarEntry = this.avdq.avch[n2][n = this.avdq.avcm.sti()];
        if (hotbarEntry == null || hotbarEntry.nzp() == null) {
            return;
        }
        int n3 = hotbarEntry.nzc();
        if (n3 > -1 && n3 < jnv.avca.W) {
            if (jnv.avcc == -1) {
                return;
            }
            hrv hrv2 = hotbarEntry.nym();
            if (!avdp && !(hrv2 instanceof hsf)) {
                throw new AssertionError();
            }
            if (hrv2.mhx()) {
                return;
            }
            int n4 = hotbarEntry.nzp().Type;
            int n5 = jnv.avcc;
            if (!rno.aor(n4, n5)) {
                return;
            }
            if (!this.avdq.avcr) {
                hotbarEntry.aaf(this.avdq.avcd);
            }
            this.avdq.avcm.eag(n3);
        }
    }

    static {
        avdp = !jnv.class.desiredAssertionStatus();
    }
}

