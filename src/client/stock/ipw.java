// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ipw
implements ndk {
    final /* synthetic */ hsc ctok;
    final /* synthetic */ boolean ctol;
    final /* synthetic */ ipi ctom;

    ipw(ipi ipi2, hsc hsc2, boolean bl) {
        this.ctom = ipi2;
        this.ctok = hsc2;
        this.ctol = bl;
    }

    @Override
    public void observeEvent() {
        qxu.cjyg.aae(this.ctok, !this.ctol);
        this.ctom.vxz();
    }
}

