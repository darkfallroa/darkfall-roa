// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.HotbarEntry;

final class jog
implements lmh {
    private final int avdv;
    static final /* synthetic */ boolean avdw;
    final /* synthetic */ jnv avdx;

    public jog(jnv jnv2, int n) {
        this.avdx = jnv2;
        this.avdv = n;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avdw && !nfe.ahn(lml2)) {
            throw new AssertionError();
        }
        this.avdx.avco.eag(this.avdv);
        this.avdx.bbq(bl);
        int n = this.avdx.avco.sti();
        int n2 = this.avdx.avcm.sti();
        HotbarEntry hotbarEntry = (HotbarEntry)this.avdx.afw(n, n2);
        if (bl && hotbarEntry.nzb()) {
            this.avdx.avcr = true;
        } else if (!bl && this.avdx.avcr) {
            this.avdx.avcd.ocn();
            this.avdx.avcr = false;
        }
    }

    static {
        avdw = !jnv.class.desiredAssertionStatus();
    }
}

